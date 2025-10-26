package com.simplilearn.mongodb.find_one;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import static com.mongodb.client.model.Filters.eq;

public class FindOne {

	public static void main(String[] args) {
		
		
		String uri = "mongodb://localhost:27017";
		
		try(MongoClient client = MongoClients.create(uri)){  // Create a MongoClient instance
			
			MongoDatabase database = client.getDatabase("blog"); // Connect to the "blog" database
			
			MongoCollection<Document> collection = database.getCollection("posts"); // Get the "posts" collection
			
			Document doc = collection.find(eq("title", "My First Post 2")).first();
			
			if (doc != null) {
				System.out.println("Found Document: " + doc.toJson()); // Print the found document in JSON format
			} else {
				System.out.println("No document found with the specified title."); // Print a message if no document is found
			}
			
			ObjectId id = new ObjectId("689e912f714419a0d8ccd148");
			
			Document docById = collection.find(eq("_id", id)).first();
			
			if (docById != null) {
				System.out.println("Found Document: " + docById.toJson()); // Print the found document in JSON format
			} else {
				System.out.println("No document found with the specified ID.");
				
			}

		}

	}
}
