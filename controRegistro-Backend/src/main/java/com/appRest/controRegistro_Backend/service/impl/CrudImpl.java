package com.appRest.controRegistro_Backend.service.impl;

import com.appRest.controRegistro_Backend.exception.ModelNotFoundException;
import com.appRest.controRegistro_Backend.repo.IGenericRepo;
import com.appRest.controRegistro_Backend.service.ICRUD;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public abstract class CrudImpl<T, ID> implements ICRUD<T, ID> {

    protected abstract IGenericRepo<T, ID> getRepo();

    @Override
    public T save(T t) throws Exception {
        return getRepo().save(t);
    }

    @Override
    public T update(T t, ID id) throws Exception {
        this.getRepo().findById(id).orElseThrow(() -> new ModelNotFoundException("ID NOT FOUND: " + id));
        return this.getRepo().save(t);
    }

    @Override
    public List<T> findAll() throws Exception {
        return this.getRepo().findAll();
    }

    @Override
    public T findById(ID id) throws Exception {
        return this.getRepo().findById(id).orElseThrow(() -> new ModelNotFoundException("ID NOT FOUND: " + id));
    }

    @Override
    public void delete(ID id) throws Exception {
        this.getRepo().findById(id).orElseThrow(() -> new ModelNotFoundException("ID NOT FOUND: " + id));
        this.getRepo().deleteById(id);
    }

    @Override
    public Page<T> listPage(Pageable pageable) throws Exception {
        return this.getRepo().findAll(pageable);
    }
}
