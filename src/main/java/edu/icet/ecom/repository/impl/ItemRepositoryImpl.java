package edu.icet.ecom.repository.impl;

import edu.icet.ecom.model.Item;
import edu.icet.ecom.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor

public class ItemRepositoryImpl implements ItemRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public int addItem(Item item) {
        String sql = "INSERT INTO item VALUES(?,?,?,?,?)";
        return jdbcTemplate.update(sql,
                item.getItemCode(),
                item.getDescription(),
                item.getPackSize(),
                item.getUnitPrice(),
                item.getQtyOnHand()
        );
    }

    @Override
    public boolean updateItem(Item item) {
        String sql = "UPDATE item SET description=?, unit_price=?, qty_on_hand=? WHERE item_code=?";
        return jdbcTemplate.update(sql,
                item.getDescription(),
                item.getUnitPrice(),
                item.getQtyOnHand(),
                item.getItemCode()
        ) > 0;
    }

    @Override
    public boolean deleteItem(String itemCode) {
        String sql = "DELETE FROM item WHERE item_code=?";
        return jdbcTemplate.update(sql, itemCode) > 0;
    }

    @Override
    public List<Item> getAll() {
        String sql = "SELECT * FROM item";

        List<Item> ItemList= jdbcTemplate.query(sql, (rs, rowNum) -> {
            Item item = new Item();
            item.setItemCode(rs.getString(1));
            item.setDescription(rs.getString(2));
            item.setPackSize(rs.getString(3));
            item.setUnitPrice(rs.getDouble(4));
            item.setQtyOnHand(rs.getInt(5));
            return item;
        });

        return ItemList;
    }
}
