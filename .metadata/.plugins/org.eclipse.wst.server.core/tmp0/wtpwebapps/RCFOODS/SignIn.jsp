<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>RC Foods</title>
<style>
@import url('https://fonts.googleapis.com/css2?family=Bungee+Spice&display=swap');
body{
background-image:url("RCFoodsImages/Bgbpic.png");
background-repeat: no-repeat;
  background-size: cover;
}
body::before {
    content: "";
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: inherit;
    filter: blur(5px);  
    z-index: -1;
}

.icon{
    height:200px;
    width:200px;
}
.Login{
    position: relative;
   width:600px;
    background-color: rgb(225, 225, 157);
     box-shadow: rgba(0, 0, 0, 0.25) 0px 54px 55px, rgba(0, 0, 0, 0.12) 0px -12px 30px, rgba(0, 0, 0, 0.12) 0px 4px 6px, rgba(0, 0, 0, 0.17) 0px 12px 13px, rgba(0, 0, 0, 0.09) 0px -3px 5px; 
    margin:10% auto;
    padding: 20px;
    border-radius: 10px;
}
h1{
    font-family: "Bungee Spice", sans-serif;
}
input{
    border:0px;
    margin-bottom: 35px;
    padding:10px;
    outline: 0px;
    background-color: rgb(241, 241, 219);
    width: 50%;
}

input:focus{
    border-bottom:2px solid black;
}
.submit{
    font-weight: bold;
    text-transform: uppercase;
    color:white;
    background-color:  rgb(251, 99, 44);;
    cursor: pointer;
}
.submit:hover
{
    color:black;
    background-color: rgb(200, 70, 30);
}
.icon{
    position:absolute ;
    top:25%;
    right:10%;
}
</style>
</head>

<body>
    <div class="Login">
       <h1>Login</h1>
        <form method="post" action="SignInServlet">
            <input type="text" name="userName" class="userName" placeholder="UserName" required>
            <input type="password" name="password" class="password" placeholder="password" required>
            <input type="submit" name="submit" class="submit" value="Login">
        <div class="BackgroundImage">
           <img src="RCFoodsImages/Rigster.png" class="icon">
        </div>
        <div>
        <p style="margin-top: 20px; font-size: 25px;">
   			 Don't have an account? 
    		<a href="SignUp.jsp" style="font-weight:bold; text-decoration:none; color:orange;">Create Account</a>
			</p>
		</div>
    </div>
</body>
</html>