package accounts_merge;

import java.util.*;

class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();

        // keep a map of email -> person name
        Map<String, String> emailToPerson = new HashMap<>();
        for (int i = 0; i < n; i++) {
            List<String> account = accounts.get(i);
            String name = account.get(0);
            for (int j = 1; j < account.size(); j++) {
                String email = account.get(j);
                emailToPerson.put(email, name);
            }
        }

        //keep joining every email in each person profile
        // Union Find algorithm
        UnionFind uf = new UnionFind();
        for (int i = 0; i < n; i++) {
            List<String> account = accounts.get(i);
            String firstEmail = account.get(1);
            for (int j = 2; j < account.size(); j++) {
                String email = account.get(j);
                uf.union(firstEmail, email);
            }
        }

        // iterate over each email and put it in same bag (email)
        // use hashmap email -> list of emails
        Map<String, List<String>> emailBags = new HashMap<>();
        for (Map.Entry<String, String> entry : emailToPerson.entrySet()) {
            String email = entry.getKey();
            String parent = uf.find(email);
            emailBags.putIfAbsent(parent, new ArrayList<>());
            emailBags.get(parent).add(email);
        }

        // Collect all emails and add their person name
        List<List<String>> merged = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : emailBags.entrySet()) {
            List<String> emails = entry.getValue();
            Collections.sort(emails);
            String name = emailToPerson.get(emails.get(0));
            emails.add(0, name);
            merged.add(emails);
        }
        return merged;
    }
}

class UnionFind {
    private Map<String, String> parentMap = new HashMap<>();
    private Map<String, Integer> sizes = new HashMap<>();

    UnionFind() {
    }


    public void union(String firstEmail, String email) {
        parentMap.putIfAbsent(firstEmail, firstEmail);
        parentMap.putIfAbsent(email, email);

        String pa = find(firstEmail);
        String pb = find(email);

        if (pa.equals(pb)) {
            return;
        }

        sizes.putIfAbsent(pa, 1);
        sizes.putIfAbsent(pb, 1);
        int sa = sizes.get(pa);
        int sb = sizes.get(pb);

        if(sa >= sb){
            sa += sb;
            sizes.put(pa, sa);
            parentMap.put(pb, pa);
        }
        else{
            sb += sa;
            sizes.put(pb, sb);
            parentMap.put(pa, pb);
        }
    }

    public String find(String email) {
        if (!parentMap.containsKey(email)) {
            parentMap.put(email, email);
            return email;
        }

        if (email.equals(parentMap.get(email))) {
            return email;
        }

        return find(parentMap.get(email));
    }
}