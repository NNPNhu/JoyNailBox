import { useContext, useState } from "react";
import { Button, FloatingLabel, Form, Alert } from "react-bootstrap";
import MySpinner from "./layout/MySpinner";
import Apis, { authApis, endpoints } from "../configs/Apis";
import cookie from 'react-cookies';
import { MyDispatchContext } from "../configs/MyContexts";
import { useNavigate } from "react-router-dom";

const Login = () => {
  const info = [
    { label: "Tên đăng nhập", type: "text", field: "username" },
    { label: "Mật khẩu", type: "password", field: "password" }
  ];

  const dispatch = useContext(MyDispatchContext);
  const nav = useNavigate();

  const [user, setUser] = useState({});
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(""); // ✅ Thêm state lưu lỗi

  const login = async (e) => {
    e.preventDefault();
    setError(""); // Xóa lỗi cũ nếu có

    try {
      setLoading(true);
      let res = await Apis.post(endpoints['login'], { ...user });
      cookie.save('token', res.data.token);

      let u = await authApis().get(endpoints['profile']);
      dispatch({ type: "login", payload: u.data });
      nav("/");
    } catch (err) {
      console.error(err);
      setError("Tên đăng nhập hoặc mật khẩu không đúng. Vui lòng thử lại."); // ✅ Gán lỗi
    } finally {
      setLoading(false);
    }
  };

  const setState = (value, field) => {
    setUser({ ...user, [field]: value });
  };

  return (
    <>
      <h1 className="text-center mt-1">ĐĂNG NHẬP NGƯỜI DÙNG</h1>

      {/* ✅ Hiển thị thông báo lỗi nếu có */}
      {error && <Alert variant="danger" className="text-center">{error}</Alert>}

      <Form onSubmit={login}>
        {info.map(f => (
          <FloatingLabel key={f.field} controlId={`floating-${f.field}`} label={f.label} className="mb-3">
            <Form.Control
              type={f.type}
              placeholder={f.label}
              required
              value={user[f.field] || ""}
              onChange={e => setState(e.target.value, f.field)}
            />
          </FloatingLabel>
        ))}
        {loading ? <MySpinner /> : <Button type="submit" variant="success" className="mt-1 mb-1">Đăng nhập</Button>}
      </Form>
    </>
  );
};

export default Login;
