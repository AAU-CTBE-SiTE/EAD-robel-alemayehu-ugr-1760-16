package et.edu.aau.aiservice.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class AiQaService {

    private final ChatClient chatClient;
    private final JdbcTemplate jdbcTemplate;

    public AiQaService(ChatClient.Builder chatClientBuilder, JdbcTemplate jdbcTemplate) {
        this.chatClient = chatClientBuilder.build();
        this.jdbcTemplate = jdbcTemplate;
    }

    public String answerQuestion(String question) {
        String datasetContext = buildDatasetContext();

        String systemPrompt = """
                You are a helpful order and customer analytics assistant.
                Answer the user's question accurately using ONLY the database dataset provided below.
                When asked who orders what, state clearly e.g. "Customer 102 has ordered Samsung 29".
                When asked how many orders a customer has, count the exact number of order rows for that customer_id.
                If the information is not in the dataset, say so clearly.

                DATABASE DATASET:
                %s
                """.formatted(datasetContext);

        return chatClient.prompt()
                .system(systemPrompt)
                .user(question)
                .call()
                .content();
    }

    private String buildDatasetContext() {
        List<Map<String, Object>> orders = jdbcTemplate.queryForList(
                "SELECT id, customer_id, product_name, quantity, price FROM orders ORDER BY customer_id, id"
        );

        if (orders.isEmpty()) {
            return "No orders found in the database.";
        }

        String orderLines = orders.stream()
                .map(row -> String.format(
                        "- Order #%s: Customer %s ordered %s (quantity: %s, price: %s)",
                        row.get("id"),
                        row.get("customer_id"),
                        row.get("product_name"),
                        row.get("quantity"),
                        row.get("price")
                ))
                .collect(Collectors.joining("\n"));

        Map<Object, Long> countsByCustomer = orders.stream()
                .collect(Collectors.groupingBy(row -> row.get("customer_id"), Collectors.counting()));

        String summaryLines = countsByCustomer.entrySet().stream()
                .map(e -> String.format("- Customer %s: %d order(s)", e.getKey(), e.getValue()))
                .collect(Collectors.joining("\n"));

        return "Orders:\n" + orderLines + "\n\nOrder Counts Per Customer:\n" + summaryLines;
    }
}
