package com.simplilearn.mongodb.insert_many;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.InsertManyResult;

public class InsertMany {

	public static void main(String[] args) {
		String uri = "mongodb://localhost:27017";
		
		try(MongoClient client = MongoClients.create(uri)){  // Create a MongoClient instance
			
			MongoDatabase database = client.getDatabase("blog"); // Connect to the "blog" database
			
			MongoCollection<Document> collection = database.getCollection("posts"); // Get the "posts" collection
			
			List<Document> posts = Arrays.asList(
					new Document().append("title", "My Second Post")
					.append("content", "This is the content of my second post.")
					.append("author", "Jane Doe")
					.append("tags", Arrays.asList("mongodb", "java", "tutorial"))
					.append("likes", 20)
					.append("category", "Technology")
					.append("date", new Date()),
					
					new Document().append("title", "My Third Post")
					.append("content", "This is the content of my third post.")
					.append("author", "Alice Smith")
					.append("tags", Arrays.asList("mongodb", "java", "tutorial"))
					.append("likes", 15)
					.append("category", "Technology")
					.append("date", new Date()),
					
					new Document().append("title", "My Fourth Post")
					.append("content", "This is the content of my fourth post.")
					.append("author", "Bob Johnson")
					.append("tags", Arrays.asList("mongodb", "java", "tutorial"))
					.append("likes", 25)
					.append("category", "Technology")
					.append("date", new Date())
			);
			
					InsertManyResult result = collection.insertMany(posts); // Insert multiple documents into the collection

					System.out.println("Success!, Document Ids: " + result.getInsertedIds()); // Print the inserted document IDs
		}
	}
	
		

}
