"""Small content-based recommender. No external LLM or paid API needed."""
from fastapi import FastAPI
from pydantic import BaseModel, Field
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics.pairwise import cosine_similarity

app = FastAPI(title="Eco Finds recommendation service", version="1.0.0")

class Candidate(BaseModel):
    id: int
    text: str = Field(max_length=6000)

class RankRequest(BaseModel):
    query: str = Field(max_length=6000)
    candidates: list[Candidate] = Field(max_length=1000)

@app.get("/health")
def health():
    return {"status": "UP", "algorithm": "TF-IDF / cosine similarity"}

@app.post("/rank")
def rank(request: RankRequest):
    if not request.candidates:
        return {"ids": [], "scores": []}
    corpus = [request.query] + [item.text for item in request.candidates]
    try:
        vectors = TfidfVectorizer(ngram_range=(1, 2), stop_words="english", sublinear_tf=True).fit_transform(corpus)
        scores = cosine_similarity(vectors[0:1], vectors[1:]).ravel()
    except ValueError:
        scores = [0.0] * len(request.candidates)
    ranked = sorted(zip(request.candidates, scores), key=lambda item: (-float(item[1]), item[0].id))
    return {"ids": [item.id for item, _ in ranked], "scores": [round(float(score), 4) for _, score in ranked]}
