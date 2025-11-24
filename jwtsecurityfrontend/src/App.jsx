import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import { Provider } from 'react-redux';
import { store } from './store';
import Navbar from './Navbar';
import Login from './Login';
import 'bootstrap/dist/css/bootstrap.min.css';
import Registration from './Registration';
import Dashboard from './Dashboard';
import Home from './Home';

function App() {
  return (
    <Provider store={store}>
      <Router>
        <Navbar />
        <Routes>
          <Route path="/login" element={<Login />} />
          <Route path="/" element={<Home/>} />
          <Route path="/dashboard" element={<Dashboard/>} />
              <Route path="/register" element={<Registration/>} />
        </Routes>
      </Router>
    </Provider>
  );
}

export default App;
