/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.repositories.impl;

import com.nnpn.pojo.SaleOrder;
import com.nnpn.pojo.User;
import com.nnpn.repositories.OrderRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.hibernate.query.Query;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import static org.springframework.data.jpa.domain.AbstractPersistable_.id;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author User
 */
@Repository
@Transactional
public class OrderRepositoryImpl implements OrderRepository {

    @Autowired
    private LocalSessionFactoryBean factory;

    @Override
    public List<SaleOrder> getOrders() {
        Session s = factory.getObject().getCurrentSession();
        Query<SaleOrder> q = s.createQuery(
                "SELECT DISTINCT o FROM SaleOrder o "
                + "LEFT JOIN FETCH o.userId "
                + "LEFT JOIN FETCH o.orderDetailSet od "
                + "LEFT JOIN FETCH od.productId "
                + "ORDER BY o.id DESC", SaleOrder.class); // ✅ sắp xếp giảm dần theo ID
        return q.getResultList();
    }

    @Override
    public SaleOrder getOrderById(int id) {
        Session s = factory.getObject().getCurrentSession();
        Query<SaleOrder> q = s.createQuery(
                "SELECT o FROM SaleOrder o "
                + "LEFT JOIN FETCH o.userId "
                + "LEFT JOIN FETCH o.orderDetailSet od "
                + "LEFT JOIN FETCH od.productId "
                + "WHERE o.id = :id", SaleOrder.class);
        q.setParameter("id", id);
        return q.getSingleResult();
    }

    @Override
    public SaleOrder addOrUpdateSaleOrder(SaleOrder p) {
        Session s = this.factory.getObject().getCurrentSession();
        if (p.getId() == null) {
            s.persist(p);
        } else {
            s.merge(p);
        }

        return p;

    }

    @Override
    public List<SaleOrder> getOrderByUser(User user) {
        Session s = this.factory.getObject().getCurrentSession();

        CriteriaBuilder b = s.getCriteriaBuilder();
        CriteriaQuery<SaleOrder> q = b.createQuery(SaleOrder.class);
        Root<SaleOrder> root = q.from(SaleOrder.class);
        q.select(root);

        q.where(b.equal(root.get("userId"), user));

        Query query = s.createQuery(q);
        return query.getResultList();
    }

    @Override
    public List<SaleOrder> getOrderByUserAndStatus(User user, String status) {
        Session s = factory.getObject().getCurrentSession();
        CriteriaBuilder b = s.getCriteriaBuilder();
        CriteriaQuery<SaleOrder> q = b.createQuery(SaleOrder.class);
        Root<SaleOrder> root = q.from(SaleOrder.class);
        q.select(root);

        Predicate byUser = b.equal(root.get("userId").get("id"), user.getId());
        Predicate byStatus = b.equal(root.get("status"), status);
        q.where(b.and(byUser, byStatus));

        return s.createQuery(q).getResultList();
    }

}
