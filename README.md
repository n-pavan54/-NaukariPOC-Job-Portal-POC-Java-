# 📘 NaukariPOC — Job Portal Simulation (Java)

## 📌 Project Overview
A console-based job portal simulation (inspired by Naukri.com) built entirely with
**Java conditional statements**. The user logs in, completes a profile, searches for jobs,
and goes through eligibility checks — mimicking a real-world application flow.

**Flow:** Login → Profile → Skills → Experience → Salary → Resume → Apply → Status → Notifications

---

## 🎯 What I Learnt (In Depth)

### 1️⃣ Conditional Statements — The Core
| Concept | Where I Used It | What I Understood |
|---|---|---|
| `if / else` | Login success vs wrong password vs not registered | Multiple outcomes need else-if ladders, not just if/else |
| `else-if ladder` | Profile strength (≥90 / 60–89 / <60), Experience tiers | Order matters! Checking <60 first would break the logic |
| **Nested if-else** | Job search → role → experience → salary → resume → apply (7 levels deep) | Real logic chains require conditions inside conditions |
| Boundary conditions | `exp >= 5` — tested 4, 5, 6 separately | `>=` vs `>` changes who qualifies; always test the boundary value |
| Logical operators `&&`, `||`, `!` | "Java AND experience" eligibility, `!(isResumeUploaded)` | Combining multiple conditions avoids deep nesting |
| String comparison | `.equals()` vs `==` and `.equalsIgnoreCase()` for `SALES` / `sales` | `==` compares references, `.equals()` compares content — classic beginner trap |

### 2️⃣ Real-World Thinking
- **Flow design:** before coding, mapped the full user journey (login → apply → notify) on paper
- **Validation mindset:** every input can fail — wrong password, missing resume, unrealistic salary
- **Negotiation logic:** if expected salary ≤ 10% above offer → "negotiable" instead of hard reject
  → learnt that business rules are rarely yes/no
- **User experience:** friendly messages like "Upload your resume first" instead of raw rejections

### 3️⃣ Common Mistakes I Made & Fixed 🐞
- ❌ Used `==` to compare Strings → fixed to `.equals()`
- ❌ Forgot `break`-style ordering in else-if ladder → weaker profile got "strong" message
- ❌ Tested only happy path → added negative cases (wrong password, caps input, boundary values)
- ❌ Deep nesting became unreadable → used `&&` to flatten some conditions

### 4️⃣ Testing Discipline 🧪
Created a mental test matrix before declaring "done":
| Type | Example |
|---|---|
| Happy path | Correct login + everything valid → Applied ✅ |
| Negative | Wrong password → Incorrect Password! |
| Boundary | Experience exactly 5 → Good to go |
| Case sensitivity | Role `SALES` vs `sales` → same result |
| Edge | Expected 12 vs Offered 10 → Negotiable, not Rejected |

---

## 🛠 Tech Stack
- **Java (JDK 8+)** — pure core Java, no frameworks
- `Scanner` — reading String, int, double, boolean inputs from console

## 🔐 Test Credentials
| Username | Password |
|----------|----------|
| Pavan    | Pavan@123|

---

## 🚀 How to Run
1. Clone this repo / import into Eclipse
2. Run `NaukariPOC.java`
3. Follow the console prompts

---

## 🔮 Next Steps (Learning Roadmap)
- [ ] Add login retry using `while` loop
- [ ] Refactor nested logic into separate **methods** (clean code)
- [ ] Support multiple users using **HashMap**
- [ ] Replace else-if status ladder with **switch-case**
- [ ] Move from console to **file/database** storage

---

## 💡 Key Takeaway
> Conditional logic is the skeleton of every real application. Before loops, collections
> and frameworks — mastering if/else, nesting, boundaries and validation is what turns
> code into a *working system*.

---

👤 **Author:** Pavan — Java Practice Project
