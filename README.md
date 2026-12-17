# 50/30/20 Budgeting App Tutorial

##Description
This is a Java Server Pages(JSP) based budgeting app built around the 50/30/20 budgeting rule.
50% is Needs, 30% is Wants, And 20% is Savings & Dept
Users can enter their monthly net income, log categorized expenses, view target vs. actual spending for each bucket, and save their budget data per user.

##Key Components
-BudgetBucket: Defines the NEEDS, WANT, and SAVINGS buckets along with target ratios and labels.
-AllocationCalculator and FiftyThirtyTwentyCalculator: These two calculate target dollar allocations for each bucket based on the monthly net income.
-BudgetEntry: This represents an indevidual expense with a description, amount, and BudgetBucket.
-UserBudgetPlan: Can store a user's username, monthly ne income, and expense entries, and computes the actual spending by bucket.
-BudgetPersistenceService: Saves and loads each user's UserBudgetPlan data to disk so returning users keep their saved plan.
-BudgetServlet: This one handles HTTP 'GET' and 'POST' requests at /budget, updates/saves plans, computes targets, and forwards data to budget.jsp.
-budget.jsp: Provides the from for entering income and expenses and displays the 50/30/20 summary breakdown.

##Instructions
-Step 1: Open the contents of the project in IntelliJ IDEA, make sure "Apache Tomcat 10.1" and the Servlet library are configured.
-Step 2: Make sure module compilation outputs .class files to 'src/WEB-INF'.
-Step 3: Run the Smart Tomcat configuration and type 'http://localhost:8080/FinalProject/budget' in the browser.
-Step 4: Enter a Username, monthly net income, and optional expense, then click the Update & Save button.
