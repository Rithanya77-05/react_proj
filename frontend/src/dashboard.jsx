
function Dashboard({ username }) {
  return (
    <div className="dashboard-container">
      <h1>Welcome, {username}!</h1>
      <p>You have successfully logged in.</p>

      <div className="dashboard-card">
        <h2>My Dashboard</h2>
        <p>This is your personal dashboard.</p>
      </div>
    </div>
  );
}

export default Dashboard;
