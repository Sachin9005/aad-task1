package lk.ijse.aad_task.controller;

import lk.ijse.aad_task.dto.ItemDTO;
import lk.ijse.aad_task.service.ItemService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "v1/items")
public class ItemController {
    private final ItemService itemService;
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }
    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public String createItem(@RequestBody ItemDTO itemDTO) {
        itemService.saveItem(itemDTO);
        return "Item saved successfully";
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public String updateItem(@RequestBody ItemDTO itemDTO) {
        itemService.updateItem(itemDTO);
        return "Item updated successfully";
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ItemDTO> getAllItems() {
        return itemService.getAllItems();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ItemDTO getItemById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }

}
