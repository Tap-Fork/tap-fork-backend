package com.restaurant.backend.dal.repositories;

import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import com.restaurant.backend.dal.interfaces.JpaItemRepository;
import com.restaurant.backend.dal.mappers.ItemMapper;
import com.restaurant.backend.dal.models.Item;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ItemRepositoryImpl implements ItemRepository {

    private final JpaItemRepository jpaItemRepository;



    private final ItemMapper itemMapper;

    public ItemRepositoryImpl(JpaItemRepository jpaItemRepository, ItemMapper itemMapper) {
        this.jpaItemRepository = jpaItemRepository;
        this.itemMapper = itemMapper;
    }

    @Override
    public ItemDomain save(ItemDomain item) {
        Item entity = itemMapper.ToEntity(item);

        Item saved = jpaItemRepository.save(entity);

        return itemMapper.ToDomain(saved);
    }

    @Override
    public List<ItemDomain> findByStatus(Status status) {
        return jpaItemRepository.findByStatus(status)
                .stream()
                .map(itemMapper::ToDomain)
                .toList();
    }

    @Override
    public Optional<ItemDomain> findById(Long id) {
        return jpaItemRepository.findById(id)
                .map(itemMapper::ToDomain);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaItemRepository.existsById(id);
    }

    @Override
    public List<ItemDomain> findDistinctBySubCategory(String subCategory){
        return jpaItemRepository.findDistinctBySubCategory(subCategory)
                .stream()
                .map(itemMapper::ToDomain)
                .toList();
    }
    public List<ItemDomain> findAll() {
        return jpaItemRepository.findAll().stream().map(itemMapper::ToDomain).toList();
    }
    @Override
    public List<ItemDomain> findTop5ByStatusOrderByTotalOrderedDesc(Status status) {
        return jpaItemRepository.findTop5ByStatusOrderByTotalOrderedDesc(status)
                .stream()
                .map(itemMapper::ToDomain)
                .toList();
    }

    @Override
    public void incrementTotalOrdered(Long itemId, int quantity) {
        jpaItemRepository.incrementTotalOrdered(itemId, quantity);
    }

}
