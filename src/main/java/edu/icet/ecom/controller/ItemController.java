package edu.icet.ecom.controller;


import edu.icet.ecom.model.Item;
import edu.icet.ecom.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/item")
@RequiredArgsConstructor
@CrossOrigin

public class ItemController {
    private final ItemService itemService;

    @GetMapping("/all")
    public List<Item> getAllItems() {
        return itemService.getAll();
    }
    @PostMapping("/add")
    public int addItem(@RequestBody Item item) {
        return itemService.addItem(item);
    }
    @PutMapping("/update")
    public boolean updateItem(@RequestBody Item item) {
        return itemService.updateItem(item);
    }
    @DeleteMapping("/delete/{itemCode}")
    public boolean deleteItem(@PathVariable String itemCode) {
        return itemService.deleteItem(itemCode);
    }
}
