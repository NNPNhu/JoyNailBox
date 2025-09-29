import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import Apis, { authApis, endpoints } from "../configs/Apis";
// import "..src/index.css";

const OrderDetails = () => {
  const { id } = useParams();
  const [order, setOrder] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const loadOrder = async () => {
      try {
        const res = await authApis().get(endpoints.orderDetails(id));
        setOrder(res.data);
      } catch (err) {
        console.error("Lỗi khi lấy chi tiết đơn hàng:", err);
      } finally {
        setLoading(false);
      }
    };
    loadOrder();
  }, [id]);

  if (loading) return <p>Đang tải đơn hàng...</p>;
  if (!order) return <p>Không tìm thấy đơn hàng.</p>;

  // return (
  //   <div className="container mt-4">
  //     <h2 className="text-center text-success"> Chi tiết đơn hàng #{order.id}</h2>
  //     <p><strong>Ngày tạo:</strong> {new Date(order.createdDate).toLocaleString()}</p>
  //     <p><strong>Trạng thái:</strong> {order.status}</p>
  //     <p><strong>Địa chỉ giao hàng:</strong> {order.address}</p>
  //     <p><strong>Tổng tiền:</strong> {order.totalAmount.toLocaleString()} VNĐ</p>

  //     {order.orderDetailSet && order.orderDetailSet.length > 0 ? (
  //       <table className="table table-bordered mt-3">
  //         <thead>
  //           <tr>
  //             <th>Sản phẩm</th>
  //             <th>Đơn giá</th>
  //             <th>Số lượng</th>
  //             <th>Thành tiền</th>
  //           </tr>
  //         </thead>
  //         <tbody>
  //           {order.orderDetailSet.map((item, idx) => (
  //             <tr key={idx}>
  //               <td>{item.productId?.name}</td>
  //               <td>{item.unitPrice.toLocaleString()} VNĐ</td>
  //               <td>{item.quantity}</td>
  //               <td>{(item.unitPrice * item.quantity).toLocaleString()} VNĐ</td>
  //             </tr>
  //           ))}
  //         </tbody>
  //       </table>
  //     ) : (
  //       <p className="text-muted">Không có sản phẩm nào trong đơn hàng.</p>
  //     )}
  //   </div>
  // );
  return (
    <div className="container mt-4">
      <div className="order-details-wrapper">
        <h2 className="text-center">Chi tiết đơn hàng #{order.id}</h2>
        <p><strong>Ngày tạo:</strong> {new Date(order.createdDate).toLocaleString()}</p>
        <p><strong>Trạng thái:</strong> {order.status}</p>
        <p><strong>Địa chỉ giao hàng:</strong> {order.address}</p>
        <p><strong>Tổng tiền:</strong> {order.totalAmount.toLocaleString()} VNĐ</p>

        {order.orderDetailSet && order.orderDetailSet.length > 0 ? (
          <table className="table table-bordered mt-3">
            <thead>
              <tr>
                <th>Sản phẩm</th>
                <th>Đơn giá</th>
                <th>Số lượng</th>
                <th>Thành tiền</th>
              </tr>
            </thead>
            <tbody>
              {order.orderDetailSet.map((item, idx) => (
                <tr key={idx}>
                  <td>{item.productId?.name}</td>
                  <td>{item.unitPrice.toLocaleString()} VNĐ</td>
                  <td>{item.quantity}</td>
                  <td>{(item.unitPrice * item.quantity).toLocaleString()} VNĐ</td>
                </tr>
              ))}
            </tbody>
          </table>
        ) : (
          <p className="text-light">Không có sản phẩm nào trong đơn hàng.</p>
        )}
      </div>
    </div>
  );

};

export default OrderDetails;
