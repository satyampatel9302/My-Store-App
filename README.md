# 📱 MobileMart - E-Commerce Mobile Store

A comprehensive Spring Boot e-commerce application for selling mobile phones with advanced features including AI-powered customer support, email notifications, and role-based authentication.

## 🚀 Features

### 🛍️ Core E-Commerce Features
- **Product Management**: Add, edit, delete, and view mobile phone products with detailed specifications
- **Category Management**: Organize products by mobile phone brands (Samsung, Oppo, Vivo, Realme, etc.)
- **Shopping Cart**: Add/remove products, manage quantities
- **Wishlist**: Save favorite products for later purchase
- **Order Management**: Complete purchase flow with order tracking
- **User Authentication**: Secure registration and login system

### 🤖 AI-Powered Features
- **Gemini AI Integration**: Intelligent chatbot for product recommendations
- **Smart Q&A**: Get personalized advice on mobile phone purchases

### 📧 Email Automation
- **Welcome Emails**: Automatic welcome emails for new user registrations
- **Order Confirmations**: Detailed order confirmation emails with purchase details
- **SMTP Integration**: Uses Brevo (formerly Sendinblue) for reliable email delivery

### 🔐 Security & Authentication
- **Role-Based Access Control**: 
  - `USER`: Regular customers
  - `NORMAL`: Standard admin users
  - `MASTER`: Super admin with full access
- **Password Encryption**: BCrypt password hashing
- **Session Management**: Secure user sessions
- **CSRF Protection**: Cross-site request forgery protection

## 🏗️ Architecture

### Technology Stack
- **Backend**: Spring Boot 3.5.5
- **Database**: MySQL 8.0
- **Frontend**: Thymeleaf templates with Bootstrap
- **Security**: Spring Security 6
- **Email**: Spring Mail with Brevo SMTP
- **AI**: Google Gemini API
- **Build Tool**: Maven
- **Java Version**: 21

### Project Structure
```
src/main/java/com/store/
├── config/          # Security and web configuration
├── controller/      # REST controllers for different modules
├── dto/            # Data Transfer Objects
├── entities/       # JPA entities (User, Product, Order, etc.)
├── entityRoles/    # Role enumeration
├── repository/     # Data access layer
└── service/        # Business logic layer
```

## 📊 Database Schema

### Core Entities
- **UserApp**: Customer information (name, email, password, role)
- **Admin**: Admin users with different privilege levels
- **Product**: Mobile phone details (specs, images, pricing)
- **Category**: Product categories (brands)
- **Cart**: Shopping cart items
- **Order**: Purchase orders with shipping details
- **Wishlist**: User's favorite products

### Key Relationships
- User → Cart (One-to-Many)
- User → Order (One-to-Many)
- User → Wishlist (One-to-Many)
- Product → Category (Many-to-One)
- Product → Admin (Many-to-One)
- Product → Cart (One-to-Many)

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- MySQL 8.0
- Maven 3.6+
- Email account (for SMTP configuration)
- Google Gemini API key

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd My-Store_app
   ```

2. **Database Setup**
   ```sql
   CREATE DATABASE `my-store`;
   ```

3. **Configure Application Properties**
   Update `src/main/resources/application.properties`:
   ```properties
   # Database Configuration
   spring.datasource.url=jdbc:mysql://localhost:3306/my-store?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC&useLegacyDatetimecode=false
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   
   # Email Configuration (Brevo SMTP)
   spring.mail.host=smtp-relay.brevo.com
   spring.mail.port=587
   spring.mail.username=your_brevo_username
   spring.mail.password=your_brevo_password
   spring.mail.properties.mail.smtp.from=your_email@domain.com
   
   # Gemini AI Configuration
   gemini.api.url=Your gemini url
   gemini.api.key=your_gemini_api_key
   ```

4. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

5. **Access the Application**
   - User Interface: `http://localhost:9094/user/home`
   - Admin Interface: `http://localhost:9094/admin/home`

## 👥 User Roles & Permissions

### Customer (USER)
- Browse products and categories
- Add items to cart and wishlist
- Place orders
- View order history
- Use AI chatbot for product recommendations

### Admin (NORMAL)
- Manage products (CRUD operations)
- Manage categories
- View and manage orders
- Access admin dashboard

### Master Admin (MASTER)
- All NORMAL admin permissions
- Manage other admin users
- System-wide configurations
- Advanced analytics and reports

## 🛠️ API Endpoints

### User Endpoints
- `GET /user/home` - Home page with categories
- `GET /user/shop` - Product catalog
- `GET /user/category/{id}` - Products by category
- `GET /user/product/{id}` - Product details
- `POST /user/cart/add/{productId}` - Add to cart
- `GET /user/cart` - View cart
- `POST /user/purchase/{id}` - Purchase item
- `GET /user/orders` - Order history
- `GET /user/chat` - AI chatbot interface
- `POST /user/ask` - Submit question to AI

### Admin Endpoints
- `GET /admin/dashboard` - Admin dashboard
- `GET /admin/products/all` - List all products
- `GET /admin/products/add` - Add a product form
- `POST /admin/products/add` - Create product
- `GET /admin/category/all` - List categories
- `POST /admin/category/add` - Create category
- `GET /admin/orders` - View all orders

## 🎨 Frontend Features

### User Interface
- **Responsive Design**: Mobile-friendly interface
- **Product Gallery**: Multiple product images with zoom
- **Category Navigation**: Easy browsing by brand
- **Shopping Cart**: Real-time cart updates
- **Order Tracking**: Order status and history
- **AI Chat Interface**: Interactive chatbot for support

### Admin Interface
- **Dashboard**: Overview of sales and products
- **Product Management**: Rich product editor with image upload
- **Category Management**: Brand and category organization
- **Order Management**: Process and track customer orders
- **User Management**: Admin user administration

## 📧 Email Templates

### Welcome Email
- Personalized welcome message
- Platform features overview

### Order Confirmation
- Order details and summary
- Product information
- Shipping information

## 🤖 AI Integration

### Gemini AI Features
- **Product Recommendations**: Get personalized mobile phone suggestions
- **Technical Support**: Answer questions about specifications
- **Comparison Help**: Compare different mobile models

### Chat Interface
- Real-time conversation
- Context-aware responses
- Mobile phone expertise

## 🔧 Configuration

### Environment Variables
Set these in your environment or application.properties:
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `SPRING_MAIL_USERNAME`
- `SPRING_MAIL_PASSWORD`
- `GEMINI_API_KEY`

### File Upload Configuration
- Product images stored in `src/main/resources/static/productImg/`
- Category images stored in `src/main/resources/static/categoryImg/`
- Supports multiple image formats (PNG, JPG, WEBP)

## 🚀 Deployment

### Production Considerations
1. **Database**: Use production MySQL instance
2. **Email**: Configure production SMTP settings
3. **Security**: Enable CSRF protection
4. **Logging**: Configure proper logging levels
5. **Monitoring**: Set up application monitoring


## 📝 License

This project is licensed under the MIT License—see the [satyampatel9302] file for details.

## 👨‍💻 Author

**Your Name**
- GitHub: [satyampatel9302](https://github.com/satyampatel9302)
- Email: satyampatelji9302@gmail.com

## 🙏 Acknowledgments

- Spring Boot community for excellent documentation
- Google Gemini for AI capabilities
- Brevo for reliable email services
- Bootstrap for responsive UI components

**Happy Shopping! 🛒📱**