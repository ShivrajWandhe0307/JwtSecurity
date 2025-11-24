import React, { useState } from 'react';
import axiosInstance from './AxiosInstance';
import { useDispatch } from 'react-redux';
import { setAccessToken } from './authSlice';
import { useNavigate } from 'react-router-dom';

export default function Login() {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const dispatch = useDispatch();
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    try {
      // Create URLSearchParams object for form-urlencoded data
      const params = new URLSearchParams();
      params.append('email', email);
      params.append('password', password);

      const response = await axiosInstance.post('/login', params, {
        headers: {
          'Content-Type': 'application/x-www-form-urlencoded',
        },
      });

      const { token } = response.data;
      dispatch(setAccessToken({ token }));

      const decoded = JSON.parse(atob(token.split('.')[1]));
      if (decoded.role === 'ADMIN') navigate('/dashboard');
      else navigate('/');
    } catch (err) {
      console.error(err);
      alert('Invalid login credentials');
    }
  };

  return (
    <form onSubmit={handleLogin}>
      <input
        type="email"
        value={email}
        onChange={(e) => setEmail(e.target.value)}
        placeholder="Email"
      />
      <input
        type="password"
        value={password}
        onChange={(e) => setPassword(e.target.value)}
        placeholder="Password"
      />
      <button type="submit">Login</button>
    </form>
  );
}
