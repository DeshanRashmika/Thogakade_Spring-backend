package edu.icet.ecom.repository;

import edu.icet.ecom.model.Item;

import java.util.List;

public interface ItemRepository {
    int addItem(Item item);
    boolean updateItem(Item item);
    boolean deleteItem(String itemCode);
    List<Item> getAll();
}
