import re
from typing import List
import pandas as pd
from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel

app = FastAPI(title="BillWise AI Service")

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_methods=["*"],
    allow_headers=["*"],
)

class TextInput(BaseModel):
    raw_text: str

class ExpenseItem(BaseModel):
    merchant: str
    amount: float
    category: str

@app.post("/parse-text")
def parse_text(data: TextInput):
    text = data.raw_text.strip()

    amount_match = re.search(r"(?:₹|Rs\.?|INR)\s*([\d,]+(?:\.\d{1,2})?)", text, re.IGNORECASE)
    amount = float(amount_match.group(1).replace(",", "")) if amount_match else 0.0

    merchant_match = re.search(r"(?:to|at)\s+([A-Za-z0-9 &._-]+?)(?:\s+on|\s+via|\s+UPI|\.|,|$)", text, re.IGNORECASE)
    merchant = merchant_match.group(1).strip() if merchant_match else "Unknown Merchant"

    lower = text.lower()
    if any(k in lower for k in ["swiggy", "zomato", "cafe", "restaurant", "canteen", "food", "pizza", "tea"]):
        category = "Food"
    elif any(k in lower for k in ["uber", "ola", "rapido", "bmtc", "metro", "irctc", "bus", "fuel"]):
        category = "Travel"
    elif any(k in lower for k in ["pvr", "bookmyshow", "netflix", "movie", "game"]):
        category = "Entertainment"
    else:
        category = "General"

    return {
        "merchant": merchant,
        "amount": amount,
        "category": category
    }

@app.post("/analytics")
def get_analytics(expenses: List[ExpenseItem]):
    if not expenses:
        return {"total_spend": 0.0, "by_category": {}}
    df = pd.DataFrame([e.model_dump() for e in expenses])
    by_cat = df.groupby("category")["amount"].sum().to_dict()
    return {
        "total_spend": float(df["amount"].sum()),
        "by_category": by_cat
    }
