class Solution {
    public int minDeletion(String s, int k) {
      Map<Character,Integer> map=new HashMap<>();
      for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        map.put(ch,map.getOrDefault(ch,0)+1);
      }  
      List<Integer> list=new ArrayList<>();
      for(int num:map.values()){
        list.add(num);
      }
      Collections.sort(list);
      int del=0;
      int n=list.size();
      for(int i=0;i<n-k;i++){
        del+=list.get(i);
      }
      return del;
    }
}