package com.example;

import com.azure.cosmos.CosmosClient;
import com.azure.cosmos.CosmosClientBuilder;
import com.azure.cosmos.CosmosContainer;
import com.azure.cosmos.CosmosDatabase;
import com.azure.cosmos.models.CosmosContainerProperties;

public class App {

    public static void main(String[] args) {

        String endpoint = "YOUR_ENDPOINT";
        String key = "YOUR_KEY";

        String databaseName = "myDatabase";
        String containerName = "myContainer";

        CosmosClient client = new CosmosClientBuilder()
                .endpoint(endpoint)
                .key(key)
                .gatewayMode()
                .buildClient();

        try {

            // Create Database
            client.createDatabaseIfNotExists(databaseName);

            CosmosDatabase database =
                    client.getDatabase(databaseName);

            System.out.println("Database created: " + database.getId());

            // Create Container
            CosmosContainerProperties properties =
                    new CosmosContainerProperties(containerName, "/id");

            database.createContainerIfNotExists(properties);

            CosmosContainer container =
                    database.getContainer(containerName);

            System.out.println("Container created: " + container.getId());

            // Create Item
            Product product = new Product(
                    "1",
                    "Sample Item",
                    "This is sample item in Cosmos DB"
            );

            container.createItem(product);

            System.out.println("Item inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            client.close();
        }
    }
}

class Product {

    private String id;
    private String name;
    private String description;

    public Product(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public String getId() {
        return id;
    }
}