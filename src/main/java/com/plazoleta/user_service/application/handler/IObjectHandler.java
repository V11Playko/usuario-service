package com.plazoleta.user_service.application.handler;

import com.plazoleta.user_service.application.dto.request.ObjectRequestDto;
import com.plazoleta.user_service.application.dto.response.ObjectResponseDto;

import java.util.List;

public interface IObjectHandler {

    void saveObject(ObjectRequestDto objectRequestDto);

    List<ObjectResponseDto> getAllObjects();
}