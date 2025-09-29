// import React, { useEffect, useState } from "react";
// import { useParams } from "react-router-dom";
// import { Tabs, Tab, Form, Button } from "react-bootstrap";
// import { authApis, endpoints } from "../configs/Apis";
// import cookie from "react-cookies";

// const ProductDetails = () => {
//   const { id } = useParams();
//   const [product, setProduct] = useState(null);
//   const [comments, setComments] = useState([]);
//   const [content, setContent] = useState("");
//   const [activeTab, setActiveTab] = useState("desc");

//   useEffect(() => {
//     const loadProduct = async () => {
//       try {
//         const res = await authApis().get(endpoints.productDetails(id));
//         setProduct(res.data);
//       } catch (err) {
//         console.error("Lỗi lấy sản phẩm:", err);
//       }
//     };

//     const loadComments = async () => {
//       try {
//         const res = await authApis().get(endpoints.productComments(id));
//         setComments(res.data);
//       } catch (err) {
//         console.error("Lỗi lấy bình luận:", err);
//       }
//     };

//     loadProduct();
//     loadComments();
//   }, [id]);

//   const sendComment = async () => {
//     if (!content.trim()) {
//       alert("Vui lòng nhập nội dung bình luận.");
//       return;
//     }

//     try {
//       const res = await Apis().post(endpoints.addComment(id), { content });
//       alert(res.data);
//       setContent("");
//       const reload = await Apis().get(endpoints.addComment(id));
//       setComments(reload.data);
//       setActiveTab("comments");
//     } catch (err) {
//       console.error("Lỗi gửi bình luận:", err);
//     }
//   };

//   if (!product) return <p>Đang tải sản phẩm...</p>;

//   return (
//     <div className="container mt-4">
//       <h2 className="text-center text-primary">{product.name}</h2>
//       <img src={product.image} alt={product.name} className="img-fluid mb-3" />

//       <Tabs activeKey={activeTab} onSelect={(k) => setActiveTab(k)} className="mb-3">
//         <Tab eventKey="desc" title="📝 Mô tả">
//           <p>{product.description}</p>
//         </Tab>

//         <Tab eventKey="comments" title={`💬 Bình luận (${comments.length})`}>
//           {comments.length > 0 ? (
//             <ul className="list-group mb-3">
//               {comments.map((c, idx) => (
//                 <li key={idx} className="list-group-item">
//                   <div><strong>{c.userId?.username}</strong> <small className="text-muted">({new Date(c.createdDate).toLocaleString()})</small></div>
//                   <div>{c.content}</div>
//                 </li>
//               ))}
//             </ul>
//           ) : (
//             <p className="text-muted">Chưa có bình luận nào.</p>
//           )}

//           {cookie.load("token") ? (
//             <Form>
//               <Form.Group className="mb-2">
//                 <Form.Control
//                   as="textarea"
//                   rows={3}
//                   placeholder="Nhập bình luận..."
//                   value={content}
//                   onChange={(e) => setContent(e.target.value)}
//                 />
//               </Form.Group>
//               <Button variant="success" onClick={sendComment}>Gửi bình luận</Button>
//             </Form>
//           ) : (
//             <p className="text-danger">Bạn cần đăng nhập để bình luận.</p>
//           )}
//         </Tab>
//       </Tabs>
//     </div>
//   );
// };

// export default ProductDetails;
import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { Tabs, Tab, Form, Button } from "react-bootstrap";
import Apis, { authApis, endpoints } from "../configs/Apis";
import cookie from "react-cookies";

