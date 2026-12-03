package com.mycompany.inventorysystem;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

public class ProductHashMap {

    private final HashMap<Long, Product> productMap = new HashMap<>();

    
    public boolean addProduct(Product product) {
        if (product == null || productMap.containsKey(product.getProductId())) {
            return false;
        }

        productMap.put(product.getProductId(), product);
        return true;
    }

    
    public Product getProduct(long productId) {
        return productMap.get(productId);
    }

    
    public boolean updateProduct(Product product) {
        if (product == null || !productMap.containsKey(product.getProductId())) {
            return false;
        }

        productMap.put(product.getProductId(), product);
        return true;
    }

    
    public boolean removeProduct(long productId) {
        return productMap.remove(productId) != null;
    }

    
    public boolean containsProduct(long productId) {
        return productMap.containsKey(productId);
    }

   
    public Collection<Product> getAllProducts() {
        return new ArrayList<>(productMap.values());
    }

    
    public int size() {
        return productMap.size();
    }

    
    public void clear() {
        productMap.clear();
    }
}
