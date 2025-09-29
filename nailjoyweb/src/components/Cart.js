// import { useContext, useState } from "react";
// import { Alert, Button } from "react-bootstrap";
// import Table from 'react-bootstrap/Table';
// import cookie from 'react-cookies'
// import { MyUserContext } from "../configs/MyContexts";
// import { Link } from "react-router-dom";
// import Apis, { endpoints } from "../configs/Apis";

// const Cart = () => {
//     const [cart, setCart] = useState(cookie.load('cart') || null);
//     const user = useContext(MyUserContext);

//     const pay = async () => {
//         const res = await Apis.post(endpoints['pay'], Object.values(cart));
//         if (res.status === 200) {
//             setCart([]);
//             cookie.remove('cart');
//         }
//     }

//     return (
//         <>
//             <h1 className="text-center text-info mt-1">Giỏ hàng</h1>

//             {cart === null? <>
//                 <Alert variant="warning">KHÔNG có sản phẩm nào trong giỏ!</Alert>
//             </>:<>
//                 <Table striped bordered hover>
//                     <thead>
//                         <tr>
//                             <th>Id</th>
//                             <th>Tên sản phẩm</th>
//                             <th>Đơn giá</th>
//                             <th></th>
//                         </tr>
//                     </thead>
//                     <tbody>
//                         {Object.values(cart).map(c => <tr key={c.id}>
//                             <td>{c.id}</td>
//                             <td>{c.name}</td>
//                             <td>{c.price}</td>
//                             <td>{c.quantity}</td>
//                         </tr>)}
//                     </tbody>

//                 </Table>
//             </>}

//             <div className="mt-1 mb-1">
//                 {user === null?<>
//                     <p>Vui lòng <Link to="/login?next=/cart">đăng nhập</Link> để thanh toán!</p>
//                 </>:<>
//                     <Button className="btn btn-info" onClick={pay}>Thanh toán</Button>
//                 </>}

//             </div>
//         </>
//     );
// }

// // export default Cart;
// import { useContext, useState } from "react";
// import { Alert, Button } from "react-bootstrap";
// import Table from "react-bootstrap/Table";
// import cookie from "react-cookies";
// import { MyUserContext } from "../configs/MyContexts";
// import { Link } from "react-router-dom";
// import Apis, { endpoints } from "../configs/Apis";

// const Cart = () => {
//   const [cart, setCart] = useState(cookie.load("cart") || null);
//   const [paid, setPaid] = useState(false);
//   const user = useContext(MyUserContext);

//   const pay = async () => {
//     try {
//       const res = await Apis.post(endpoints["pay"], Object.values(cart));
//       if (res.status === 200) {
//         cookie.remove("cart");
//         setCart(null);
//         setPaid(true);
//       }
//     } catch (err) {
//       console.error("[ERROR] Thanh toán thất bại:", err);
//     }
//   };

//   return (
//     <>
//       <h1 className="text-center text-info mt-1">Giỏ hàng</h1>

//       {paid && (
//         <Alert variant="success" className="text-center">
//           ✅ Thanh toán thành công! Cảm ơn bạn đã mua hàng.
//         </Alert>
//       )}

//       {cart === null ? (
//         <Alert variant="warning">KHÔNG có sản phẩm nào trong giỏ!</Alert>
//       ) : (
//         <>
//           <Table striped bordered hover>
//             <thead>
//               <tr>
//                 <th>ID</th>
//                 <th>Tên sản phẩm</th>
//                 <th>Đơn giá</th>
//                 <th>Số lượng</th>
//               </tr>
//             </thead>
//             <tbody>
//               {Object.values(cart).map((c) => (
//                 <tr key={c.id}>
//                   <td>{c.id}</td>
//                   <td>{c.name}</td>
//                   <td>{c.price.toLocaleString()} VNĐ</td>
//                   <td>{c.quantity}</td>
//                 </tr>
//               ))}
//             </tbody>
//           </Table>
//         </>
//       )}

//       <div className="mt-3 mb-2 text-center">
//         {user === null ? (
//           <p>
//             Vui lòng <Link to="/login?next=/cart">đăng nhập</Link> để thanh toán!
//           </p>
//         ) : (
//           cart !== null && (
//             <Button variant="info" onClick={pay}>
//               Thanh toán
//             </Button>
//           )
//         )}
//       </div>
//     </>
//   );
// };

// export default Cart;
// // Cart.js
// import { useContext, useState } from "react";
// import { Alert, Button } from "react-bootstrap";
// import Table from "react-bootstrap/Table";
// import cookie from "react-cookies";
// import { MyUserContext, MyCartDispatchContext } from "../configs/MyContexts";
// import { Link } from "react-router-dom";
// import Apis, { authApis, endpoints } from "../configs/Apis";

// const Cart = () => {
//     const [cart, setCart] = useState(cookie.load("cart") || null);
//     const [paid, setPaid] = useState(false);
//     const user = useContext(MyUserContext);
//     const dispatchCart = useContext(MyCartDispatchContext);

//     //   const pay = async () => {
//     //     try {
//     //       const res = await Apis.post(endpoints["pay"], Object.values(cart));
//     //       if (res.status === 200) {
//     //         cookie.remove("cart");
//     //         setCart(null);
//     //         dispatchCart({ type: "cart/clear" }); // ✅ reset số lượng
//     //         setPaid(true);
//     //       }
//     //     } catch (err) {
//     //       console.error(err);
//     //     }
//     //   };
//     const pay = async () => {
//         try {
//             const res = await authApis().post(endpoints["pay"], Object.values(cart)); // ✅ dùng authApis
//             if (res.status === 200) {
//                 cookie.remove("cart");
//                 setCart(null);
//                 dispatchCart({ type: "cart/clear" });
//                 setPaid(true);
//             }
//         } catch (err) {
//             console.error("[ERROR] Thanh toán thất bại:", err);
//         }
//     };

