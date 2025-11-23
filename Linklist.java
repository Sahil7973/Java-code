public class Linklist {
    public static class Node {
    int data;
    Node next;

    //creating a single node
    public Node(int data){
        this.data = data;
        this.next = null;
    }   
    }

    public static Node head;
    public static Node tail; 
    public static int size;

    public void add_first(int data){
        
        //step-1 create a new node
        Node newNode = new Node(data);
        size++;
        if(head==null){
            head = tail = newNode;
            return;
        }

        //step-2 newnode next = head
        newNode.next = head;

        //step-3 head = new node
        head = newNode;
    }

    public void addLast(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void add(int idx, int data){
        if(idx==0){
            add_first(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i=0;
        while(i<idx-1){
            temp =  temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public int remove(){
        if(size == 0){
            System.out.print("Empty");
            return Integer.MIN_VALUE;
        }
        if(size==1){
            int val = head.data;
            head = tail = null;
            size =0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public int remove_last(){
         if(size ==0){
            System.out.println("empty");
            return Integer.MAX_VALUE;
         }
         if(size ==1){
            int val = head.data;
            head = tail = null;
            return val;
         }
         Node prev = head;
         for(int i=0; i<size-2; i++){
            prev = prev.next;
         }
         int val = prev.next.data; //tail.data
         prev.next = null;
         tail = prev;
         size--;
         return val;
    }

    //search in linked list in linea time with complexity of O(n)
    public int itrserach(int key){
        Node temp = head;
        int i=0;
        while(temp != null){
            if(temp.data == key){
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }


    public  int recursiveSearch(Node head, int key, int i){
            if(head ==null){
                return -1;
            }
            
            if(head.data == key){
                return i;
            }
            return    recursiveSearch(head.next, key, i+1);
            
        }

        public void reverseLL(){
            Node prev = null;
            Node curr  = tail= head;
            Node next; 
            while(curr !=null){
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            head = prev;
        }
        public void print(){
            if(head == null){
                System.out.println("List is empty");
                return;
            }
            Node temp = head;
            while(temp !=null){
                System.out.print(temp.data+"->");
                temp = temp.next;
            }
            System.out.println("null");
        }
    
        public static void main(String[] args) {
            Linklist ll = new Linklist();
            ll.add_first(2);
            ll.add_first(1);
            ll.addLast(3);
            ll.addLast(4);
            ll.add(3,9);
    
            // ll.remove(); //remove first
            // ll.remove_last();
            ll.print();
            // System.out.println(ll.itrserach(9));
            // System.out.println(ll.itrserach(2));
    
            // System.out.println(ll.recursiveSearch(ll.head, 91,0));
            ll.reverseLL(); //O(n)
            ll.print();
        
        // System.out.println(ll.size);
    }
}
