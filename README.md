# 🧠 Embedding Search — Spring Boot + MongoDB

## 🌿 1. Overview

This project implements **Embedding-based Search** in Spring Boot.

Instead of matching only words, it understands **meaning**.

Text is converted into numeric vectors (embeddings).
Then we compare vectors using **cosine similarity** to find the closest meaning.

---

## 🤔 Example

```
Query : cache performance
```

Even though we never typed “Redis”, the system returns:

```
Redis cache improves application performance
```

Because both sentences talk about the **same concept**.

---

## 🧠 2. What Are Embeddings?

Embeddings convert text into numbers.

Example (simplified):

```
"Redis cache" -> [0.21, 0.13, 0.45, ...]
"Fast performance" -> [0.20, 0.14, 0.44, ...]
```

Since both vectors are close → they are meaningfully similar.

We compare vectors using:

### ✅ Cosine Similarity

Measures angle between two vectors:

```
1.0  → exactly same meaning
0.5  → somewhat similar
0.0  → no relation
```

---

## 🏗 3. Architecture

```
User → REST API → Generate / Fetch Embeddings → Compare Similarity → Return Ranked Results
```

---

## 💾 4. Storage (MongoDB)

Each document stored in MongoDB contains:

```json
{
  "text": "India is a country",
  "embedding": [0.12, 0.33, 0.44, ...]
}
```

Embeddings are generated during save and stored permanently.

So search becomes very fast later.

---

## 🔍 5. How Search Works (Step-By-Step)

1️⃣ User sends query text<br>
2️⃣ System generates embedding for query<br>
3️⃣ Fetch all stored embeddings from MongoDB<br>
4️⃣ Compare query vector with each vector<br>
5️⃣ Sort results by highest similarity score<br>
6️⃣ Return ranked results<br>

---

## 🌐 6. API Endpoint

### Request

```
GET /api/embedding?query=<text>
```

### Example

```
http://localhost:8080/api/embedding?query=cache performance
```

### Response

```json
[
  {
    "text": "Redis cache improves application performance",
    "score": 0.98
  },
  {
    "text": "In-memory caching using Redis",
    "score": 0.96
  }
]
```

Highest similarity appears first.

---

## 🛠 7. Technologies Used

* Java
* Spring Boot
* MongoDB
* Vector math (cosine similarity)
* Maven

---

## ▶️ 8. How to Run

### 1️⃣ Start MongoDB

Make sure MongoDB service is running.

### 2️⃣ Run Application

```
mvn spring-boot:run
```

### 3️⃣ Test API

```
http://localhost:8080/api/embedding?query=india
```

---

## 📚 9. What I Learned

✔ Basics of embeddings<br>
✔ Meaning-based search vs keyword search<br>
✔ Working with vectors<br>
✔ Ranking results by similarity<br>

---

## 🚀 10. Future Enhancements

* Store query logs
* Pagination & UI search
* Combine with fuzzy search (Hybrid)

---

## ✅ Summary

> Embedding search finds results based on **meaning**, not exact keywords.
> This makes search much smarter and more user-friendly.

---
