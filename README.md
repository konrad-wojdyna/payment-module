# 💳 Payment Module

> ** project:** Building production-ready payment integration with Strategy Pattern using PayPal and Stripe

---

## 🎯 **Goal**

Build professional payment integration by building a real payment module with:

- **Stripe** (synchronous payments)
- **PayPal** (asynchronous payments)
- **Strategy Pattern** (design pattern in practice)

---

## 🛠️ **Tech Stack**

**Backend:**

- Java 21 / Spring Boot 3.x
- PostgreSQL (Docker)
- Spring Data JPA
- Stripe Java SDK
- PayPal Java SDK

**Frontend:**

- React 18
- TypeScript
- Vite
- Tailwind CSS + shadcn/ui
- Axios

**DevOps:**

- Docker Compose (PostgreSQL)
- Git + GitHub

---

## 🚀 **Quick Start**

### **Prerequisites**

```bash
# Required:
- Java 21
- Node.js 18+
- Docker & Docker Compose
- Git
```

### **1. Clone & Setup Database**

```bash
git clone https://github.com/konrad-wojdyna/payment-module-learning.git
cd payment-module-learning

# Start PostgreSQL
docker-compose up -d

# Verify database is running
docker ps
```

### **2. Backend Setup**

```bash
cd backend
./mvnw spring-boot:run

# Backend runs on: http://localhost:8080
```

### **3. Frontend Setup**

```bash
cd frontend
npm install
npm run dev

# Frontend runs on: http://localhost:5173
```

---

## 📂 **Project Structure**

```
payment-module-learning/
├── backend/              # Spring Boot application
│   ├── src/
│   │   └── main/
│   │       ├── java/.../payment/
│   │       │   ├── controller/
│   │       │   ├── service/
│   │       │   ├── strategy/     # Strategy Pattern implementations
│   │       │   ├── model/
│   │       │   └── repository/
│   │       └── resources/
│   │           └── application.properties
│   └── pom.xml
│
├── frontend/             # React + TypeScript application
│   ├── src/
│   │   ├── components/
│   │   │   └── payment/
│   │   ├── services/
│   │   └── types/
│   └── package.json
│
├── docker-compose.yml    # PostgreSQL setup
├── .gitignore
├── README.md
└── .env.example          # env example
```

---

### **Design Patterns**

- ✅ **Strategy Pattern** - Multiple payment providers with unified interface
- ✅ **Dependency Injection** - Spring's IoC container
- ✅ **Factory Pattern** - Strategy selection logic

### **Features:**

- ✅ Synchronous vs Asynchronous payment flows
- ✅ Webhook handling & signature verification
- ✅ Error handling & retry logic
- ✅ Database transactions
- ✅ REST API design

---

## 🔐 **Environment Variables**

Create `.env` files (NOT committed to Git!):

**Backend:** `backend/src/main/resources/.env`

```env
# Database
DATABASE_URL=jdbc:postgresql://localhost:5432/payments_db
DATABASE_USERNAME=admin
DATABASE_PASSWORD=your_secret_password_here

# Stripe
STRIPE_API_KEY=sk_test_...
STRIPE_WEBHOOK_SECRET=whsec_...

# PayPal
PAYPAL_CLIENT_ID=...
PAYPAL_CLIENT_SECRET=...
PAYPAL_MODE=sandbox
```

**Frontend:** `frontend/.env`

```env
VITE_API_URL=http://localhost:8080/api
VITE_STRIPE_PUBLIC_KEY=pk_test_...
```

---

## 📊 **Current Status**

🚧 **Work in Progress**

---

## 📖 **Documentation**

- `ARCHITECTURE.md` - Architecture decisions
- API docs - Generated after backend completion

---

## 🤝 **Contributing**

This is a personal project. Feel free to fork and learn!

---

## 📝 **License**

MIT License - Educational purposes

---

## 🎓 **Resources**

- [Stripe API Docs](https://stripe.com/docs/api)
- [PayPal Developer Docs](https://developer.paypal.com/docs/)
- [Strategy Pattern](https://refactoring.guru/design-patterns/strategy)
- [Spring Boot Guides](https://spring.io/guides)
