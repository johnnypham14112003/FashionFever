<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <!-- Template -->
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="shortcut icon" href="imgs/Template/favicon.png" type="img/png">
        <title>Login - Fashion Fever</title>
    </head>
    <body>
        
        <div>
            <button title="Close (Esc)" type="button">×</button>
            <div>
                <form action="login" method="get">
                    <h3>Welcome Back!</h3>
                    <p>Login to your account below</p>
                    <input type="text" name="username" placeholder="Username">
                    <input type="password" name="password" placeholder="Password">

                    <input type="submit" value="Login">
                </form>
            </div>
            
            <div><!--Other option-->
                <p><a href="">Forgot password?</a></p>
                <p><a href="">Create new</a></p>
            </div>
        </div>
    </body>
</html>
