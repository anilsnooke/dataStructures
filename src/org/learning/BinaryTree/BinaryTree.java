package org.learning.BinaryTree;

/**
 * @author Anil Trisal
 */
public interface BinaryTree<E> {

	void insertNode(E x);

	boolean contains(E e);

	E deleteNode(E e);

	void displayNodes();

	void clear();
}
