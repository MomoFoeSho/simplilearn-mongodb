package com.simplilearn.mongodb.update_one;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.UpdateOptions;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;



public class UpdateOne {
		
	public static void main(String[] args) {
	
		String uri = "mongodb://localhost:27017";
		
		try(MongoClient client = MongoClients.create(uri)){  // Create a MongoClient instance
			
			MongoDatabase database = client.getDatabase("blog"); // Connect to the "blog" database
			
			MongoCollection<Document> collection = database.getCollection("posts"); // Get the "posts" collection
			
			Document query = new Document("title", "My First Post 4"); // Create a query to find the document to update
			
			Bson update = Updates.combine(
					Updates.set("category", "Programming"), 
					Updates.addToSet("tags", "school"), 
					Updates.inc("likes", 5),
					Updates.currentTimestamp("date")); // Create an update operation
			
			UpdateOptions options = new UpdateOptions().upsert(true); // Create options for the update operation
			
			UpdateResult result = collection.updateOne(query, update, options); // Perform the update operation
			
			System.out.println("Matched Count: " + result.getMatchedCount()); // Print the number of matched documents
			System.out.println("Modified Count: " + result.getModifiedCount()); // Print the number of modified documents
			System.out.println("Upserted Id: " + result.getUpsertedId()); // Print the ID of the upserted document, if any
			
		}
	}

}
