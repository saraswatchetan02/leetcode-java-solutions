class Solution {
    public String replaceDigits(String s) {
        char []arr=new char[s.length()];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
              arr[i] = (char)(s.charAt(i - 1) + (ch - '0'));
            }
            else{
                arr[i]=ch;
            }
        }
        return new String(arr);
    }
}