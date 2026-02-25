package edu.icet.ecom.service;

import edu.icet.ecom.model.Customer;
import edu.icet.ecom.model.Item;

import java.util.List;

public interface ItemService {
    int addItem(Item item);
    boolean updateItem(Item item);
    boolean deleteItem(String itemCode);
    List<Item> getAll();
}
