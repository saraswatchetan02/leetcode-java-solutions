class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
      Queue<Integer> q1=new LinkedList<>();  
      int n=deck.length;
      for(int i=0;i<n;i++){
        q1.add(i);
      }
      Arrays.sort(deck);
      int res[]=new int[n];
      for(int i=0;i<n;i++){
        res[q1.poll()]=deck[i];
        q1.add(q1.poll());
      }
      return res;
    }
}