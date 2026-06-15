package lk.ijse.aad_task.service.impl;

import lk.ijse.aad_task.dto.ItemDTO;
import lk.ijse.aad_task.entity.Items;
import lk.ijse.aad_task.repository.ItemRepository;
import lk.ijse.aad_task.service.ItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;
    public ItemServiceImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }
    @Override
    public void saveItem(ItemDTO itemDTO) {
        try {
            Items  items = new Items();
            items.setItemName(itemDTO.getItemName());
            items.setItemPrice(itemDTO.getItemPrice());
            items.setItemQty(itemDTO.getItemQty());
            itemRepository.save(items);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateItem(ItemDTO itemDTO) {
        try {
            Optional<Items> itemsOptional = itemRepository.findById(itemDTO.getItemId());
            if (!itemsOptional.isPresent()) {
                throw new RuntimeException("Item not found");
            }
            Items  items = itemsOptional.get();
            items.setItemName(itemDTO.getItemName());
            items.setItemPrice(itemDTO.getItemPrice());
            items.setItemQty(itemDTO.getItemQty());
            itemRepository.save(items);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ItemDTO getItemById(Long id) {
        try {
            Optional<Items> optionalItem = itemRepository.findById(id);
            if (!optionalItem.isPresent()) {
                throw new RuntimeException("Item not found");
            }
            Items items = optionalItem.get();
            ItemDTO itemDTO = new ItemDTO();
            itemDTO.setItemId(items.getItemId());
            itemDTO.setItemName(items.getItemName());
            itemDTO.setItemPrice(items.getItemPrice());
            itemDTO.setItemQty(items.getItemQty());
            return itemDTO;
        } catch (Exception e) {
            log.info("Error occurred while fetching item by id: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ItemDTO> getAllItems() {
        try {
            List<Items> itemsList = itemRepository.findAll();
            List<ItemDTO> itemDTOList = new ArrayList<>();
            for (Items items : itemsList) {
                ItemDTO itemDTO = new ItemDTO();
                itemDTO.setItemId(items.getItemId());
                itemDTO.setItemName(items.getItemName());
                itemDTO.setItemPrice(items.getItemPrice());
                itemDTO.setItemQty(items.getItemQty());
                itemDTOList.add(itemDTO);
            }
            return itemDTOList;
        } catch (Exception e) {
            log.info("Error occurred while fetching all items: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
