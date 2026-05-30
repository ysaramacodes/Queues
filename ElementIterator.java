package hw5;

import java.util.Iterator;
import java.util.Vector;

public class ElementIterator<E> implements Iterator<E>{
//allows to cycle through a list.
	
	
	private Vector<E> queue;
	private int count;
	
//	public ElementIterator() {
//		
//	}
	@Override
	public boolean hasNext() {
	
	
		return (count<this.queue.size());
	}

	@Override
	public E next() {
		E nextElement =queue.get(count);
		count++;
		return nextElement;
	}

	public ElementIterator(Vector<E> elements) {
		this.queue=elements;
		this.count=0;
	}
	


}
