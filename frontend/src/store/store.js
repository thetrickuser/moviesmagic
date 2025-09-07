import { configureStore } from '@reduxjs/toolkit';
import {movieApi} from '../api/movieApi';
import bookingSlice from './bookingSlice';
import userDetailsSlice from './userDetailsSlice';

const store = configureStore({
  reducer: {
    [movieApi.reducerPath]: movieApi.reducer,
    [bookingSlice.name]: bookingSlice.reducer,
    [userDetailsSlice.name]: userDetailsSlice.reducer
  },
  middleware: (mid) =>
    mid().concat(movieApi.middleware),
});

export default store;
