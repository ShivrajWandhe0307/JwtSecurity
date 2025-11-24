import { createSlice } from '@reduxjs/toolkit';

const initialState = {
  accessToken: null,
  role: null,
  isAuthenticated: false,
};

const authSlice = createSlice({
  name: 'auth',
  initialState,
  reducers: {
    setAccessToken: (state, action) => {
      const { token } = action.payload;
      const decoded = JSON.parse(atob(token.split('.')[1]));
      state.accessToken = token;
      state.role = decoded.role;
      state.isAuthenticated = true;
    },
    clearAccessToken: (state) => {
      state.accessToken = null;
      state.role = null;
      state.isAuthenticated = false;
    },
  },
});

export const { setAccessToken, clearAccessToken } = authSlice.actions;
export default authSlice.reducer;
