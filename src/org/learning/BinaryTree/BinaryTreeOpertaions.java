/**
 * 
 */
package org.learning.BinaryTree;

/**
 * @author Anil Trisal
 */
public class BinaryTreeOpertaions {
	public static void main(String[] args) {
		BinaryTree<Integer> bt = new BinaryTreeImpl<Integer>();
		bt.insertNode(30);
		bt.insertNode(70);
		bt.insertNode(50);
		bt.insertNode(90);
		bt.insertNode(40);
		bt.insertNode(60);
		bt.insertNode(80);
		bt.insertNode(100);
		bt.insertNode(35);
		bt.insertNode(55);
		bt.insertNode(65);
		bt.insertNode(75);
		bt.insertNode(105);
		bt.insertNode(110);
		bt.insertNode(39);
		bt.insertNode(79);
		bt.insertNode(129);
		// bt.insertNode("l");
		// bt.insertNode("d");
		// bt.insertNode("q");
		// bt.insertNode("c");
		// bt.insertNode("m");
		System.out.println(bt.contains(79));
		bt.displayNodes();
		System.out.println();
		System.out.println("after display");
		bt.deleteNode(79);
		bt.displayNodes();
	}

}
