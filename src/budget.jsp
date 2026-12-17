<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, budget.*" %>
<%
    UserBudgetPlan plan = (UserBudgetPlan) request.getAttribute("plan");
    Map<BudgetBucket, Double> targets = (Map<BudgetBucket, Double>) request.getAttribute("targets");
    Map<BudgetBucket, Double> actuals = (plan != null) ? plan.getActualSpendingByBucket() : Collections.emptyMap();
%>
<!DOCTYPE html>
<html>
<head>
    <title>50/30/20 Budgeting App</title>
</head>
<body>
    <h1>50/30/20 Budgeting App</h1>
    <form action="budget" method="post">
        <label>Username: <input type="text" name="username" value="<%= plan != null ? plan.getUsername() : "" %>" request></label><br>
        <label>Monthly Net Income ($): <input type="number" step="0.01" name="income" value="<%= plan != null ? plan.getMonthlyNetIncome() : 0.0 %>" required></label><br>
        <label>Expense Description: <input type="text" name="description"></label><br>
        <label>Expense Amount ($): <input type="number" step="0.01" name="amount"></label><br>
        <label>Category:
            <select name="bucket">
                <% for (BudgetBucket b : BudgetBucket.values()) { %>
                    <option value="<%= b.name() %>"><%= b.getLabel() %></option>
                <% } %>
            </select>
        </label><br>
        <button type="submit">Update &amp; Save</button>
    </form>

    <% if (plan != null && targets != null) { %>
        <h2>Summary for <%= plan.getUsername() %></h2>
        <table border="1" cellpadding="6">
            <tr>
                <th>Bucket</th>
                <th>Target ($)</th>
                <th>Actual ($)</th>
                <th>Remaining ($)</th>
            </th>
            <% for (BudgetBucket b : BudgetBucket.values()) {
                double target = targets.getOrDefault(b, 0.0);
                double actual = actuals.getOrDefault(b, 0.0);
                double remaining = target - actual;
            %>
            <tr>
                <td><%= b.getLabel() %></td>
                <td>$<%= String.format("%.2f", target) %></td>
                <td>$<%= String.format("%.2f", actual) %></td>
                <td>$<%= String.format("%.2f", remaining) %></td>
            </tr>
            <% } %>
        </table>
    <% } %>
</body>
</html>