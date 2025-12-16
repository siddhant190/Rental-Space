# Search & Discovery API Guide

## Overview
This guide explains how to use the Search & Discovery system for the rental application.

## Endpoints

### 1. Search Items
**POST** `/api/search/items`

**Request Body:**
```json
{
  "keyword": "camera",
  "category": "Electronics",
  "subCategory": "DSLR",
  "minPrice": 100,
  "maxPrice": 1000,
  "city": "Mumbai",
  "state": "Maharashtra",
  "latitude": 19.0760,
  "longitude": 72.8777,
  "radiusKm": 10,
  "sortBy": "price_asc",
  "page": 0,
  "size": 20
}
```

**Response:**
```json
{
  "items": [...],
  "totalItems": 45,
  "totalPages": 3,
  "currentPage": 0,
  "pageSize": 20
}
```

### 2. Get Popular Items
**GET** `/api/search/popular?limit=10`

### 3. Get Nearby Items
**GET** `/api/search/nearby?latitude=19.0760&longitude=72.8777&radiusKm=5&limit=20`

## Features

### Full-Text Search
- Searches across title, description, category, and subcategory
- Case-insensitive matching
- Partial word matching

### Location-Based Search
- Radius-based search using latitude/longitude
- City and state filtering
- Distance calculation

### Advanced Filtering
- Price range filtering
- Category/subcategory filtering
- Status filtering (only active items)

### Sorting Options
- Price (ascending/descending)
- Date (newest/oldest)
- Popularity (view count)
- Distance (for location-based searches)

### Pagination
- Configurable page size
- Total items and pages count
- Current page tracking

## Database Indexes
The following indexes are automatically created for optimal performance:
- Text index on title, description, category, subCategory
- Geospatial index on location field
- Compound indexes for filtering and sorting

## Usage Examples

### Basic Search
```bash
curl -X POST http://localhost:8080/api/search/items \
  -H "Content-Type: application/json" \
  -d '{"keyword": "camera", "page": 0, "size": 10}'
```

### Location-Based Search
```bash
curl -X POST http://localhost:8080/api/search/items \
  -H "Content-Type: application/json" \
  -d '{
    "keyword": "bike",
    "latitude": 19.0760,
    "longitude": 72.8777,
    "radiusKm": 5,
    "sortBy": "distance"
  }'
```

### Advanced Filtering
```bash
curl -X POST http://localhost:8080/api/search/items \
  -H "Content-Type: application/json" \
  -d '{
    "category": "Electronics",
    "minPrice": 500,
    "maxPrice": 5000,
    "city": "Mumbai",
    "sortBy": "price_asc",
    "page": 0,
    "size": 20
  }'
