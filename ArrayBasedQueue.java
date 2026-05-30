package hw5;

import java.util.Iterator;
import java.util.NoSuchElementException;


public class ArrayBasedQueue<E> implements QueueInterface<E>  {
private final int size =10000;
private int count;
//private int front;
//private int back;
//private E head;
private Object [] arr;

public ArrayBasedQueue() {
	this.count=0;
	this.arr=new Object[size];
//	this.front=-1;
//	this.back=-1;
}
public ArrayBasedQueue(int s) {
	this.count=0;
	this.arr=new Object[size];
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
		QueueInterface<E> copy = new ArrayBasedQueue<E>(this.count);
		for(int i=0; i <this.count; i++) {
			copy.enqueue((E) arr[i]);
		}
		return copy;
		
	}

	@Override
	public void enqueue(E element) throws IllegalStateException, NullPointerException {
		if(element ==null) {
			throw new  NullPointerException("");
		}
		if(this.count==size) {
			throw new IllegalStateException("");
		}
		
		this.arr[this.count]=element;
		this.count++;
	}

	@Override
	public E peek() {
		if(this.count==0) {
			return null;
		}else {
			return (E) arr[0];
		}
	}

	@Override
	public E dequeue() {
		if(this.count==0) {
			return null;
		}
		E temp =(E) arr[0];
		for(int i =0;i < this.count-1;i++) {
			arr[i]=arr[i+1];
		}
		this.count--;
		return temp;
	}

	@Override
	public E dequeue(int index) throws NoSuchElementException {
		if(index >= this.count || index <0) {
			throw new NoSuchElementException("");
		}
		if(this.count==1||this.count-1 ==index) {
			this.dequeue();
		}
		E temp = (E) arr[index];
		for(int i= index; i < this.count-1; i++) {
			arr[i]= arr[i+1];
		}
		
		this.count--;
		return temp;
	}

	@Override
	public void removeAll() {
		this.arr= new Object[size];
		this.count=0;
		
	}

}
