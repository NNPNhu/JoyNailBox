import { Container } from "react-bootstrap";

const Footer = () => {
  return (
    <div style={{
      background: "linear-gradient(90deg, #ff69b4, #ff85c1, #ffaad5)",
      color: "white",
      padding: "20px 0",
      marginTop: "40px"
    }}>
      <Container className="text-center">
        <p style={{ margin: 0 }}>© 2025 NAILJOY — Tỏa sáng từng ngón tay 💅</p>
      </Container>
    </div>
  );
};

export default Footer;
