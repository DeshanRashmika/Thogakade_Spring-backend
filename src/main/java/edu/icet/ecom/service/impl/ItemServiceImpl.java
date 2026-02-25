package edu.icet.ecom.service.impl;

import edu.icet.ecom.model.Item;
import edu.icet.ecom.repository.ItemRepository;
import edu.icet.ecom.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    @Override
    public int addItem(Item item) {
        return itemRepository.addItem(item);
    }

    @Override
    public boolean updateItem(Item item) {
        return itemRepository.updateItem(item);
    }

    @Override
    public boolean deleteItem(String itemCode) {
        return itemRepository.deleteItem(itemCode);
    }

    @Override
    public List<Item> getAll() {
        return itemRepository.getAll();
    }
}