const ProductDetails = () => {
  const { id } = useParams();
  const [product, setProduct] = useState(null);
  const [comments, setComments] = useState([]);
  const [content, setContent] = useState("");
  const [activeTab, setActiveTab] = useState("desc");

  useEffect(() => {
    const loadProduct = async () => {
      try {
        const res = await authApis().get(endpoints.productDetails(id));
        setProduct(res.data);
      } catch (err) {
        console.error("Lỗi lấy sản phẩm:", err);
      }
    };


    const loadComments = async () => {
      try {
        const res = await authApis().get(endpoints.productComments(id));
        setComments(res.data);
      } catch (err) {
        console.error("Lỗi lấy bình luận:", err);
      }
    };

    loadProduct();
    loadComments();
  }, [id]);

  // const sendComment = async () => {
  //   if (!content.trim()) {
  //     alert("Vui lòng nhập nội dung bình luận.");
  //     return;
  //   }

  //   try {
  //     const res = await Apis.post(
  //       endpoints.addComment(id),
  //       { content },
  //       {
  //         headers: {
  //          // Authorization: `Bearer ${cookie.load("token")}`,
  //           "Content-Type": "application/json"
  //         },
  //         withCredentials: true
  //       }
  //     );

  //     alert(res.data);
  //     setContent("");

  //     const reload = await Apis.get(endpoints.productComments(id));
  //     setComments(reload.data);
  //     setActiveTab("comments");
  //   } catch (err) {
  //     console.error("Lỗi gửi bình luận:", err);
  //   }
  // };
  const sendComment = async () => {
    if (!content.trim()) {
      alert("Vui lòng nhập nội dung bình luận.");
      return;
    }

    try {
      const res = await Apis.post(
        endpoints.addComment(id),
        { content },
        {
          headers: {
            "Content-Type": "application/json"
          },
          withCredentials: true // vẫn giữ nếu backend cần cookie
        }
      );

      alert(res.data.message);
      setContent("");

      const reload = await Apis.get(endpoints.productComments(id));
      setComments(reload.data);
      setActiveTab("comments");
    } catch (err) {
      console.error("Lỗi gửi bình luận:", err);
    }
  };

  if (!product) return <p>Đang tải sản phẩm...</p>;

  return (
    <div className="container mt-4">
      {/* <h2 className="text-center text-primary">{product.name}</h2>
      <img src={product.image} alt={product.name} className="img-fluid mb-3" />

      <Tabs activeKey={activeTab} onSelect={(k) => setActiveTab(k)} className="mb-3">
        <Tab eventKey="desc" title="📝 Mô tả">
          <p>{product.description}</p>
        </Tab>

        <Tab eventKey="comments" title={`💬 Bình luận (${comments.length})`}>
          {comments.length > 0 ? (
            <ul className="list-group mb-3">
              {comments.map((c, idx) => (
                <li key={idx} className="list-group-item">
                  <div>
                    <strong>{c.userId?.username}</strong>{" "}
                    <small className="text-muted">
                      ({new Date(c.createdDate).toLocaleString()})
                    </small>
                  </div>
                  <div>{c.content}</div>
                </li>
              ))}
            </ul>
          ) : (
            <p className="text-muted">Chưa có bình luận nào.</p>
          )}

          {cookie.load("token") ? (
            <Form>
              <Form.Group className="mb-2">
                <Form.Control
                  as="textarea"
                  rows={3}
                  placeholder="Nhập bình luận..."
                  value={content}
                  onChange={(e) => setContent(e.target.value)}
                />
              </Form.Group>
              <Button variant="success" onClick={sendComment}>
                Gửi bình luận
              </Button>
            </Form>
          ) : (
            <p className="text-danger">Bạn cần đăng nhập để bình luận.</p>
          )}
        </Tab>
      </Tabs> */}
      <h2 className="text-center text-primary mb-4">{product.name}</h2>

      <div className="row profile-wrapper">
        <div className="col-md-5 text-center">
          <img
            src={product.image}
            alt={product.name}
            className="img-fluid rounded"
            style={{ maxHeight: "400px", objectFit: "cover" }}
          />
        </div>

        <div className="col-md-7">
          <Tabs activeKey={activeTab} onSelect={(k) => setActiveTab(k)} className="mb-3">
            <Tab eventKey="desc" title="📝 Mô tả">
              <p>{product.description}</p>
            </Tab>

            <Tab eventKey="comments" title={`💬 Bình luận (${comments.length})`}>
              {comments.length > 0 ? (
                <ul className="list-group mb-3">
                  {comments.map((c, idx) => (
                    <li key={idx} className="list-group-item">
                      <div>
                        <strong>{c.userId?.username}</strong>{" "}
                        <small className="text-muted">
                          ({new Date(c.createdDate).toLocaleString()})
                        </small>
                      </div>
                      <div>{c.content}</div>
                    </li>
                  ))}
                </ul>
              ) : (
                <p className="text-muted">Chưa có bình luận nào.</p>
              )}

              {cookie.load("token") ? (
                <Form>
                  <Form.Group className="mb-2">
                    <Form.Control
                      as="textarea"
                      rows={3}
                      placeholder="Nhập bình luận..."
                      value={content}
                      onChange={(e) => setContent(e.target.value)}
                    />
                  </Form.Group>
                  <Button variant="success" onClick={sendComment}>
                    Gửi bình luận
                  </Button>
                </Form>
              ) : (
                <p className="text-danger">Bạn cần đăng nhập để bình luận.</p>
              )}
            </Tab>
          </Tabs>
        </div>
      </div>

    </div>
  );
};

export default ProductDetails;
