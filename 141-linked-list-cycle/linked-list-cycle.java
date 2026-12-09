
public class Solution {
    public boolean hasCycle(ListNode head) {
    Set<ListNode>s=new HashSet<>();
    ListNode t=head;
    while(t!=null){
        if(! s.add(t))
        return true;
        t=t.next;
    }
    return false;
    }
}