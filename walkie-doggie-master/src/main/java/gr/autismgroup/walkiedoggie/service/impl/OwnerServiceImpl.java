package gr.autismgroup.walkiedoggie.service.impl;

import gr.autismgroup.walkiedoggie.dto.OwnerDto;
import gr.autismgroup.walkiedoggie.mapper.OwnerMapper;
import gr.autismgroup.walkiedoggie.models.Owner;
import gr.autismgroup.walkiedoggie.repository.OwnerRepository;
import gr.autismgroup.walkiedoggie.service.OwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OwnerServiceImpl implements OwnerService {

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private OwnerMapper ownerMapper;

    @Override
    public OwnerDto getOwner(Long id) {
        Owner owner = ownerRepository.findById(id).orElse(null);
        if (owner != null) {
            ownerMapper.ownerToOwnerDto(owner);
        }
        return null;
    }

    @Override
    public List<OwnerDto> getAllOwners() {
        List<Owner> owners = ownerRepository.findAll();
        return ownerMapper.ownerListToOwnerDtoList(owners);
    }

    @Override
    public OwnerDto saveOwner(OwnerDto ownerDto) {
        Owner owner = ownerRepository.save(ownerMapper.ownerDtoToOwner(ownerDto));
        return getOwner(owner.getId());
    }

    @Override
    public void deleteOwner(Long id) {
        ownerRepository.deleteById(id);
    }
}
