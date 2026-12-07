package service.impl;

import DTO.SparePartsDTO;
import repository.SparePartsRepository;
import service.SparePartsService;


public class SparePartsServiceimpl implements SparePartsService {

    SparePartsRepository repository = new SparePartsRepository();

    @Override
    public void sparePartsDataSaved(SparePartsDTO sparePartsDTO) {

    }
}
