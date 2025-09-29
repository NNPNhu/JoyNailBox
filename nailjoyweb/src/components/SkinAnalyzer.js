import React, { useState, useRef, useEffect } from "react";
import getAverageColor from "get-average-color";
import Apis, { endpoints } from "../configs/Apis";

const SkinAnalyzer = () => {
  const [image, setImage] = useState(null);
  const [skinTone, setSkinTone] = useState("");
  const [suggestedProducts, setSuggestedProducts] = useState([]);
  const imgRef = useRef();

  const handleUpload = async (e) => {
    const file = e.target.files[0];
    if (file) {
      const imageUrl = URL.createObjectURL(file);
      setImage(imageUrl);

      const { r, g, b } = await getAverageColor(imageUrl);
      const brightness = (r + g + b) / 3;
      setSkinTone(brightness > 160 ? "sáng" : "ngăm");
    }
  };

  useEffect(() => {
    if (skinTone) {
      const fetchProducts = async () => {
        try {
          const res = await Apis.get(endpoints["products"]);
          const allProducts = res.data;

          const coolTones = ["xanh", "đỏ", "tím", "trắng","bạc","thạch"];
          const warmTones = ["nude", "cam", "vàng", "đồng","đen","đất"];

          const keywords = skinTone === "sáng" ? coolTones : warmTones;

          const filtered = allProducts.filter((p) =>
            keywords.some((k) => p.name.toLowerCase().includes(k))
          );

          setSuggestedProducts(filtered);
        } catch (err) {
          console.error("Lỗi khi lấy sản phẩm:", err);
        }
      };

      fetchProducts();
    }
  }, [skinTone]);

  return (
    <div className="container mt-4">
      <h3 className="text-center">Phân tích da tay</h3>
      <input type="file" accept="image/*" onChange={handleUpload} />

      {image && (
        <div className="mt-3 text-center">
          <img
            src={image}
            alt="Da tay"
            ref={imgRef}
            crossOrigin="anonymous"
            style={{ maxWidth: "300px", borderRadius: "10px" }}
          />

        </div>
      )}

      {skinTone && (
        <div className="mt-4">
          <h5 className="text-center text-success">
            ✋ Da bạn thuộc tông <strong>{skinTone}</strong>
          </h5>
          <p className="text-center">Gợi ý màu sơn hoặc nailbox phù hợp:</p>
          <div className="row">
            {suggestedProducts.length > 0 ? (
              suggestedProducts.map((p) => (
                <div key={p.id} className="col-md-4 mb-3">
                  <div className="card h-100">
                    <img src={p.image} className="card-img-top" alt={p.name} />
                    <div className="card-body">
                      <h5 className="card-title">{p.name}</h5>
                      <p className="card-text">{p.price.toLocaleString()} VNĐ</p>
                    </div>
                  </div>
                </div>
              ))
            ) : (
              <p className="text-muted text-center">Không tìm thấy sản phẩm phù hợp.</p>
            )}
          </div>
        </div>
      )}
    </div>
  );
};

export default SkinAnalyzer;
