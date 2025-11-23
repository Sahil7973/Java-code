public class LinkList1 {

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    //*************add element at first */
    public void add_first(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    //***********add node at last */
    public void add_last(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    //*****add node in between */
    public void add(int data, int idx){
        if(idx ==0){
            add_first(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i=0;
        while(i<idx-1){
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    //***********remove the element from the first*** */
    public int remove_first(){
        if(size ==0){
            System.out.println("Empty");
            return Integer.MIN_VALUE;
        }

        if(size == 1){
            int val = head.data;
            head = tail = null;
            size=0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    //***********************remove element from the last****** */
    public int  remove_last(){
        if(size ==0){
            System.out.println("List is Empty");
            return Integer.MIN_VALUE;
        }
        if(size==1){
            int val = head.data;
            head = tail = null;
            size=0;
            return val;
        }
        Node prev = head;
        for(int i=0; i<size-2; i++){
            prev = prev.next;
        }
        int val = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }


    //**********print the linklist**************** */
    public void print(){
        if(head == null){
            System.out.println("List is empty");
        }
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }


    //*******serach iteratively************* */
    public int itrserach(int key){
        Node temp = head;
        int i=0;
        while(temp!=null){
            if(temp.data == key){
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    //************search recursively********* */
    public int  recSearch(Node head, int key){
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }

        int idx = recSearch(head.next, key);
        return idx+1;
    }

    //*************reverse the list */
    public void reverseLL(){
        Node prev = null;
        Node curr=tail=head;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
        
    }

    //**********delete nth from end */
    /**
     * @param n
     */
    public void DeleteFrom_nth_end(int n){
        Node temp = head;
        Node prev =  head;
        int sz =0;
        while(temp != null){
            temp = temp.next;
            sz++;
        }
        if(n==sz){
            head = head.next; //remove first
            return;
        }
        
      int i=1;
      int iTofind = sz-n;
      while(i<iTofind){
        prev= prev.next;
        i++;
      }
      prev.next = prev.next.next;
      return;
    }

    //******check if the LL is palindrome or not+***** */
    public Node findMid(Node head){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public boolean check_palindrom(){
        if(head ==null || head.next==null){
            return true;
        }

       //find mid
       Node midNode = findMid(head);
       //reverse second half
       Node prev = null;
       Node curr = midNode;
       Node next;
       while(curr!=null){
        next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
       }
       Node right = prev; //right half head
       Node left = head;

       // chack left hald and ight half
       while(right != null){
        if(left.data != right.data){
            return false;
        }
        left = left.next;
        right = right.next;
       }
       return true;
    }
    public static void main(String[] args){
        LinkList1 ll = new LinkList1();
        ll.add_first(1);
        ll.add_last(2);
        ll.add_last(3);
        ll.add_last(3);
        ll.add_last(2);
        ll.add_last(1);
        // ll.add(7, 6);
        // ll.remove_first();
        // ll.remove_last();
        ll.print();
        System.out.println("size : "+ll.size);
        // System.out.println(ll.recSearch(head, 5));
        // ll.reverseLL();
        // ll.DeleteFrom_nth_end(4);
        System.out.println(ll.check_palindrom());
        // ll.print();
    }
    
}
