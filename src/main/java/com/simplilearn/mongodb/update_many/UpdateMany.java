package com.simplilearn.mongodb.update_many;

import java.util.Arrays;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.UpdateOptions;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;

public class UpdateMany {

	public static void main(String[] args) {
		
		String uri = "mongodb://localhost:27017";
		
		try(MongoClient client = MongoClients.create(uri)){  // Create a MongoClient instance
			
			MongoDatabase database = client.getDatabase("blog"); // Connect to the "blog" database
			
			MongoCollection<Document> collection = database.getCollection("posts"); // Get the "posts" collection
			
			//Match many: posts in technology or health category with likes less than 10
			
			Bson Filter = Filters.and(
					Filters.in("category", "Technology", "Health"), 
					Filters.lte("likes", 10)); // Create a filter to match documents
			
			Bson update = Updates.combine(
					Updates.set("status", "reviewed"),
					Updates.inc("likes", 2),
					Updates.addEachToSet("tags", Arrays.asList("update", "review")),
					Updates.currentTimestamp("date")); // Create an update operation
			
			UpdateOptions options = new UpdateOptions()
					.upsert(true)
					.bypassDocumentValidation(false); // Create options for the update operation
			
			UpdateResult result = collection.updateMany(Filter, update, options); // Perform the update operation
			
			// Print the results of the update operation
						
			System.out.println("Matched Count: " + result.getMatchedCount()); // Print the number of matched documents
			System.out.println("Modified Count: " + result.getModifiedCount()); // Print the number of modified documents
			System.out.println("Upserted Id: " + result.getUpsertedId()); // Print the ID of the upserted document, if any
			
		}

	}

}
