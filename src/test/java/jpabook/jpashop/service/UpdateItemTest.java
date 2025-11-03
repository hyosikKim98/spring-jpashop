package jpabook.jpashop.service;

import jakarta.persistence.EntityManager;
import jpabook.jpashop.domain.item.Item;
import org.springframework.transaction.annotation.Transactional;

public class UpdateItemTest {

    private EntityManager em;

    @Transactional
    void update(Item itemParam){
        Item findItem = em.find(Item.class, itemParam.getId());
        findItem.setPrice(itemParam.getPrice());
    }
}
