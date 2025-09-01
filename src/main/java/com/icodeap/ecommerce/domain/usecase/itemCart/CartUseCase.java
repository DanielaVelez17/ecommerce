package com.icodeap.ecommerce.domain.usecase.itemCart;

import com.icodeap.ecommerce.domain.model.itemCart.ItemCart;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CartUseCase {

    private List<ItemCart> itemCarts;
    private HashMap<Integer, ItemCart> itemCartHashMap;//Para asegurar que no meta productos repetidos

    public CartUseCase() {
        this.itemCarts = new ArrayList<>();
        this.itemCartHashMap = new HashMap<>();
    }

    public void addItemCart(Integer quantity, Integer idProduct, String nameProduct, BigDecimal price){
        ItemCart itemCart = new ItemCart(idProduct, nameProduct, quantity, price);
        itemCartHashMap.put(itemCart.getIdProduct(), itemCart);
        fillList();
    }

    public BigDecimal getTotalCart(){
        BigDecimal total = BigDecimal.ZERO;
        for (ItemCart itemCart: itemCarts){
            total = total.add(itemCart.getTotalPriceItem());
        }
        return total;
    }

    public void removeItemCart(Integer idProduct){
        itemCartHashMap.remove(idProduct);
        fillList();
    }

    public void removeAllItemsCart(){
        itemCartHashMap.clear();
        itemCarts.clear();
    }

    private void fillList(){
        itemCarts.clear();
        itemCartHashMap.forEach(
                ((integer, itemCart) -> itemCarts.add(itemCart))
        );
    }

    //Para ver por consola
    public List<ItemCart> getItemCarts(){
        return itemCarts;
    }
}
