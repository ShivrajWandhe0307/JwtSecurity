import React from 'react';
import { Link } from 'react-router-dom';
import { FaSignInAlt, FaUserPlus, FaTachometerAlt, FaSignOutAlt } from 'react-icons/fa';
import { useSelector, useDispatch } from 'react-redux';
import { clearAccessToken } from './authSlice';
import { useNavigate } from 'react-router-dom';
export default function Navbar() {
  const { role, isAuthenticated } = useSelector((state) => state.auth);
  const dispatch = useDispatch();
  const navigate=useNavigate();

  const logout = () => {
    dispatch(clearAccessToken());
    navigate("/")
  };

  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-dark">
      <div className="container-fluid">
        <div className="navbar-nav">
          {!isAuthenticated && (
            <>
              <Link className="nav-link d-flex align-items-center" to="/login">
                <FaSignInAlt className="me-1" /> Login
              </Link>
              <Link className="nav-link d-flex align-items-center" to="/register">
                <FaUserPlus className="me-1" /> Register
              </Link>
            </>
          )}
        </div>

        <div className="navbar-nav ms-auto">
          {isAuthenticated && role === 'ADMIN' && (
            <Link className="nav-link d-flex align-items-center" to="/dashboard">
              <FaTachometerAlt className="me-1" /> Dashboard
            </Link>
          )}
          {isAuthenticated && (
            <button className="btn btn-danger ms-2" onClick={logout}>
              <FaSignOutAlt /> Logout
            </button>
          )}
        </div>
      </div>
    </nav>
  );
}
