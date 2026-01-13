package gr.autismgroup.walkiedoggie.mapper;

import gr.autismgroup.walkiedoggie.dto.OwnerDto;
import gr.autismgroup.walkiedoggie.models.Owner;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface OwnerMapper {

    OwnerMapper INSTANCE = Mappers.getMapper(OwnerMapper.class);

    OwnerDto ownerToOwnerDto(Owner owner);

    Owner ownerDtoToOwner(OwnerDto ownerDto);

    List<OwnerDto> ownerListToOwnerDtoList(List<Owner> owners);

    List<Owner> ownerDtoListToOwnerList(List<OwnerDto> ownerDtoList);

}
