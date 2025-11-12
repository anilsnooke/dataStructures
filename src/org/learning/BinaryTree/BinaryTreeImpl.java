/**
 * 
 */
package org.learning.BinaryTree;

/**
 * @author Anil Trisal
 */
public class BinaryTreeImpl<E> implements BinaryTree<E> {
	private Node<E> rootNode;
	private int noOfNodes;

	@Override
	public void insertNode(E e) {
		if (rootNode == null) {
			rootNode = new Node<E>(e, null);
			noOfNodes++;
			return;
		}
		if (e == null) {
			throw new NullPointerException();
		}
		Comparable<E> k = null;
		if (e instanceof Comparable) {
			k = (Comparable<E>) e;
		}
		int cmp;
		Node<E> current = rootNode;
		Node<E> parent = null;
		do {
			parent = current;
			cmp = k.compareTo(current.e);
			if (cmp < 0)
				current = current.leftChild;
			else if (cmp > 0)
				current = current.rightChild;
		} while (current != null);
		Node<E> newNode = new Node<E>(e, parent);
		if (cmp < 0)
			parent.leftChild = newNode;
		else
			parent.rightChild = newNode;
		noOfNodes++;
	}

	@Override
	public boolean contains(E e) {
		return getNode(e) != null;
	}

	private Node<E> getNode(E e) {
		if (e == null) {
			throw new NullPointerException();
		}
		Comparable<E> k = null;
		if (e instanceof Comparable) {
			k = (Comparable<E>) e;
		} else
			throw new RuntimeException("Implement comparable interface");
		int cmp;
		Node<E> current = rootNode;
		while (current != null) {
			cmp = k.compareTo(current.e);
			if (cmp < 0)
				current = current.leftChild;
			else if (cmp > 0)
				current = current.rightChild;
			else
				return current;
		}
		return null;
	}

	@Override
	public E deleteNode(E e) {
		Node<E> deletedNode = getNode(e);
		if (deletedNode == null) {
			return null;
		}
		Node<E> savedDeletedNode = deletedNode;
		remove(deletedNode);
		return savedDeletedNode.e;
	}

	private void remove(Node<E> deletedNode) {
		noOfNodes--;

		// right and left child is present
		if (deletedNode.leftChild != null && deletedNode.rightChild != null) {
			Node<E> successor = getSuccessor(deletedNode);
			if (deletedNode == deletedNode.parent.rightChild) {
				deletedNode.parent.rightChild = successor;
			} else if (deletedNode == deletedNode.parent.leftChild) {
				deletedNode.parent.leftChild = successor;
			}
			if (successor != deletedNode.rightChild) {
				successor.parent.leftChild = successor.rightChild;
				successor.leftChild = deletedNode.leftChild;
				successor.rightChild = deletedNode.rightChild;

			}
			successor.parent = deletedNode.parent;
			return;
		}
		// right or left child is present
		Node<E> replacement = (deletedNode.leftChild != null ? deletedNode.leftChild
				: deletedNode.rightChild);

		if (replacement != null) {
			// Link replacement to parent
			replacement.parent = deletedNode.parent;
			if (deletedNode.parent == null) {
				// return if we are the only node.
				rootNode = replacement;
			}
			if (deletedNode == deletedNode.parent.leftChild) {
				deletedNode.parent.leftChild = replacement;
			} else
				deletedNode.parent.rightChild = replacement;
		} else if (deletedNode.parent == null) {
			// return if we are the only node.
			rootNode = null;
		}// when no child is present
		else if (deletedNode.leftChild == null
				&& deletedNode.rightChild == null) {
			if (deletedNode == deletedNode.parent.leftChild) {
				deletedNode.parent.leftChild = null;
			}
			if (deletedNode == deletedNode.parent.rightChild) {
				deletedNode.parent.rightChild = null;
			}
			deletedNode.parent = null;
		}

	}

	private Node<E> getSuccessor(Node<E> deletedNode) {
		Node<E> nextNodeToTheRight = deletedNode.rightChild;
		if (nextNodeToTheRight != null) {
			while (nextNodeToTheRight.leftChild != null) {
				nextNodeToTheRight = nextNodeToTheRight.leftChild;
			}
		}
		return nextNodeToTheRight;
	}

	private static class Node<E> {
		E e;
		Node<E> leftChild;
		Node<E> rightChild;
		Node<E> parent;

		Node(E e, Node<E> parent) {
			this.e = e;
			this.parent = parent;
		}
	}

	@Override
	public void displayNodes() {
		Node<E> localRootNode = rootNode;
		inOrderTraversal(localRootNode);
		System.out.println("");
		preOrderTraversal(localRootNode);
		System.out.println("");
		postOrderTraversal(localRootNode);
	}

	private void inOrderTraversal(Node<E> localRootNode) {
		if (localRootNode != null) {
			inOrderTraversal(localRootNode.leftChild);
			System.out.print(localRootNode.e);
			System.out.print("  ");
			inOrderTraversal(localRootNode.rightChild);
		}
	}

	private void preOrderTraversal(Node<E> localRootNode) {
		if (localRootNode != null) {
			System.out.print(localRootNode.e);
			System.out.print("  ");
			preOrderTraversal(localRootNode.leftChild);
			preOrderTraversal(localRootNode.rightChild);
		}
	}

	private void postOrderTraversal(Node<E> localRootNode) {
		if (localRootNode != null) {
			postOrderTraversal(localRootNode.leftChild);
			postOrderTraversal(localRootNode.rightChild);
			System.out.print(localRootNode.e);
			System.out.print("  ");
		}
	}

	@Override
	public void clear() {
		noOfNodes = 0;
		rootNode = null;
	}

}
