/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.repositories.impl;

import com.nnpn.pojo.OrderDetail;
import com.nnpn.pojo.Product;
import com.nnpn.pojo.SaleOrder;
import com.nnpn.repositories.StatsRepository;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author admin
 */
@Repository
@Transactional
public class StatsRepositoryImpl implements StatsRepository {

    @Autowired
    private LocalSessionFactoryBean factory;

    @Override
    public List<Object[]> statsRevenueByProduct() {
        Session s = this.factory.getObject().getCurrentSession();
        CriteriaBuilder b = s.getCriteriaBuilder();
        CriteriaQuery<Object[]> q = b.createQuery(Object[].class);

        Root<OrderDetail> root = q.from(OrderDetail.class);
        Join<OrderDetail, Product> productJoin = root.join("productId", JoinType.INNER);
        Join<OrderDetail, SaleOrder> orderJoin = root.join("orderId", JoinType.INNER);

        // Chỉ thống kê đơn hàng không bị từ chối
        Predicate notRejected = b.notEqual(orderJoin.get("status"), "REJECTED");
        q.where(notRejected);

        q.multiselect(
                productJoin.get("id"),
                productJoin.get("name"),
                b.sum(b.prod(root.get("unitPrice"), root.get("quantity")))
        );
        q.groupBy(productJoin.get("id"), productJoin.get("name"));

        Query query = s.createQuery(q);
        return query.getResultList();
    }

    @Override
    public List<Object[]> statsRevenueByTime(String time, int year) {
        Session s = this.factory.getObject().getCurrentSession();
        CriteriaBuilder b = s.getCriteriaBuilder();
        CriteriaQuery<Object[]> q = b.createQuery(Object[].class);

        Root<OrderDetail> root = q.from(OrderDetail.class);
        Join<OrderDetail, SaleOrder> orderJoin = root.join("orderId", JoinType.INNER);

        // Hàm thời gian (MONTH, WEEK, DAY, ...)
        Expression<Integer> timeExpression = b.function(time, Integer.class, orderJoin.get("createdDate"));

        // Chỉ thống kê đơn hàng không bị từ chối và đúng năm
        Predicate byYear = b.equal(b.function("YEAR", Integer.class, orderJoin.get("createdDate")), year);
        Predicate notRejected = b.notEqual(orderJoin.get("status"), "REJECTED");
        q.where(b.and(byYear, notRejected));

        q.multiselect(
                timeExpression,
                b.sum(b.prod(root.get("unitPrice"), root.get("quantity")))
        );
        q.groupBy(timeExpression);

        Query query = s.createQuery(q);
        return query.getResultList();
    }

}
