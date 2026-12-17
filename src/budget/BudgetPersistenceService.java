package budget;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class BudgetPersistenceService {
    private final Path storageDir;

    public BudgetPersistenceService(String directoryPath) throws IOException {
        this.storageDir = Paths.get(directoryPath);
        Files.createDirectories(this.storageDir);
    }
    private Path fileForUser(String username) {
        String safeName = username.replaceAll("[^a-zA-Z0-9_-]", "_");
        return storageDir.resolve(safeName + ".dat");
    }
    public void savePlan(UserBudgetPlan plan) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(fileForUser(plan.getUsername()).toFile()))) {
            out.writeObject(plan);
        }
    }
    public UserBudgetPlan loadPlan(String username) throws IOException, ClassNotFoundException {
        Path path = fileForUser(username);
        if (!Files.exists(path)) {
            return new UserBudgetPlan(username, 0.0);
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path.toFile()))) {
            return (UserBudgetPlan) in.readObject();
        }
    }
}
