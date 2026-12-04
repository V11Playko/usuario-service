package com.plazoleta.user_service.domain.api;

import com.plazoleta.user_service.domain.model.ObjectModel;

import java.util.List;

public interface IObjectServicePort {

    void saveObject(ObjectModel objectModel);

    List<ObjectModel> getAllObjects();
}