
import { useState } from 'react';
import './App.css';
import Dashboard from './Dashboard';

function App() {

  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [message, setMessage] = useState('');
  const [loggedInUser, setLoggedInUser] = useState('');

  async function handleLogin() {

    try {
      const response = await fetch('http://localhost:8080/login', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify({
          email: email,
          password: password
        })
      });

      const data = await response.json();

      if (response.ok && data.message === 'Login successful') {
        setLoggedInUser(data.username);
        setMessage('');
      } else {
        setMessage(data.message);
      }

    } catch (error) {
      setMessage('Unable to connect to server');
    }
  }

  // Show Dashboard after successful login
  if (loggedInUser) {
    return <Dashboard username={loggedInUser} />;
  }

  // Otherwise, show Login page
  return (
    <div className="login-container">
      <div className="login-box">

        <h1>Login Dashboard</h1>
        <p>Welcome! Please login to continue.</p>

        <input
          type="email"
          placeholder="Enter your email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
        />

        <input
          type="password"
          placeholder="Enter your password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />

        <button onClick={handleLogin}>Login</button>

        <p>{message}</p>

      </div>
    </div>
  );
}

export default App;
