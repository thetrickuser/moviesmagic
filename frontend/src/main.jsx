import { createRoot } from "react-dom/client";
import App from "./App.jsx";
import "bootstrap/dist/css/bootstrap.min.css";
import { createBrowserRouter, RouterProvider } from "react-router-dom";
import MoviePage from "./pages/MoviePage.tsx";
import Home from "./pages/Home.jsx";
import { Provider } from "react-redux";
import store from "./store/store.js";
import VendorHome from "./pages/VendorHome.jsx";
import Booking from "./pages/Booking.jsx";
import OrderSummary from "./pages/OrderSummary.jsx";

const router = createBrowserRouter([
  {
    path: "/",
    element: <App />,
    children: [
      {
        path: "",
        element: <Home />,
      },
      {
        path: "/movie/:id",
        element: <MoviePage />,
      },
    ],
  },
  {
    path: "/vendor-home",
    element: <VendorHome/>
  },
  {
    path: "/booking",
    element: <Booking/>
  },
  {
    path: "/order-summary",
    element: <OrderSummary/>
  }
]);

createRoot(document.getElementById("root")).render(
    <Provider store={store}>
      <RouterProvider router={router} />
    </Provider>
);
