# In-Memory Cache with LRU Eviction

A thread-safe, in-memory cache built with Java and Spring Boot that implements the **Least Recently Used (LRU)** eviction policy with **O(1)** time complexity for all core operations.

The implementation combines a **HashMap** for constant-time key lookups with a **Doubly Linked List** for tracking access order, enabling efficient, predictable cache behavior under capacity constraints.

---

## Overview

Caching is a fundamental technique in backend systems used to reduce database load, decrease response times, and improve overall application performance.

This project demonstrates how production-grade caching systems handle:

- Fast key-based retrieval
- Capacity-limited storage
- Automatic eviction of stale entries
- Safe concurrent access

When the cache reaches its configured capacity, the **least recently used entry is automatically evicted** to make room for new data.

---

## Key Features

- LRU (Least Recently Used) eviction strategy
- O(1) `get()`, `put()`, and eviction operations
- Generic cache implementation (`<K, V>`)
- Thread-safe via `ReentrantLock`
- REST API for cache interaction
- Configurable capacity via `application.yml`
- Manual entry deletion

---

## System Design

### HashMap

```java
Map<K, Node<K, V>>
```

Provides O(1) lookup, insertion, and deletion of cache entries.

### Doubly Linked List

Maintains usage order:

```
Head <-------> Tail
 MRU            LRU
```

- **Head** — Most Recently Used item
- **Tail** — Least Recently Used item

Used to move accessed nodes, remove stale nodes, and perform eviction — all in O(1).

---

## How LRU Eviction Works

**Cache capacity = 4**

**1. Insert four items**

```
PUT(A) → PUT(B) → PUT(C) → PUT(D)

D → C → B → A
```

**2. Access B**

```
GET(B)

B → D → C → A
```

B moves to the front as the most recently used item.

**3. Insert a fifth item**

```
PUT(E)
```

The cache is full, so the least recently used item (**A**) is evicted:

```
E → B → D → C
```

---

## Thread Safety

Concurrent access is handled with `ReentrantLock`. Critical sections of `get()` and `put()` are protected by explicit locking:

```java
lock.lock();
try {
    // cache operation
} finally {
    lock.unlock();
}
```

This prevents race conditions when multiple threads read or modify the cache simultaneously.

---

## Project Structure

```
src/main/java/com/example/cache
├── controller
│   └── CacheController.java
├── service
│   └── CacheService.java
├── core
│   ├── LRUCache.java
│   └── Node.java
└── LruCacheServiceApplication.java
```

| Layer | Responsibility |
|---|---|
| Controller | Exposes REST endpoints |
| Service | Business logic |
| Core | Cache implementation |
| Node | Doubly linked list node |

---

## API Endpoints

### Insert / Update Entry

```http
PUT /cache
```

**Request body**

```json
{
  "key": "user1",
  "value": "Philip"
}
```

**Response:** `200 OK`

### Retrieve Entry

```http
GET /cache/{key}
```

**Example:** `GET /cache/user1`

**Response:** `200 OK` with body `Philip`, or `404 Not Found` if the key doesn't exist.

### Delete Entry

```http
DELETE /cache/{key}
```

**Example:** `DELETE /cache/user1`

**Response:** `200 OK` or `204 No Content`

---

## Configuration

Cache capacity is configured in `application.yml`:

```yaml
cache:
  capacity: 4
```

Changing this value updates the maximum cache size accordingly.

---

## Complexity Analysis

| Operation | Time Complexity |
|---|---|
| Get | O(1) |
| Put | O(1) |
| Delete | O(1) |
| Move to Head | O(1) |
| Eviction | O(1) |

**Space Complexity:** O(n), where n = cache capacity

---

## Design Decisions

- **HashMap** — provides direct, constant-time access to cache entries by key.
- **Doubly Linked List** — enables O(1) node removal, repositioning, and eviction without shifting elements.
- **ReentrantLock** — gives explicit, fine-grained control over synchronization, avoiding cache corruption under concurrent access.

---

## Getting Started

### Clone the repository

```bash
git clone https://github.com/Bhavin-0/In-memory-cache.git
cd In-memory-cache
```

### Run the application

```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

---

## Future Enhancements

- Time-To-Live (TTL) expiration
- Scheduled cleanup threads
- Cache hit/miss statistics
- LFU eviction policy
- ReadWriteLock optimization
- JUnit test coverage
- Metrics and monitoring
- Distributed cache support

---

## Skills Demonstrated

Data Structures & Algorithms · LRU Cache Design · HashMap Internals · Doubly Linked Lists · Thread Safety & Explicit Locking · REST API Development · Spring Boot · Generic Programming · Backend System Design

---

## Author

**Philip Mishra**
GitHub: [@Bhavin-0](https://github.com/Bhavin-0)
