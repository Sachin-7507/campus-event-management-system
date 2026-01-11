
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous" />
	
    
    <link rel="stylesheet" href="CSS/loginpage.css"/>

</head>
<body>

	<div class="container-fluid vh-100">
      <div class="row h-100">
        <!-- Left Side: Login Form -->
        <div class="col-md-6 d-flex justify-content-center align-items-start bg-light pt-5">

          <div
            class="box p-5 shadow rounded"
            style="width: 80%; max-width: 400px"
          >
            <!-- Title -->
            <h2 class="text-center mb-2">Log In</h2>
            <p class="text-center text-muted mb-4">
              Welcome back! Please enter your details
            </p>

            <!-- Form -->
            <form action="login" name="frm" method="POST">
              <div class="mb-3">
                <label for="inputEmail" class="form-label" name="username">Username</label>
                <input type="text" class="form-control" id="inputEmail" name="username" placeholder="Enter username" required />
              </div>
              <div class="mb-2">
                <label for="inputPassword" class="form-label" name="password">Password</label>
                <input type="password" class="form-control" id="inputPassword" name="password" placeholder="Enter password" required />
              </div>
              
              
              <div class="mb-3">
  				<label for="role" class="form-label">Login As</label>
  				<select class="form-select" id="role" name="role" required>
    				<option value="">-- Select Role --</option>
   		 			<option value="student" >Student</option>
    				<option value="admin">Admin</option>
  				</select>
			</div>

              <!-- Login button -->
              <div class="mb-3">
               <input type="submit" name="s" value="Log In" class="btn btn-primary w-100 mt-5" />
              </div>
              
            </form>
          </div>
        </div>

        <!-- Right Side: Image -->
        <div class="col-md-6 d-none d-md-block p-0">
          <img
            src="Images/login.jpg"
            alt="Login Image"
            class="img-fluid vh-100"
            style="object-fit: cover; width: 100%"
          />
        </div>
      </div>
    </div>
	
	
	 <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>