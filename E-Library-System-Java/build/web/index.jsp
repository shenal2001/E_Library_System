<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Welcome - E-Library</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <header>
        <div class="container">
            <div id="branding">
                <i class="fas fa-book-open"></i>
                <h1>E-Library System</h1>
            </div>
            <nav>
                <ul>
                    <li><a href="index.jsp" class="active"><i class="fas fa-home"></i> Home</a></li>
                    <li><a href="login.jsp"><i class="fas fa-sign-in-alt"></i> Login</a></li>
                    <li><a href="register.jsp"><i class="fas fa-user-plus"></i> Register</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <main class="hero-section">
        <div class="container">
            <div class="hero-content">
                <div class="hero-text">
                    <h2>Welcome to the E-Library</h2>
                    <p>Discover thousands of books, research papers, and digital resources at your fingertips. Join our community of readers and expand your knowledge with our comprehensive digital library system.</p>
                    
                    <div class="cta-buttons">
                        <a href="login.jsp" class="btn btn-primary">
                            <i class="fas fa-sign-in-alt"></i>
                            Login to Continue
                        </a>
                        <a href="register.jsp" class="btn btn-secondary">
                            <i class="fas fa-user-plus"></i>
                            Create Account
                        </a>
                    </div>
                </div>
                <div class="hero-image">
                    <div class="book-stack">
                        <div class="book book-1"></div>
                        <div class="book book-2"></div>
                        <div class="book book-3"></div>
                        <div class="floating-elements">
                            <i class="fas fa-book floating-icon icon-1"></i>
                            <i class="fas fa-graduation-cap floating-icon icon-2"></i>
                            <i class="fas fa-lightbulb floating-icon icon-3"></i>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </main>

    <section class="features">
        <div class="container">
            <h2 class="section-title">Why Choose Our E-Library?</h2>
            <div class="features-grid">
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-search"></i>
                    </div>
                    <h3>Smart Search</h3>
                    <p>Find books quickly with our advanced search functionality. Search by title, author, genre, or keywords to discover your next great read.</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-download"></i>
                    </div>
                    <h3>Digital Access</h3>
                    <p>Borrow and access your favorite books anytime, anywhere. Our digital lending system makes reading convenient and accessible.</p>
                </div>
                <div class="feature-card">
                    <div class="feature-icon">
                        <i class="fas fa-users"></i>
                    </div>
                    <h3>Community</h3>
                    <p>Connect with fellow readers and book enthusiasts. Share recommendations and discover new books through our reading community.</p>
                </div>
            </div>
        </div>
    </section>

    
    <footer>
        <div class="container">
            <div class="footer-content">
                <div class="footer-section">
                    <div class="footer-brand">
                        <i class="fas fa-book-open"></i>
                        <h3>E-Library System</h3>
                    </div>
                    <p>Your gateway to unlimited knowledge and digital reading experience.</p>
                </div>
                <div class="footer-section">
                    <h4>Quick Links</h4>
                    <ul>
                        <li><a href="index.jsp"><i class="fas fa-home"></i> Home</a></li>
                        <li><a href="login.jsp"><i class="fas fa-sign-in-alt"></i> Login</a></li>
                        <li><a href="register.jsp"><i class="fas fa-user-plus"></i> Register</a></li>
                    </ul>
                </div>
                <div class="footer-section">
                    <h4>Contact Info</h4>
                    <div class="contact-info">
                        <p><i class="fas fa-envelope"></i> info@elibrary.com</p>
                        <p><i class="fas fa-phone"></i> +94 777587980</p>
                        <p><i class="fas fa-map-marker-alt"></i> 123 Library St, Town hall</p>
                    </div>
                </div>
            </div>
            <div class="footer-bottom">
                <p>&copy; 2024 E-Library System. All rights reserved.</p>
            </div>
        </div>
    </footer>
</body>
</html>