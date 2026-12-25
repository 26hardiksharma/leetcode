class MyLinkedList {
    Node head;
    Node tail;
    int length;
    static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val = val;
        }
    }


    public MyLinkedList() {

    }
    
    public int get(int index) {
        if(index <0 || head == null) return -1;

        Node curr = head;
        for(int i = 0;i<index;i++) {
            curr =curr.next;
            if(curr == null) return -1;
        }

        return curr.val;
    }
    
    public void addAtHead(int val) {
        Node n = new Node(val);
        n.next = head;
        this.head = n;

        this.length++;
        if(this.length == 1) {
            this.tail = n;
        }
    }
    
    public void addAtTail(int val) {
        if(this.tail == null) {
            this.tail = new Node(val);
            this.head = this.tail;
            this.length++;
            return;
        } 
        this.tail.next = new Node(val);
        this.tail = this.tail.next;
        this.length++;
        
    }
    
    public void addAtIndex(int index, int val) {
        if(index <0 || index > length) return;
        if(index == 0) {
            Node n = new Node(val);
            n.next = head;
            if(head == null) tail = n;
            this.head = n;
        } else if(index == this.length) {
            Node n = new Node(val);
            this.tail.next = n;
            this.tail = n;
        } else {
            Node curr = head;
            for(int i = 0;i<index -1;i++) {
                curr = curr.next;
            }
            Node next = curr.next;
            curr.next = new Node(val);
            curr.next.next = next;
        }
        this.length++;

    }
    
    public void deleteAtIndex(int index) {
        if(index <0 || index>=length) return ;
        Node curr = head;
        if(index == 0) {
            this.head = this.head.next;
        } else {
            for(int i = 0;i<index-1;i++) {
                curr = curr.next;
            }
            if(curr.next == tail) {
                tail = curr;
            }
            curr.next = curr.next.next;
        }
        this.length--;

        if(length == 0) {
            tail = null;
            head = null;
        }
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */