# RentalSpace API Endpoints Guide

## Complete Endpoint List with Security

### Public Endpoints (No Auth Required):
- `GET /public/home` - Welcome message
- `GET /public/rental-items` - Browse all rental items
- `GET /public/rental-items/search` - Public search with basic filters
- `GET /public/rental-items/popular` - Popular items
- `GET /public/rental-items/nearby` - Nearby items

### Protected Endpoints (Auth Required):
- `POST /api/search/items` - Advanced search with full filters
- `GET /api/search/popular` - Popular items (authenticated)
- `GET /api/search/nearby` - Nearby items (authenticated)
- `GET /api/search/suggestions` - Search suggestions (authenticated)

### Authentication Endpoints:
- `POST /auth/register` - User registration
- `POST /auth/login` - User login
- `POST /auth/verify-email` - Email verification
- `POST /auth/send-otp` - Send mobile OTP
- `POST /auth/verify-otp` - Verify mobile OTP
- `` - Email already register, but not verified
