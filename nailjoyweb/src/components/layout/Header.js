import { Button, Container, Form, Nav, Navbar, NavDropdown } from "react-bootstrap";
import { Link, useNavigate } from "react-router-dom";
import Apis, { endpoints } from "../../configs/Apis";
import { MyCartContext, MyDispatchContext, MyUserContext } from "../../configs/MyContexts";
import { useContext, useEffect, useState } from "react";

const Header = () => {
  const [categories, setCategories] = useState([]);
  const [kw, setKw] = useState("");
  const nav = useNavigate();
  const user = useContext(MyUserContext);
  const dispatch = useContext(MyDispatchContext);
  const totalQuantity = useContext(MyCartContext);

  useEffect(() => {
    const loadCates = async () => {
      const res = await Apis.get(endpoints["categories"]);
      setCategories(res.data);
    };
    loadCates();
  }, []);

  const search = (e) => {
    e.preventDefault();
    nav(`/?kw=${kw}`);
  };

  return (
    <>
      {/* Navbar chính */}
      <Navbar expand="lg" className="custom-navbar">
        <Container fluid>
          <Navbar.Brand href="#">NAILJOY</Navbar.Brand>
          <Navbar.Toggle aria-controls="navbarScroll" />
          <Navbar.Collapse id="navbarScroll">
            {/* Menu bên trái */}
            <Nav className="me-auto my-2 my-lg-0" navbarScroll>
              <Link to="/" className="nav-link">Trang chủ</Link>

              <NavDropdown title="Danh mục" id="navbarScrollingDropdown">
                {categories.map((c) => (
                  <Link className="dropdown-item" key={c.id} to={`/?categoryId=${c.id}`}>{c.name}</Link>
                ))}
              </NavDropdown>
              <Link to="/cart" className="nav-link text-success">
                Giỏ hàng <span className="badge bg-danger">{totalQuantity}</span>
              </Link>
              <Link to="/profile" className="nav-link text-danger">Thông tin</Link>
              <Link to="/skin" className="btn btn-outline-light me-3 ">Phân tích da 💅</Link>

              {user === null ? (
                <>
                  <Link to="/register" className="nav-link text-success">Đăng ký</Link>
                  <Link to="/login" className="nav-link text-danger">Đăng nhập</Link>
                </>
              ) : (
                <Button
                  className="btn btn-danger"
                  onClick={() => {
                    dispatch({ type: "logout" });
                    alert("Đăng xuất thành công!");
                    nav("/");
                  }}
                >
                  Đăng xuất
                </Button>
              )}
            </Nav>

            {/* Xin chào và avatar sát phải */}
            {user && (
              <div className="d-flex align-items-center ms-auto">
                <span className="me-2 text-white">Xin chào <strong>{user.username}</strong></span>
                <img
                  src={user.avatar}
                  alt={user.username}
                  className="rounded-circle"
                  style={{
                    width: "40px",
                    height: "40px",
                    objectFit: "cover",
                    border: "2px solid white"
                  }}
                />
              </div>
            )}
          </Navbar.Collapse>
        </Container>
      </Navbar>

      {/* Thanh tìm kiếm */}
      <Container className="mt-3 mb-4">
        <div className="row align-items-center">
          <div className="col-md-8">
            <Form onSubmit={search} className="d-flex">
              <Form.Control
                value={kw}
                onChange={(e) => setKw(e.target.value)}
                type="search"
                placeholder="Tìm kiếm sản phẩm..."
                className="me-2"
              />
              <Button type="submit" variant="outline-success">Tìm</Button>
            </Form>
          </div>
        </div>
      </Container>
    </>
  );
};

export default Header;
