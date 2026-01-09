/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentmanagementds;

/**
 *
 * @author HP
 */
public class Node {
    // instance variable
    private Student value;
    private Node left, right;

    // constructor
    public Node(Student value) {
        this.value = value;
        left = right = null;
    }

    public Student getValue() {
        return value;
    }

    public Node getLeft() {
        return left;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public Node getRight() {
        return right;
    }

    public void setRight(Node right) {
        this.right = right;
    }
}
