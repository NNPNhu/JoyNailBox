// import { useContext, useEffect, useState } from "react";
// import { Alert, Button, Card, Col, Row, Spinner } from "react-bootstrap";
// import Apis, { endpoints } from "../configs/Apis";
// import { useSearchParams } from "react-router-dom";
// import MySpinner from "./layout/MySpinner";
// import cookie from 'react-cookies'
// import { MyCartDispatchContext } from "../configs/MyContexts";

// const Home = () => {
//     const [products, setProducts] = useState([]);
//     const [page, setPage] = useState(1);
//     const [loading, setLoading] = useState(false);
//     const [q] = useSearchParams();
//     const dispatch = useContext(MyCartDispatchContext);


//     const loadProducts = async () => {
//        if (page > 0) {
//             try {
//                 setLoading(true);

//                 let url = `${endpoints['products']}?page=${page}`;

//                 let cateId = q.get("categoryId");

//                 if (cateId) {
//                     url = `${url}&categoryId=${cateId}`
//                 }

//                 let kw = q.get('kw')
//                 if (kw) {
//                     url = `${url}&kw=${kw}`
//                 }

//                 console.info(url)

//                 let res = await Apis.get(url);
//                 if (res.data.length === 0)
//                     setPage(0);
//                 else
//                     setProducts([...products, ...res.data]);
//             } catch {

//             } finally {
//                 setLoading(false)
//             }
//        }
//     }

//     useEffect(() => {
//         loadProducts();
//     }, [page, q]);

//     useEffect(() => {
//         setPage(1);
//         setProducts([]);
//     }, [q]);

//     const loadMore = () => {
//         if (!loading && page > 0)
//             setPage(page + 1);
//     }

//     const addToCart = (product) => {
//         let cart = cookie.load('cart') || {};
//         if (product.id in cart) {
//             cart[product.id]['quantity']++;
//         } else {
//             cart[product.id] = {
//                 "id": product.id,
//                 "name": product.name,
//                 "price": product.price,
//                 "quantity": 1
//             }
//         }

//         dispatch({
//             "type": "update"
//         })

//         cookie.save('cart', cart);
//         console.info(cart);
//     }

//     return (
//         <>
//             {products.length === 0 && <Alert variant="info" className="mt-1">Không có sản phẩm nào!</Alert>}
//             <Row>
//                 {products.map(p => <Col className="p-1" key={p.id} md={3} xs={6}>
//                     <Card style={{ width: '18rem' }}>
//                         <Card.Img variant="top" src={p.image} />
//                         <Card.Body>
//                             <Card.Title>{p.name}</Card.Title>
//                             <Card.Text>
//                             {p.price.toLocaleString()} VNĐ
//                             </Card.Text>
//                             <Button className="m-1" variant="primary">Xem chi tiết</Button>
//                             <Button className="m-1" variant="danger" onClick={() => addToCart(p)}>Đặt hàng</Button>
//                         </Card.Body>
//                     </Card>
//                 </Col>)}

//             </Row>
//             {loading && <MySpinner />}

//             {page > 0 && <div className="text-center m-1">
//                 <Button variant="success" onClick={loadMore}>Xem thêm...</Button>
//             </div>}

//         </>
//     );
// }

// // export default Home;
// import { useContext, useEffect, useState } from "react";
// import { Alert, Button, Card, Col, Row } from "react-bootstrap";
// import Apis, { endpoints } from "../configs/Apis";
// import { useSearchParams } from "react-router-dom";
// import MySpinner from "./layout/MySpinner";
// import cookie from "react-cookies";
// import { MyCartDispatchContext } from "../configs/MyContexts";

// const Home = () => {
//   const [products, setProducts] = useState([]);
//   const [page, setPage] = useState(1);
//   const [loading, setLoading] = useState(false);
//   const [q] = useSearchParams();
//   const dispatch = useContext(MyCartDispatchContext);

//   // Reset sản phẩm khi thay đổi từ khóa hoặc danh mục
//   useEffect(() => {
//     setProducts([]);
//     setPage(1);
//   }, [q]);

//   // Tải sản phẩm theo trang và bộ lọc
//   useEffect(() => {
//     const loadProducts = async () => {
//       if (page <= 0) return;

//       try {
//         setLoading(true);
//         let url = `${endpoints["products"]}?page=${page}`;

//         const cateId = q.get("categoryId");
//         if (cateId) url += `&categoryId=${cateId}`;

//         const kw = q.get("kw");
//         if (kw) url += `&kw=${kw}`;

//         console.info("[DEBUG] Fetching:", url);

//         const res = await Apis.get(url);

//         if (res.data.length === 0) {
//           setPage(0); // Không còn sản phẩm
//         } else {
//           setProducts((prev) => (page === 1 ? res.data : [...prev, ...res.data]));
//         }
//       } catch (err) {
//         console.error("[ERROR] Load products failed:", err);
//       } finally {
//         setLoading(false);
//       }
//     };

//     loadProducts();
//   }, [page, q]);

//   const loadMore = () => {
//     if (!loading && page > 0) setPage((prev) => prev + 1);
//   };

//   const addToCart = (product) => {
//     let cart = cookie.load("cart") || {};
//     if (product.id in cart) {
//       cart[product.id]["quantity"]++;
//     } else {
//       cart[product.id] = {
//         id: product.id,
//         name: product.name,
//         price: product.price,
//         quantity: 1,
//       };
//     }

//     dispatch({ type: "update" });
//     cookie.save("cart", cart);
//     console.info("[DEBUG] Cart updated:", cart);
//   };