//     return (
//         <>
//             <h1 className="text-center mt-1">Giỏ hàng</h1>
//             {paid && <Alert variant="success">✅ Đặt hàng thành công!</Alert>}
//             {cart === null ? (
//                 <Alert variant="warning">KHÔNG có sản phẩm nào trong giỏ!</Alert>
//             ) : (
//                 <Table striped bordered hover>
//                     <thead>
//                         <tr>
//                             <th>ID</th>
//                             <th></th>
//                             <th>Tên sản phẩm</th>
//                             <th>Đơn giá</th>
//                             <th>Số lượng</th>
//                         </tr>
//                     </thead>
//                     <tbody>
//                         {Object.values(cart).map((c) => (
//                             <tr key={c.id}>
//                                 <td>{c.id}</td>
//                                 <td>
//                                     <div style={{ position: "relative" }}>
//                                         <img
//                                             src={c.image}
//                                             alt={c.name}
//                                             style={{ width: "100px", opacity: c.active ? 1 : 0.4 }}
//                                         />
//                                         {!c.active && (
//                                             <div
//                                                 style={{
//                                                     position: "absolute",
//                                                     top: "40%",
//                                                     left: "50%",
//                                                     transform: "translate(-50%, -50%)",
//                                                     backgroundColor: "rgba(255,255,255,0.8)",
//                                                     padding: "5px 10px",
//                                                     borderRadius: "5px",
//                                                     fontWeight: "bold",
//                                                     color: "red"
//                                                 }}
//                                             >
//                                                 HẾT HÀNG
//                                             </div>
//                                         )}
//                                     </div>
//                                 </td>
//                                 <td>{c.name}</td>
//                                 <td>{c.price.toLocaleString()} VNĐ</td>
//                                 <td>{c.quantity}</td>
//                             </tr>

//                         ))}
//                     </tbody>
//                 </Table>
//             )}
//             <div className="mt-3 text-center">
//                 {user === null ? (
//                     <p>Vui lòng <Link to="/login?next=/cart">đăng nhập</Link> để thanh toán!</p>
//                 ) : (
//                     cart !== null && <Button variant="info" onClick={pay}>Thanh toán</Button>
//                 )}
//             </div>
//         </>
//     );
// };

// export default Cart;
import { useContext, useState } from "react";
import { Alert, Button } from "react-bootstrap";
import Table from "react-bootstrap/Table";
import cookie from "react-cookies";
import { MyUserContext, MyCartDispatchContext } from "../configs/MyContexts";
import { Link } from "react-router-dom";
import Apis, { authApis, endpoints } from "../configs/Apis";

const Cart = () => {
    const [cart, setCart] = useState(cookie.load("cart") || {});
    const [paid, setPaid] = useState(false);
    const user = useContext(MyUserContext);
    const dispatchCart = useContext(MyCartDispatchContext);

    const removeItem = (id) => {
        const updatedCart = { ...cart };
        delete updatedCart[id];
        setCart(updatedCart);
        cookie.save("cart", updatedCart);
        dispatchCart({ type: "update" });
    };


    // ✅ Thanh toán
    const pay = async () => {
        try {
            const res = await authApis().post(endpoints["pay"], Object.values(cart));
            if (res.status === 200) {
                cookie.remove("cart");
                setCart({});
                dispatchCart({ type: "cart/clear" });
                setPaid(true);
            }
        } catch (err) {
            console.error("[ERROR] Thanh toán thất bại:", err);
        }
    };

    return (
        <>
            <h1 className="text-center mt-1">Giỏ hàng</h1>

            {paid && <Alert variant="success">Đặt hàng thành công!</Alert>}

            {Object.keys(cart).length === 0 ? (
                <Alert variant="warning">KHÔNG có sản phẩm nào trong giỏ!</Alert>
            ) : (
                <Table striped bordered hover>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Ảnh</th>
                            <th>Tên sản phẩm</th>
                            <th>Đơn giá</th>
                            <th>Số lượng</th>
                            <th>Xóa</th>
                        </tr>
                    </thead>
                    <tbody>
                        {Object.values(cart).map((c) => (
                            <tr key={c.id}>
                                <td>{c.id}</td>
                                <td>
                                    <div style={{ position: "relative" }}>
                                        <img
                                            src={c.image}
                                            alt={c.name}
                                            style={{ width: "100px", opacity: c.active ? 1 : 0.4 }}
                                        />
                                        {!c.active && (
                                            <div
                                                style={{
                                                    position: "absolute",
                                                    top: "40%",
                                                    left: "50%",
                                                    transform: "translate(-50%, -50%)",
                                                    backgroundColor: "rgba(255,255,255,0.8)",
                                                    padding: "5px 10px",
                                                    borderRadius: "5px",
                                                    fontWeight: "bold",
                                                    color: "red"
                                                }}
                                            >
                                                HẾT HÀNG
                                            </div>
                                        )}
                                    </div>
                                </td>
                                <td>{c.name}</td>
                                <td>{c.price.toLocaleString()} VNĐ</td>
                                <td>{c.quantity}</td>
                                <td>
                                    <Button variant="danger" size="sm" onClick={() => removeItem(c.id)}>
                                        X
                                    </Button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </Table>
            )}

            <div className="mt-3 text-center">
                {user === null ? (
                    <p>
                        Vui lòng <Link to="/login?next=/cart">đăng nhập</Link> để thanh toán!
                    </p>
                ) : (
                    Object.keys(cart).length > 0 && (
                        <Button variant="info" onClick={pay}>
                            Thanh toán
                        </Button>
                    )
                )}
            </div>
        </>
    );
};

export default Cart;
