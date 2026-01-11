<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>


 <!-- Bootstrap Link -->
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
      crossorigin="anonymous"
    />

    <!-- CSS LINK -->
    <link rel="stylesheet" href="CSS/homepage.css" />

 
    <!-- Font awesome link -->
    <link
      rel="stylesheet"
      href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/7.0.1/css/all.min.css"
      integrity="sha512-2SwdPD6INVrV/lHTZbO2nodKhrnDdJK9/kg2XD1r9uGqPo1cUbujc+IYdlYdEErWNu69gVcYgdxlmVmzTWnetw=="
      crossorigin="anonymous"
      referrerpolicy="no-referrer"
    />
    
</head>
<body>
	<header>
      <nav class="navbar navbar-expand-md navbar-dark bg-dark">
        <div class="container">
         
          <a class="navbar-brand fw-bold" href="index.html">EventManagement</a>


          <!-- Hamburger toggle for mobile -->
          <button
            class="navbar-toggler"
            type="button"
            data-bs-toggle="collapse"
            data-bs-target="#navbarNav"
            aria-controls="navbarNav"
            aria-expanded="false"
            aria-label="Toggle navigation"
          >
            <span class="navbar-toggler-icon"></span>
          </button>

          <!-- Navigation links -->
          <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
              <li class="nav-item">
                <a class="nav-link" href="index.html">Home</a>
              </li>
              <li class="nav-item">
                <a class="nav-link" href="about.html">About</a>
              </li>
              <li class="nav-item">
                <a class="nav-link" href="contact.html">Contact</a>
              </li>
              <li class="nav-item">
                <a class="nav-link" href="signup.html">Sign Up</a>
              </li>
              <li class="nav-item">
                <a class="nav-link" href="login.html">Sign In</a>
              </li>
            </ul>
          </div>
        </div>
      </nav>
    </header>
    <!-- Header End -->

    <!-- Welcome message -->
    <section class="welcome-section text-center mt-5">
      <div class="container">
        <h1 class="mb-4">Welcome to Event Management</h1>
        <p class="lead mb-4">
  			A smart solution to create, manage, and participate in campus events with
  			ease and efficiency.
		</p>

        <div class="img">
          <imgn src="Images/homepage2.jpg" alt="Welcome Image" class="img-fluid rounded shadow"/>
        </div>
        
        <a href="LoginPage.jsp" class="btn btn-primary btn-lg mt-4">Get Started</a>
        
      </div>
    </section>

    <!-- Footer Start -->
    <footer class="bg-dark text-white mt-5">
      <div class="container py-4 text-center">
        <p>&copy; 2025 EventManagement. All Rights Reserved.</p>
        <div>
          <a href="index.html" class="text-white me-3">Home</a>
          <a href="about.html" class="text-white me-3">About</a>
          <a href="contact.html" class="text-white">Contact</a>
        </div>
        <small class="d-block mt-2">Made by Sachin Kanade</small>
      </div>
    </footer>
    
    
    
      <script
      src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
      integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
      crossorigin="anonymous"
    ></script>
</body>
</html>