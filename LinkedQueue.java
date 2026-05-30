package hw5;

import java.util.Iterator;
import java.util.NoSuchElementException;




public class LinkedQueue<E> implements QueueInterface<E> {
	private int count;
	private Node<E> last;  //last
	private Node<E> first;  //first
public LinkedQueue() {
	this.first=null;
	this.last=null;
	this.count=0;
}
public LinkedQueue(int s) {
	this.first=null;
	this.last=null;
	this.count=0;
}
	@Override
	public Iterator<E> iterator() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return (this.count==0);
		
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		
		return this.count;
	}

	@Override	
	public QueueInterface<E> copy() {
		QueueInterface<E> copy = new LinkedQueue<E>(this.count);
		if (this.isEmpty()) {
			return copy;
		}
		LinkedQueue<E> node = new LinkedQueue<E>();
		Node<E> currentNode = this.first;
		
		int curr = 0;
		while (curr < this.count) {
			
			copy.enqueue(currentNode.getElement());
			currentNode=currentNode.getNext();


			curr++;
		}

		return copy;

	}

	@Override
	public void enqueue(E element) throws IllegalStateException, NullPointerException {
		if(element ==null) {
			throw new NullPointerException("");
		}
		Node<E> newNode = new Node<E>(element);
		if(this.isEmpty()) {
			this.last= newNode;
			this.first=newNode;
			this.count++;
		}else {
		this.last.setNext(newNode);
		newNode.setPrevious(this.last);
		this.last=newNode;
		this.count++;
		
		}
	}

	@Override
	public E peek() {
		if(this.count==0) {
			return null;
		}
		return this.first.getElement();
	}

	@Override
	public E dequeue() {
		if(this.count==0) {
			return null;
		}
		E temp = (E)this.first.getElement();
		Node<E> newFront = this.first.getNext();
		if(this.count==1) {
			this.removeAll();
			
		}
		else {
	
	//this.top.setNext(this.top.getNext());
	this.first=newFront;
	this.first.setPrevious(null);
	this.count--;
	
		}
		return temp;
	}

	@Override
	public E dequeue(int index) throws NoSuchElementException {
		if(index < 0 || index >= this.count) {
			throw new NoSuchElementException("");
		}
		Node<E> currentNode = this.first;
		Node<E> previousNode = null;
		int curr = 0;
		while (curr < index) {
			previousNode = currentNode;
			currentNode = currentNode.getNext();
			curr++;
		}
		E temp = currentNode.getElement();
		previousNode.setNext(currentNode.getNext());
		currentNode.setPrevious(previousNode);
		return temp;
		
	}

	@Override
	public void removeAll() {
		this.last=null;
		this.first=null;
		this.count=0;
		
	}

}
