package h2;

public class SimpleList {
	
    public Node head;

    public SimpleList() {
    	
        head = new Node(Integer.MIN_VALUE);
        
    }

    public Node getFirst() {
    	
        return head.next;
        
    }

    public Node getLast() {
    	
        if (head.next == null) return null;
        Node current = head.next;
        while (current.next != null) current = current.next;
        return current;
        
    }
    

    public void append(int newValue) {
    	
        Node n = new Node(newValue);
        Node last = getLast();
        if (last == null) head.next = n;
        else last.next = n;
        
    }

    public Node findFirst(int value) {
    	
        Node current = head.next;
        while (current != null) {
        	
            if (current.value == value) return current;
            current = current.next;
            
        }
        
        return null;
        
    }

    public boolean insertAfter(int preValue, int newValue) {
    	
        Node pos = findFirst(preValue);
        if (pos == null) return false;
        Node n = new Node(newValue);
        n.next = pos.next;
        pos.next = n;
        
        return true;
        
    }

    public boolean delete(int value) {
    	
        Node prev = head;
        Node current = head.next;

        while (current != null) {
        	
            if (current.value == value) {
            	
                prev.next = current.next;
                return true;
                
            }
            
            prev = current;
            current = current.next;
            
        }
        
        return false;
        
    }
    
}

