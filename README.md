# data-structures-java
Java application for the management of a morgue. The application is supposed to showcase common data structures and their applications. This project was originally made in Spanish for my data structures course, so I had to translate all the files before uploading, so pardon any issues or confusions caused by the translation.

# Data Structures
In this project the following data structures where used:
**1. Binary Search Tree:** Built from Node objects anchored at static Node root. In this project it stores employee records sorted by id, with smaller IDs going to the left of the tree and larger IDs going to the right of the tree. You can insert new employees, search them by ID, delete them by ID, and print them sorted by ID using and in-order traversal.
**2. Priority Queue:** Using Java's PriorityQueue<Autopsy> backed by a binary min-heap, paired with an Autopsy class implementing Comparable<Autopsy>. In this project it organizes urgent autopsies so the earliest LocalDateTime deadline always has highest priority.
**3. Hash Table:** Using a HashMap<String, String> mapping report IDs (keys) to report titles/causes (values). This hashmap provides a fast key-based lookup. You can add and remove reports by ID.

# Other Concepts
Another concept utilized in this project was recursion, specifically in RecursiveDC.java, a recursive divide-and-conquer pattern to count nodes in the left and right sub-trees and then divides total task hours evenly across the total employee count.
