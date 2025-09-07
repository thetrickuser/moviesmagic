import { createSlice } from "@reduxjs/toolkit"

const initialState = {
    name: '',
    email: '',
    phoneNumber: '',
}

const userDetailsSlice = createSlice({
    name: 'userDetails',
    initialState,
    reducers: {
    }
})
export default userDetailsSlice