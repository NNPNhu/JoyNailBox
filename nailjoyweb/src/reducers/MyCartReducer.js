// import cookie from 'react-cookies'

// const MyCartReducer = (current, action) => {
//     if (action.type === 'update') {
//         let cart = cookie.load('cart') || null;
//         if (cart !== null) {
//             let totalQuantity = 0;

//             for (let c of Object.values(cart))
//                 totalQuantity += c.quantity;

//             return totalQuantity;
//         }
//     }

//     return current;
// }

   


// export default MyCartReducer;
import cookie from 'react-cookies';

const MyCartReducer = (current, action) => {
  switch (action.type) {
    case 'update': {
      const cart = cookie.load('cart') || {};
      let totalQuantity = 0;

      for (let item of Object.values(cart)) {
        totalQuantity += item.quantity;
      }

      return totalQuantity;
    }

    case 'cart/clear': {
      return 0; // Reset về 0 sau khi thanh toán
    }

    default:
      return current;
  }
};

export default MyCartReducer;
