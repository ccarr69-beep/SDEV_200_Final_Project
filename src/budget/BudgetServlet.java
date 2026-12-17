package budget;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

@WebServlet("/budget")
public class BudgetServlet extends HttpServlet {
    private BudgetPersistenceService persistenceService;
    private AllocationCalculator calculator;

    @Override
    public void init() throws ServletException {
        try {
            String dataDir = getServletContext().getRealPath("/WEB-INF/budget_data");
            if (dataDir == null) {
                dataDir = System.getProperty("user.home") + "/budget_data";
            }
            persistenceService = new BudgetPersistenceService(dataDir);
            calculator = new FiftyThirtyTwentyCalculator();
        } catch (IOException e) {
            throw new ServletException("Failed to initialize storage service", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String username = request.getParameter("username");
        if (username != null && !username.trim().isEmpty()){
            try {
                UserBudgetPlan plan = persistenceService.loadPlan(username.trim());
                Map<BudgetBucket, Double> targets = calculator.calculateTargets(plan.getMonthlyNetIncome());
                request.setAttribute("plan", plan);
                request.setAttribute("targets", targets);
            } catch (ClassNotFoundException e) {
                throw new ServletException("Error loading budget plan", e);
            }
        }
        request.getRequestDispatcher("/budget.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username").trim();
        double income = Double.parseDouble(request.getParameter("income"));

        String description = request.getParameter("description");
        String amountStr = request.getParameter("amount");
        String bucketStr = request.getParameter("bucket");

        try {
            UserBudgetPlan plan = persistenceService.loadPlan(username);
            plan.setMonthlyNetIncome(income);

            if (description != null && !description.trim().isEmpty()
                    && amountStr != null && !amountStr.trim().isEmpty()) {
                double amount = Double.parseDouble(amountStr);
                BudgetBucket bucket = BudgetBucket.valueOf(bucketStr);
                plan.addEntry(new BudgetEntry(description.trim(), amount, bucket));
            }
            persistenceService.savePlan(plan);

            Map<BudgetBucket, Double> targets = calculator.calculateTargets(plan.getMonthlyNetIncome());
            request.setAttribute("plan", plan);
            request.setAttribute("targets", targets);
        } catch (ClassNotFoundException e) {
            throw new ServletException("Error processing budget update", e);
        }

        request.getRequestDispatcher("/budget.jsp").forward(request, response);
    }
}