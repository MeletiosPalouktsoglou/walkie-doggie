package gr.autismgroup.walkiedoggie.service;

import gr.autismgroup.walkiedoggie.dto.OwnerDto;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Validated
public interface OwnerService {

    OwnerDto getOwner(Long id);

    List<OwnerDto> getAllOwners();

    OwnerDto saveOwner(OwnerDto ownerDto);

    void deleteOwner(Long id);
}