//   return (
//     <>
//       {products.length === 0 && !loading && (
//         <Alert variant="info" className="mt-1">
//           Không có sản phẩm nào!
//         </Alert>
//       )}

//       <Row>
//         {products.map((p) => (
//           <Col className="p-1" key={p.id} md={3} xs={6}>
//             <Card style={{ width: "18rem" }}>
//               <Card.Img variant="top" src={p.image} />
//               <Card.Body>
//                 <Card.Title>{p.name}</Card.Title>
//                 <Card.Text>{p.price.toLocaleString()} VNĐ</Card.Text>
//                 <Button className="m-1" variant="primary">
//                   Xem chi tiết
//                 </Button>
//                 <Button className="m-1" variant="danger" onClick={() => addToCart(p)}>
//                   Đặt hàng
//                 </Button>
//               </Card.Body>
//             </Card>
//           </Col>
//         ))}
//       </Row>

//       {loading && <MySpinner />}

//       {page > 0 && !loading && (
//         <div className="text-center m-1">
//           <Button variant="success" onClick={loadMore}>
//             Xem thêm...
//           </Button>
//         </div>
//       )}
//     </>
//   );
// };

// export default Home;
// Home.js
import { useContext, useEffect, useState } from "react";
import { Alert, Button, Card, Col, Row } from "react-bootstrap";
import { useSearchParams } from "react-router-dom";
import Apis, { endpoints } from "../configs/Apis";
import MySpinner from "./layout/MySpinner";
import cookie from "react-cookies";
import { MyCartDispatchContext } from "../configs/MyContexts";
import { useNavigate } from "react-router-dom";
const Home = () => {
  const [products, setProducts] = useState([]);
  const [page, setPage] = useState(1);
  const [loading, setLoading] = useState(false);
  const [q] = useSearchParams();
  const dispatch = useContext(MyCartDispatchContext);
  const navigate = useNavigate();

  useEffect(() => {
    setProducts([]);
    setPage(1);
  }, [q]);

  useEffect(() => {
    const loadProducts = async () => {
      if (page <= 0) return;
      try {
        setLoading(true);
        let url = `${endpoints["products"]}?page=${page}`;
        const cateId = q.get("categoryId");
        if (cateId) url += `&categoryId=${cateId}`;
        const kw = q.get("kw");
        if (kw) url += `&kw=${kw}`;
        const res = await Apis.get(url);
        if (res.data.length === 0) setPage(0);
        else setProducts((prev) => (page === 1 ? res.data : [...prev, ...res.data]));
      } catch (err) {
        console.error(err);
      } finally {
        setLoading(false);
      }
    };
    loadProducts();
  }, [page, q]);

  const loadMore = () => {
    if (!loading && page > 0) setPage((prev) => prev + 1);
  };

  const addToCart = (product) => {
    let cart = cookie.load("cart") || {};
    if (product.id in cart) cart[product.id].quantity++;
    else cart[product.id] = { ...product, quantity: 1 };
    cookie.save("cart", cart);
    dispatch({ type: "update" }); // ✅ cập nhật số lượng
  };

  return (
    <>
      {products.length === 0 && !loading && (
        <Alert variant="info" className="mt-1">Không có sản phẩm nào!</Alert>
      )}
      {/* // <Row>
        //   {products.map((p) => (
        //     <Col key={p.id} md={3} xs={6} className="p-1">
        //       <Card style={{ width: "18rem" }}>
        //         <Card.Img variant="top" src={p.image} />
        //         <Card.Body>
        //           <Card.Title>{p.name}</Card.Title>
        //           <Card.Text>{p.price.toLocaleString()} VNĐ</Card.Text>
        //           <Button variant="primary" className="m-1">Xem chi tiết</Button>
        //           <Button variant="danger" className="m-1" onClick={() => addToCart(p)}>Đặt hàng</Button>
        //         </Card.Body>
        //       </Card>
        //     </Col>
        //   ))}
        // </Row> */}
      <Row>
        {products.map((p) => (
          <Col key={p.id} md={3} xs={6} className="p-1">
            <Card style={{ width: "18rem", position: "relative" }}>
              {/* Hình ảnh có lớp phủ nếu sản phẩm không active */}
              <div style={{ position: "relative" }}>
                <Card.Img variant="top" src={p.image}
                  style={{
                    opacity: p.active ? 1 : 0.4,
                    height: "250px", // hoặc chiều cao bạn mong muốn
                    objectFit: "cover", // cắt ảnh vừa khung
                    width: "100%" // đảm bảo full chiều ngang
                  }} />
                {!p.active && (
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
                      color: "red",

                    }}
                  >
                    HẾT HÀNG
                  </div>
                )}
              </div>

              <Card.Body>
                <Card.Title>{p.name}</Card.Title>
                <Card.Text>{p.price.toLocaleString()} VNĐ</Card.Text>

                <Button variant="primary" className="m-1" onClick={() => navigate(`/products/${p.id}`)}>
                  Xem chi tiết
                </Button>
                {/* Nút đặt hàng chỉ hiển thị nếu sản phẩm active */}
                {p.active && (
                  <Button variant="danger" className="m-1" onClick={() => addToCart(p)}>
                    Đặt hàng
                  </Button>
                )}


              </Card.Body>
            </Card>
          </Col>
        ))}
      </Row>

      {loading && <MySpinner />}
      {page > 0 && !loading && (
        <div className="text-center m-1">
          <Button variant="success" onClick={loadMore}>Xem thêm...</Button>
        </div>
      )}
    </>
  );
};

export default Home;
