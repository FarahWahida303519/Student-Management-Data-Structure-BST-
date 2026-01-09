package studentmanagementds;

import java.util.Vector;

public class BinarySearchTree {

    Node root;

    public BinarySearchTree() {
        root = null;
    }

    // ================= INSERT =================
    public void insert(Student data) {
        try {

            // check stud data empty or not
            if (data == null) {
                throw new Exception("Null data");
            }

            Node newNode = new Node(data);

            if (root == null) {
                root = newNode;
                return;
            }

            Node current = root;
            Node parent;

            while (true) {
                parent = current;

                if (data.compareTo(current.getValue()) < 0) {
                    current = current.getLeft();
                    if (current == null) {
                        parent.setLeft(newNode);
                        return;
                    }
                } else {
                    current = current.getRight();
                    if (current == null) {
                        parent.setRight(newNode);
                        return;
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Error inserting data into BST.");
        }
    }

    // ================= SEARCH =================
    public Student searchStudent(Node node, String matric) {
        try {

            // check current node / matric is empty or not
            // then stop searching
            if (node == null || matric == null) {
                return null;
            }

            int cmp = matric.compareTo(node.getValue().getMatricNo());

            if (cmp == 0) {
                return node.getValue();
            } else if (cmp < 0) {
                return searchStudent(node.getLeft(), matric);
            } else {
                return searchStudent(node.getRight(), matric);
            }

        } catch (Exception e) {
            System.out.println("Error searching data in BST.");
            return null;
        }
    }

    // ================= INORDER =================
    public Vector<Student> inorder(Node node) {

        Vector<Student> list = new Vector<>();

        try {

            if (node == null) {
                throw new Exception("Tree empty");
            }

            inorderRec(node, list);

            if (list.isEmpty()) {
                System.out.println("No records found.");
            }

        } catch (Exception e) {
            System.out.println("BST is empty.");
        }

        return list;
    }

    private void inorderRec(Node node, Vector<Student> list) {

        if (node == null) {
            return;
        }

        inorderRec(node.getLeft(), list);
        list.add(node.getValue());
        inorderRec(node.getRight(), list);
    }

    // ================= PREORDER =================
    public Vector<Student> preorder(Node node) {

        Vector<Student> list = new Vector<>();

        try {

            if (node == null) {
                throw new Exception("Tree empty");
            }

            preorderRec(node, list);

            if (list.isEmpty()) {
                System.out.println("No records found.");
            }

        } catch (Exception e) {
            System.out.println("BST is empty.");
        }

        return list;
    }

    private void preorderRec(Node node, Vector<Student> list) {

        if (node == null) {
            return;
        }

        list.add(node.getValue());
        preorderRec(node.getLeft(), list);
        preorderRec(node.getRight(), list);
    }

    // ================= POSTORDER =================
    public Vector<Student> postorder(Node node) {

        Vector<Student> list = new Vector<>();

        try {

            if (node == null) {
                throw new Exception("Tree empty");
            }

            postorderRec(node, list);

            if (list.isEmpty()) {
                System.out.println("No records found.");
            }

        } catch (Exception e) {
            System.out.println("BST is empty.");
        }

        return list;
    }

    private void postorderRec(Node node, Vector<Student> list) {

        if (node == null) {
            return;
        }

        postorderRec(node.getLeft(), list);
        postorderRec(node.getRight(), list);
        list.add(node.getValue());
    }
}
