class solution{
  public Node arrayToLinkedList(int[] arr){
    Node dummy=new Node(0);
    Node curr=dummy;
    int len=arr.length;
    for(int i=0;i<len;i++){
      Node n=new Node(arr[i]);
      curr.next=n;
      curr=n;
    }
    return dummy.next;
  }
}
