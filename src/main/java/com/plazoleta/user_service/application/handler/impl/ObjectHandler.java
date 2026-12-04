package com.plazoleta.user_service.application.handler.impl;

import com.plazoleta.user_service.application.dto.request.ObjectRequestDto;
import com.plazoleta.user_service.application.dto.response.ObjectResponseDto;
import com.plazoleta.user_service.application.handler.IObjectHandler;
import com.plazoleta.user_service.application.mapper.IObjectRequestMapper;
import com.plazoleta.user_service.application.mapper.IObjectResponseMapper;
import com.plazoleta.user_service.domain.api.IObjectServicePort;
import com.plazoleta.user_service.domain.model.ObjectModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ObjectHandler implements IObjectHandler {

    private final IObjectServicePort objectServicePort;
    private final IObjectRequestMapper objectRequestMapper;
    private final IObjectResponseMapper objectResponseMapper;

    @Override
    public void saveObject(ObjectRequestDto objectRequestDto) {
        ObjectModel objectModel = objectRequestMapper.toObject(objectRequestDto);
        objectServicePort.saveObject(objectModel);
    }

    @Override
    public List<ObjectResponseDto> getAllObjects() {
        return objectResponseMapper.toResponseList(objectServicePort.getAllObjects());
    }
}