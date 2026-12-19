public class PhoneHashTable {
    private Node[] buckets;
    private int elementCount;
    private final double maxLoadFactor;

    public PhoneHashTable(int initialCapacity, double maxLoadFactor) {
        this.buckets = new Node[initialCapacity];
        this.maxLoadFactor = maxLoadFactor;
        this.elementCount = 0;
    }

    private int hash(long key) {
        return (int) (key % buckets.length);
    }

    public boolean contains(long key) {
        Node current = buckets[hash(key)];
        while (current != null) {
            if (key == current.key) {
                return true;
            }
            if (key < current.key) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return false;
    }

    public boolean insert(long key) {
        if (contains(key)) {
            return false;
        }

        if ((elementCount + 1.0) / buckets.length > maxLoadFactor) {
            rehash(buckets.length * 2);
        }

        int index = hash(key);
        buckets[index] = insertNode(buckets[index], key);
        elementCount++;
        return true;
    }

    private Node insertNode(Node root, long key) {
        if (root == null) {
            return new Node(key);
        }
        if (key < root.key) {
            root.left = insertNode(root.left, key);
        } else if (key > root.key) {
            root.right = insertNode(root.right, key);
        }
        return root;
    }

    public boolean remove(long key) {
        if (!contains(key)) {
            return false;
        }
        int index = hash(key);
        buckets[index] = removeNode(buckets[index], key);
        elementCount--;
        return true;
    }

    private Node removeNode(Node root, long key) {
        if (key < root.key) {
            root.left = removeNode(root.left, key);
        } else if (key > root.key) {
            root.right = removeNode(root.right, key);
        } else {
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }

            Node successor = findMinimum(root.right);
            root.key = successor.key;
            root.right = removeNode(root.right, successor.key);
        }
        return root;
    }

    private Node findMinimum(Node root) {
        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public void printTable() {
        System.out.println("=== Содержимое хеш-таблицы ===");
        System.out.println("Ячеек: " + buckets.length
                + " | элементов: " + elementCount
                + " | загрузка: "
                + String.format("%.2f", (double) elementCount / buckets.length));
        for (int i = 0; i < buckets.length; i++) {
            if (buckets[i] == null) {
                System.out.println("\nЯчейка " + i + " — пусто");
            } else {
                System.out.println("\nЯчейка " + i + " — здесь хранятся эти номера:");
                printTree(buckets[i], "", "Корень", true);
            }
        }
    }

    private void printTree(Node root, String prefix, String relation, boolean isLast) {
        if (root == null) {
            return;
        }

        if (relation.equals("Корень")) {
            System.out.println("  Корень: " + root.key);
        } else {
            System.out.println(prefix + (isLast ? "`-- " : "|-- ")
                    + relation + ": " + root.key);
        }

        String childPrefix = relation.equals("Корень")
                ? "  "
                : prefix + (isLast ? "    " : "|   ");

        if (root.left != null) {
            printTree(root.left, childPrefix, "Левый потомок (меньше)", root.right == null);
        }
        if (root.right != null) {
            printTree(root.right, childPrefix, "Правый потомок (больше)", true);
        }
    }

    private void rehash(int newCapacity) {
        Node[] oldBuckets = buckets;
        buckets = new Node[newCapacity];
        elementCount = 0;
        for (int i = 0; i < oldBuckets.length; i++) {
            moveNodes(oldBuckets[i]);
        }
    }

    private void moveNodes(Node root) {
        if (root == null) {
            return;
        }
        int index = hash(root.key);
        buckets[index] = insertNode(buckets[index], root.key);
        elementCount++;
        moveNodes(root.left);
        moveNodes(root.right);
    }
}
