package com.simplilearn.mongodb.insert_one;

import java.util.Arrays;
import java.util.Date;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.InsertOneResult;

public class InsertOne {
	
	public static void main(String[] args) {

		String uri = "mongodb://localhost:27017";
		
		try(MongoClient client = MongoClients.create(uri)){  // Create a MongoClient instance
			
			MongoDatabase database = client.getDatabase("blog"); // Connect to the "blog" database
			
			MongoCollection<Document> collection = database.getCollection("posts"); // Get the "posts" collection
			
            InsertOneResult result = collection.insertOne(new Document().append("title", "My First Post 5")
                    .append("content", "This is the content of my first post.")
                    .append("author", "John Ugh")
                    .append("tags", Arrays.asList("mongodb", "java", "tutorial"))
                    .append("likes", 10)
                    .append("category", "Technology")
                    .append("date", new Date())); // Insert a new document into the collection

            System.out.println("Success!, Document Id: " + result.getInsertedId()); // Print the inserted document ID
			
		}
	}
	
}
