public class RedBlackTree {

    private static class Node {
        int value;
        boolean color;
        Node left, right, parent;

        Node(int value) {
            this.value = value;
            this.color = true;
            this.left = this.right = this.parent = null;
        }
    }

    private Node root;
    private final Node NILL;
    private long operations = 0;

    public RedBlackTree() {
        NILL = new Node(0);
        NILL.color = false;
        root = NILL;
    }

    public long getOperations() { return operations; }
    public void resetOperations() { operations = 0; }

    private void leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        if (y.left != NILL) {
            y.left.parent = x;
        }
        y.parent = x.parent;
        if (x.parent == null) {
            this.root = y;
        } else if (x == x.parent.left) {
            x.parent.left = y;
        } else {
            x.parent.right = y;
        }
        y.left = x;
        x.parent = y;
        operations++;
    }

    private void rightRotate(Node x) {
        Node y = x.left;
        x.left = y.right;
        if (y.right != NILL) {
            y.right.parent = x;
        }
        y.parent = x.parent;
        if (x.parent == null) {
            this.root = y;
        } else if (x == x.parent.right) {
            x.parent.right = y;
        } else {
            x.parent.left = y;
        }
        y.right = x;
        x.parent = y;
        operations++;
    }

    public void insert(int value) {
        Node x = new Node(value);
        x.left = NILL;
        x.right = NILL;
        Node p = null;
        Node current = root;
        while (current != NILL) {
            p = current;
            if (x.value < current.value) {
                current = current.left;
            } else {
                current = current.right;
            }
            operations++;
        }
        x.parent = p;
        if (p == null) {
            root = x;
        } else if (x.value < p.value) {
            p.left = x;
        } else {
            p.right = x;
        }
        if (x.parent == null) {
            x.color = false;
            return;
        }
        if (x.parent.color == false) {
            return;
        }
        fixInsert(x);
    }
    public void fixInsert(Node x) {
        while (x.parent != null && x.parent.color == true) {

            Node p = x.parent;
            Node g = p.parent;

            Node u;
            if (p == g.left) {
                u = g.right;
            } else {
                u = g.left;
            }
            if (u.color == true) {
                p.color = false;
                u.color = false;
                g.color = true;
                x = g;
                operations++;
            }
            else {
                if (g.left == p) {
                    if (x == p.right) {
                        leftRotate(p);
                        x = p;
                        p = x.parent;
                    }
                    p.color = false;
                    g.color = true;
                    rightRotate(g);
                }
                else {
                    if (x == p.left) {
                        rightRotate(p);
                        x = p;
                        p = x.parent;
                    }
                    p.color = false;
                    g.color = true;
                    leftRotate(g);
                }
            }
        }
        root.color = false;
    }

    public boolean search(int value) {
        Node current = root;
        while (current != NILL) {
            operations++;
            if (value == current.value) return true;
            current = (value < current.value) ? current.left : current.right;
        }
        return false;
    }

    private void transplant(Node u, Node v) {
        if (u.parent == null) {
            this.root = v;
        } else if (u == u.parent.left) {
            u.parent.left = v;
        } else {
            u.parent.right = v;
        }
        v.parent = u.parent;
        operations++;
    }

    private Node minimum(Node x) {
        while (x.left != NILL) {
            x = x.left;
            operations++;
        }
        return x;
    }

    public void delete(int value) {
        Node z = root;
        while (z != NILL) {
            operations++;
            if (value == z.value) break;
            z = (value < z.value) ? z.left : z.right;
        }
        if (z == NILL) return;
        Node y = z;
        boolean yColor = y.color;
        Node x;
        if (z.left == NILL) {
            x = z.right;
            transplant(z, z.right);
        } else if (z.right == NILL) {
            x = z.left;
            transplant(z, z.left);
        } else {
            y = minimum(z.right);
            yColor = y.color;
            x = y.right;
            if (y.parent == z) {
                x.parent = y;
            } else {
                transplant(y, y.right);
                y.right = z.right;
                y.right.parent = y;
            }
            transplant(z, y);
            y.left = z.left;
            y.left.parent = y;
            y.color = z.color;
        }
        if (yColor == false) {
            fixDelete(x);
        }
        operations++;
    }

    public void fixDelete(Node x) {

        while (x != root && x.color == false) {
            Node p = x.parent;
            Node s;
            if (x == p.left) {
                s = p.right;
                if (s.color == true) {
                    s.color = false;
                    p.color = true;
                    leftRotate(p);
                    s = p.right;
                    operations++;
                }
                if (s.left.color == false && s.right.color == false) {
                    s.color = true;
                    x = p;
                    operations++;
                } else {
                    if (s.right.color == false) {
                        s.left.color = false;
                        s.color = true;
                        rightRotate(s);
                        s = p.right;
                        operations++;
                    }
                    s.color = p.color;
                    p.color = false;
                    s.right.color = false;
                    leftRotate(p);
                    x = root;
                    operations++;
                }
            } else {
                s = p.left;
                if (s.color == true) {
                    s.color = false;
                    p.color = true;
                    rightRotate(p);
                    s = p.left;
                    operations++;
                }
                if (s.right.color == false && s.left.color == false) {
                    s.color = true;
                    x = p;
                    operations++;
                } else {
                    if (s.left.color == false) {
                        s.right.color = false;
                        s.color = true;
                        leftRotate(s);
                        s = p.left;
                        operations++;
                    }
                    s.color = p.color;
                    p.color = false;
                    s.left.color = false;
                    rightRotate(p);
                    x = root;
                    operations++;
                }
            }
        }
        x.color = false;
    }
}
