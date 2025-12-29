package com.rcfood.model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class CartCreator {
    private Map<Integer, CartItems> cart;

    public CartCreator() {
        cart = new HashMap<Integer, CartItems>();
    }

    public void addCartItem(CartItems ci) {
        if(cart.containsKey(ci.getMenuId())) {
            CartItems cr = cart.get(ci.getMenuId());
            cr.setQuantity(cr.getQuantity() + ci.getQuantity());
        } else {
            cart.put(ci.getMenuId(), ci);
        }
    }

    public void updateCartItem(int itemId, int quantity) {
        if(cart.containsKey(itemId)) {
            cart.get(itemId).setQuantity(quantity);
        }
    }

    public void deleteCartItem(int itemId) {
        cart.remove(itemId);
    }

    public Collection<CartItems> getAllItems() {
        return cart.values();
    }
}
