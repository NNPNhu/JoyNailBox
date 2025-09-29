// import React, { useEffect, useState } from "react";
// import Apis, { authApis, endpoints } from "../configs/Apis";

// const ProfilePage = () => {
//   const [user, setUser] = useState(null);
//   const [orders, setOrders] = useState([]);
//   const [activeTab, setActiveTab] = useState("PENDING");
//   const [loading, setLoading] = useState(false);

//   useEffect(() => {
//     const loadProfile = async () => {
//       try {
//         const res = await authApis().get(endpoints.profile);
//         setUser(res.data);
//       } catch (err) {
//         console.error("Lỗi lấy thông tin người dùng:", err);
//       }
//     };
//     loadProfile();
//   }, []);

//   useEffect(() => {
//     const loadOrders = async () => {
//       setLoading(true);
//       try {
//         let url = endpoints.ordersPending;
//         if (activeTab === "COMPLETED") url = endpoints.ordersCompleted;
//         else if (activeTab === "REJECTED") url = endpoints.ordersRejected;

//         const res = await authApis().get(url);
//         setOrders(res.data);
//       } catch (err) {
//         console.error("Lỗi lấy đơn hàng:", err);
//       } finally {
//         setLoading(false);
//       }
//     };
//     loadOrders();
//   }, [activeTab]);

//   return (
//     <div className="container mt-4">
//       <h2 className="text-center text-primary">👤 Thông tin người dùng</h2>
//       {user ? (
//         <div className="mb-4">
//           <p><strong>Họ tên:</strong> {user.firstName} {user.lastName}</p>
//           <p><strong>Email:</strong> {user.email}</p>
//           <p><strong>Vai trò:</strong> {user.role}</p>
//         </div>
//       ) : (
//         <p>Đang tải thông tin người dùng...</p>
//       )}

//       <h3 className="text-center text-success">📦 Đơn hàng của bạn</h3>

//       <ul className="nav nav-tabs mb-3">
//         <li className="nav-item">
//           <button className={`nav-link ${activeTab === "PENDING" ? "active" : ""}`} onClick={() => setActiveTab("PENDING")}>
//             Đơn đang xử lý
//           </button>
//         </li>
//         <li className="nav-item">
//           <button className={`nav-link ${activeTab === "COMPLETED" ? "active" : ""}`} onClick={() => setActiveTab("COMPLETED")}>
//             Đơn đã hoàn tất
//           </button>
//         </li>
//         <li className="nav-item">
//           <button className={`nav-link ${activeTab === "REJECTED" ? "active" : ""}`} onClick={() => setActiveTab("REJECTED")}>
//             Đơn đã hủy
//           </button>
//         </li>
//       </ul>

//       {loading ? (
//         <p>Đang tải đơn hàng...</p>
//       ) : orders.length > 0 ? (
//         <table className="table table-bordered">
//           <thead>
//             <tr>
//               <th>Mã đơn</th>
//               <th>Ngày tạo</th>
//               <th>Trạng thái</th>
//               <th>Tổng tiền</th>
//               <th>Chi tiết</th>
//             </tr>
//           </thead>
//           <tbody>
//             {orders.map(order => (
//               <tr key={order.id}>
//                 <td>{order.id}</td>
//                 <td>{new Date(order.createdDate).toLocaleString()}</td>
//                 <td>
//                   {order.status === "PENDING" && "Đang xử lý"}
//                   {order.status === "COMPLETED" && "Hoàn tất"}
//                   {order.status === "REJECTED" && "Đã hủy"}
//                 </td>
//                 <td>{order.totalAmount.toLocaleString()} VNĐ</td>
//                 <td>
//                   <a href={`/orders/${order.id}`} className="btn btn-sm btn-info">Xem</a>
//                 </td>
//               </tr>
//             ))}
//           </tbody>
//         </table>
//       ) : (
//         <p className="text-muted">Không có đơn hàng nào ở trạng thái này.</p>
//       )}
//     </div>
//   );
// };

// export default ProfilePage;
import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import Apis, { authApis, endpoints } from "../configs/Apis";

