package gr.autismgroup.walkiedoggie.contoller;

import gr.autismgroup.walkiedoggie.dto.OwnerDto;
import gr.autismgroup.walkiedoggie.service.impl.OwnerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owner")
public class OwnerController {

    @Autowired
    private OwnerServiceImpl ownerService;

    @GetMapping(value = "/all")
    public List<OwnerDto> getAllOwners() {
        return ownerService.getAllOwners();
    }

    @GetMapping(value = "/id/")
    public OwnerDto getOwnerById(@RequestParam Long id) {
        return ownerService.getOwner(id);
    }

    @PostMapping(value = "/save")
    public OwnerDto saveOwner(@RequestBody OwnerDto ownerDto) {
        return ownerService.saveOwner(ownerDto);
    }

    @DeleteMapping(value = "/delete/")
    public void deleteOwner(@RequestParam Long id) {
        ownerService.deleteOwner(id);
    }
}
