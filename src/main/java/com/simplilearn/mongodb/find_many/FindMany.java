package com.simplilearn.mongodb.find_many;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;

import static com.mongodb.client.model.Filters.gte;
import static com.mongodb.client.model.Filters.exists;

public class FindMany {

	public static void main(String[] args) {
		
		String uri = "mongodb://localhost:27017";
		
		try(MongoClient client = MongoClients.create(uri)){  // Create a MongoClient instance
			
			MongoDatabase database = client.getDatabase("blog"); // Connect to the "blog" database
			
			MongoCollection<Document> collection = database.getCollection("posts"); // Get the "posts" collection
			
			
			try(MongoCursor<Document> cursor = collection.find().iterator()) { // Find all documents in the collection
			    while (cursor.hasNext()) { // Iterate through the documents
			        Document doc = cursor.next(); // Get the next document
			        System.out.println("Found Ducument:" + doc.toJson()); // Print each document in JSON format
			    }
			}
			
			try(MongoCursor<Document> cursor = collection.find(gte("likes", 15)).iterator()) { // Find all documents in the collection
			    while (cursor.hasNext()) { // Iterate through the documents
			        Document doc = cursor.next(); // Get the next document
			        System.out.println("Found Ducument:" + doc.toJson()); // Print each document in JSON format
			    }
			}
			
			try(MongoCursor<Document> cursor = collection.find(exists("hello")).iterator()) { // Find all documents in the collection
			    while (cursor.hasNext()) { // Iterate through the documents
			        Document doc = cursor.next(); // Get the next document
			        System.out.println("Found Ducument:" + doc.toJson()); // Print each document in JSON format
			    }
			}

		}
	}
}