const ProfilePage = () => {
  const [user, setUser] = useState(null);
  const [orders, setOrders] = useState([]);
  const [activeTab, setActiveTab] = useState("PENDING");
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  useEffect(() => {
    const loadProfile = async () => {
      try {
        const res = await authApis().get(endpoints.profile);
        setUser(res.data);
      } catch (err) {
        console.error("Lỗi lấy thông tin người dùng:", err);
      }
    };
    loadProfile();
  }, []);

  useEffect(() => {
    const loadOrders = async () => {
      setLoading(true);
      try {
        let url = endpoints.ordersPending;
        if (activeTab === "COMPLETED") url = endpoints.ordersCompleted;
        else if (activeTab === "REJECTED") url = endpoints.ordersRejected;

        const res = await authApis().get(url);
        setOrders(Array.isArray(res.data) ? res.data : []);
      } catch (err) {
        console.error("Lỗi lấy đơn hàng:", err);
        setOrders([]);
      } finally {
        setLoading(false);
      }
    };
    loadOrders();
  }, [activeTab]);

  return (
    <div className="container mt-4 profile-wrapper">
      <h2 className="text-center mb-4">Thông tin người dùng</h2>

      {user ? (
        <div className="row align-items-center mb-4">
          {/* Ảnh đại diện hình tròn bên trái */}
          <div className="col-md-4 text-center">
            <img
              src={user.avatar}
              alt={user.name}
              className="img-fluid rounded-circle border"
              style={{ width: "200px", height: "200px", objectFit: "cover" }}
            />
          </div>

          {/* Thông tin bên phải */}
          <div className="col-md-8">
            <p><strong>Họ tên:</strong> {user.firstName} {user.lastName}</p>
            <p><strong>Email:</strong> {user.email}</p>
            <p><strong>Số điện thoại:</strong> {user.phone}</p>
          </div>
        </div>
      ) : (
        <p>Đang tải thông tin người dùng...</p>
      )}

      <h3 className="text-center ">Đơn hàng của bạn</h3>

      <ul className="nav nav-tabs mb-3">
        <li className="nav-item">
          <button className={`nav-link ${activeTab === "PENDING" ? "active" : ""}`} onClick={() => setActiveTab("PENDING")}>
            Đơn đang xử lý
          </button>
        </li>
        <li className="nav-item">
          <button className={`nav-link ${activeTab === "COMPLETED" ? "active" : ""}`} onClick={() => setActiveTab("COMPLETED")}>
            Đơn đã hoàn tất
          </button>
        </li>
        <li className="nav-item">
          <button className={`nav-link ${activeTab === "REJECTED" ? "active" : ""}`} onClick={() => setActiveTab("REJECTED")}>
            Đơn đã hủy
          </button>
        </li>
      </ul>

      {loading ? (
        <p>Đang tải đơn hàng...</p>
      ) : orders.length > 0 ? (
        <table className="table table-bordered">
          <thead>
            <tr>
              <th>Mã đơn</th>
              <th>Ngày tạo</th>
              <th>Trạng thái</th>
              <th>Tổng tiền</th>
              <th>Chi tiết</th>
            </tr>
          </thead>
          <tbody>
            {orders.map(order => (
              <tr key={order.id}>
                <td>{order.id}</td>
                <td>{new Date(order.createdDate).toLocaleString()}</td>
                <td>
                  {order.status === "PENDING" && "Đang xử lý"}
                  {order.status === "COMPLETED" && "Hoàn tất"}
                  {order.status === "REJECTED" && "Đã hủy"}
                </td>
                <td>{order.totalAmount.toLocaleString()} VNĐ</td>
                <td>
                  <button
                    className="btn btn-sm btn-info"
                    onClick={() => navigate(endpoints.orderDetails(order.id))}
                  >
                    Xem
                  </button>

                </td>
              </tr>
            ))}
          </tbody>
        </table>
      ) : (
        <p className="text-muted">Không có đơn hàng nào ở trạng thái này.</p>
      )}
    </div>
  );
};

export default ProfilePage;
