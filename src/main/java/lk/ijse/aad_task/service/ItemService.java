package lk.ijse.aad_task.service;

import lk.ijse.aad_task.dto.ItemDTO;

import java.util.List;

public interface ItemService {
    void saveItem(ItemDTO itemDTO);
    void updateItem(ItemDTO itemDTO);
    ItemDTO getItemById(Long id);
    List<ItemDTO> getAllItems();
}
