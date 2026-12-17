// src/api.jsx

const BASE_URL = "http://localhost:8080";

export async function loginUser(email, password) {
  const res = await fetch(`${BASE_URL}/users/login`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ email, password }),
  });

  if (!res.ok) {
    throw new Error("Invalid email or password");
  }
  return res.json();
}

export async function uploadDocument(file, type, userId) {
  const today = new Date().toISOString().split("T")[0]; // "YYYY-MM-DD" format

  const res = await fetch(`${BASE_URL}/documents`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      fileName: file.name,
      type: type,
      uploadDate: today,
      userId: userId,
    }),
  });

  if (!res.ok) {
    throw new Error("Upload failed");
  }
  return res.json();
}

export async function createAnalysis(documentId, type) {
  const today = new Date().toISOString().split("T")[0]; // "YYYY-MM-DD"

  const res = await fetch(`${BASE_URL}/analysis`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      documentId: documentId,
      summaryHindi: `Ye ${type} document successfully upload aur save ho gaya hai.`,
      redFlags: "Abhi AI/PDF parser connect karna baki hai.",
      ImportDates: today,
    }),
  });

  if (!res.ok) {
    throw new Error("Analysis save failed");
  }
  return res.json();
}
export async function getMyDocuments(userId) {
  const url = userId
    ? `${BASE_URL}/documents/user/${userId}`
    : `${BASE_URL}/documents`;
  const res = await fetch(url);
  if (!res.ok) throw new Error("Failed to fetch documents");
  return res.json();
}

export async function getDocumentById(id) {
  const res = await fetch(`${BASE_URL}/documents/${id}`);
  if (!res.ok) throw new Error("Document not found");
  return res.json();
}

export async function getAnalysisByDocumentId(documentId) {
  const res = await fetch(`${BASE_URL}/analysis/document/${documentId}`);
  if (!res.ok) throw new Error("Analysis not found");
  return res.json();
}