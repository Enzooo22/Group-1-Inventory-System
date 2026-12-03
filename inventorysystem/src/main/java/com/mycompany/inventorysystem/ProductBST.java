
package com.mycompany.inventorysystem;

import java.util.LinkedList;

public class ProductBST {

    private static class Node {
        String category;
        LinkedList<Product> products;
        Node left;
        Node right;

        Node(Product product) {
            category = product.getCategory().trim();
            products = new LinkedList<>();
            products.add(product);
        }
    }

    private Node root;

    public void insert(Product product) {
        if (product == null) {
            return;
        }

        root = insert(root, product);
    }

    private Node insert(Node node, Product product) {
        if (node == null) {
            return new Node(product);
        }

        String category = product.getCategory().trim();
        int comparison = category.compareToIgnoreCase(node.category);

        if (comparison < 0) {
            node.left = insert(node.left, product);
        } else if (comparison > 0) {
            node.right = insert(node.right, product);
        } else {
            node.products.add(product);
        }

        return node;
    }

    public LinkedList<Product> searchByCategory(String category) {
        Node current = root;

        while (current != null) {
            int comparison = category.trim().compareToIgnoreCase(current.category);

            if (comparison == 0) {
                return new LinkedList<>(current.products);
            } else if (comparison < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return new LinkedList<>();
    }

    public LinkedList<Product> getAllProductsInOrder() {
        LinkedList<Product> result = new LinkedList<>();
        traverseInOrder(root, result);
        return result;
    }

    private void traverseInOrder(Node node, LinkedList<Product> result) {
        if (node == null) {
            return;
        }

        traverseInOrder(node.left, result);
        result.addAll(node.products);
        traverseInOrder(node.right, result);
    }

    public boolean removeProduct(long productId, String category) {
        boolean[] removed = {false};
        root = remove(root, productId, category, removed);
        return removed[0];
    }

    private Node remove(Node node, long productId, String category, boolean[] removed) {
        if (node == null) {
            return null;
        }

        int comparison = category.trim().compareToIgnoreCase(node.category);

        if (comparison < 0) {
            node.left = remove(node.left, productId, category, removed);
        } else if (comparison > 0) {
            node.right = remove(node.right, productId, category, removed);
        } else {
            for (int i = 0; i < node.products.size(); i++) {
                if (node.products.get(i).getProductId() == productId) {
                    node.products.remove(i);
                    removed[0] = true;
                    break;
                }
            }

            if (node.products.isEmpty()) {
                if (node.left == null) {
                    return node.right;
                }

                if (node.right == null) {
                    return node.left;
                }

                Node successor = findMinimum(node.right);
                node.category = successor.category;
                node.products = new LinkedList<>(successor.products);
                node.right = removeMinimum(node.right);
            }
        }

        return node;
    }

    private Node findMinimum(Node node) {
        while (node.left != null) {
            node = node.left;
        }

        return node;
    }

    private Node removeMinimum(Node node) {
        if (node.left == null) {
            return node.right;
        }

        node.left = removeMinimum(node.left);
        return node;
    }

    public void clear() {
        root = null;
    }
}
