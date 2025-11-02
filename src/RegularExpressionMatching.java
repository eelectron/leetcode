public class RegularExpressionMatching {
    public static void main(String[] args) {
        String s = "bba";
        String p = ".*a*a";
        RegularExpressionMatching regularExpressionMatching = new RegularExpressionMatching();
        boolean isMatch = regularExpressionMatching.isMatch(s, p);
        System.out.println(isMatch);
    }

    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();

        return isMatch(s, 0, p, 0);
    }

    public boolean isMatch(String s, int si, String p, int pi){
        int m = s.length();
        int n = p.length();

        if(si >= m && pi >= n){
            return true;
        }

        if(pi >= n){
            return false;
        }

        boolean isMatch = false;

        // first char of s
        Character c1 = null;
        if(si < m){
            c1 = s.charAt(si);
        }

        // check for star
        char c2 = p.charAt(pi);

        // take 0 times c2
        if(pi + 1 < n && p.charAt(pi + 1) == '*'){
            isMatch = isMatch(s, si, p, pi + 2);
        }

        // string is over but pattern is remaining
        if(c1 == null){
            return isMatch;
        }

        if(c1 == c2 || c2 == '.'){
            if(pi + 1 < n && p.charAt(pi + 1) == '*'){
                isMatch = isMatch(s, si + 1, p, pi) || isMatch(s, si + 1, p, pi + 2);
            }
            else{
                isMatch = isMatch(s, si + 1, p, pi + 1);
            }
        }
        return isMatch;
    }
}
