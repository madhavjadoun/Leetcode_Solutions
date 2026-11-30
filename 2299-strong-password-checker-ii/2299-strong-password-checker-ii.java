class Solution {
    public boolean strongPasswordCheckerII(String p) {
        if(p.length()<8)return false;
        boolean u=false;
        boolean l=false;
        boolean s=false;
        boolean n=false;
        String spe="!@#$%^&*()_+-";
        for(int i=0;i<p.length();i++){
            char ch=p.charAt(i);
            if(i>0 && p.charAt(i)==p.charAt(i-1)){
    return false;
}
             if(Character.isUpperCase(ch)){
                u=true;
            }
             else if(Character.isLowerCase(ch)){
                l=true;
            }
             else if(Character.isDigit(ch)){
                n=true;
            }
            else if(spe.indexOf(ch) != -1){
                s=true;
        }
    }
    return s && l && u && n;
}}