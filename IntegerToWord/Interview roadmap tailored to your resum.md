Interview roadmap tailored to your resume
Your resume positions you as a Java backend developer with about two years of experience, Spring Boot, REST APIs, JPA/Hibernate, MySQL, Docker, CI/CD, and production deployment experience. Your strongest interview themes are likely to be Java fundamentals, backend implementation choices, database design, and explaining your projects clearly.
Use this as an 8-week plan, studying about 2–3 hours a day, 5 days a week. Each day, spend roughly 60 minutes on DSA, 45 minutes on Java/Spring, and 30–45 minutes on project or design practice.
Weeks 1–2: Java and core DSA
Java topics
- OOP, interfaces, abstract classes, composition, and SOLID basics
- equals() and hashCode(), immutability, strings
- Collections: ArrayList, LinkedList, HashMap, HashSet, TreeMap
- Generics, exceptions, access modifiers
- Java 8+: lambdas, streams, Optional
- Time and space complexity
Practice questions
1. How does HashMap work? What happens when two keys have the same hash?
2. What is the contract between equals() and hashCode()?
3. When would you choose an interface over an abstract class?
4. What is the difference between checked and unchecked exceptions?
5. When should you use a stream, and when would a loop be clearer?
6. Find a pair of numbers that add up to a target.
7. Find the first non-repeating character in a string.
8. Check whether two strings are anagrams.
9. Remove duplicates from an array while preserving order.
10. Find the longest substring without repeating characters.
For each DSA problem, explain the straightforward approach first, then improve it. State complexity and test edge cases.
Weeks 3–4: DSA patterns and SQL
DSA topics
- Two pointers and sliding window
- Binary search
- Stack and queue
- Linked lists
- Trees and traversals
- Sorting and basic recursion
Practice questions
1. Merge two sorted arrays or linked lists.
2. Find the middle of a linked list and detect a cycle.
3. Validate balanced parentheses.
4. Find the next greater element.
5. Search in a rotated sorted array.
6. Find the lowest common ancestor in a binary tree.
7. Traverse a tree level by level.
8. Find the maximum depth of a binary tree.
9. Find the top K frequent elements.
10. Find the longest consecutive sequence.
SQL and data modeling
- Joins, grouping, subqueries, indexes, transactions
- Primary and foreign keys, unique constraints
- One-to-many and many-to-many relationships
- Query plans and avoiding unnecessary queries
Resume-specific SQL questions
1. How would you model vendors, products, customers, orders, and order items for WedBazar?
2. How would you prevent two users from booking the same doctor appointment slot?
3. What indexes would help filter products by vendor, category, and price?
4. How would you investigate a slow MySQL query?
5. What is the N+1 query problem in Hibernate, and how would you address it?
6. When should a database transaction cover multiple operations?
Weeks 5–6: Spring Boot and project deep dives
Spring and backend topics
- Dependency injection and Spring beans
- Controllers, services, repositories, DTOs
- Validation and global exception handling
- Spring Data JPA, entity relationships, lazy/eager loading
- REST conventions, status codes, pagination
- Authentication basics: JWT, token validation, authorization
- Testing basics and configuration profiles
Likely questions from your resume
1. Walk me through a request from the REST controller to the database in one of your services.
2. Why did you separate controller, service, and repository layers?
3. How do you validate request data and return useful error responses?
4. How do you handle database transactions in Spring?
5. What problems can lazy loading cause?
6. How do you prevent clients from submitting fields they should not control?
7. How would you implement pagination for a product listing?
8. How do you secure an API using JWT? What does the server validate?
9. You mention a 30% API response-time improvement. What was slow, what changed, and how did you measure it?
10. What production issue did you encounter, and how did you diagnose and fix it?
Project preparation
Prepare a 2-minute explanation for each project:
- QuickJal: service requests, authentication, entity relationships, mobile API workflow, deployment.
- WedBazar: vendor/product/order model, JWT, query performance, multi-vendor workflow.
- Doctor Appointment System: appointment conflict checks, entity mapping, validation, and status changes.
For each, be ready to explain: the problem, your contribution, architecture, one hard technical decision, one bug or tradeoff, and what you would improve next. Be precise about what you personally implemented.
Week 7: System design fundamentals
For your experience level, focus on practical backend design rather than advanced distributed-systems theory.
Core concepts
- API design and service boundaries
- Relational schema design
- Caching and when not to cache
- Pagination and filtering
- Authentication and authorization
- Logging, metrics, and error handling
- Background jobs and retries
- Docker, Nginx, CI/CD, and deployment basics
- Reliability: timeouts, idempotency, and database constraints
Practice designs
Design a doctor appointment service
Discuss:
- Patient, doctor, availability, and appointment tables
- API to search availability and book a slot
- Preventing double booking with a transaction and database constraint
- Appointment cancellation and status transitions
- Authentication and role-based access
- What to log and monitor
Design a multi-vendor marketplace
Discuss:
- Vendor, product, cart, order, and order-item schema
- Product search, filtering, and pagination
- Vendor access controls
- Order creation and payment state
- Avoiding duplicate orders when a request is retried
- Handling product availability changes
Design a service-request workflow like QuickJal
Discuss:
- Request lifecycle and status changes
- Customer and service-provider permissions
- Notifications and retries
- Audit history
- Search and filtering for operational dashboards
Use this answer structure: requirements → APIs → data model → main flow → failure cases → scaling and monitoring.
Week 8: Mock interviews and revision
- Do 3 timed DSA sessions each week: one easy and two medium problems.
- Do 2 Java/Spring question sessions, answering aloud without notes.
- Do 1 project deep dive and 1 system design session each week.
- Review mistakes and redo missed DSA problems after a few days.
- Prepare a concise introduction connecting your Java backend work, production delivery, and the role you want.
High-priority final checklist
Before interviewing, make sure you can:
- Explain HashMap, collections, exceptions, and Java streams clearly.
- Solve common array, string, hash-map, stack, binary-search, and tree problems.
- Describe your Spring request flow, JPA mappings, validation, and transaction handling.
- Explain the 30% performance improvement with concrete evidence.
- Design the marketplace and appointment workflows from your resume.
- Discuss Docker, Nginx, CI/CD, and a deployment issue you handled.
- Clearly distinguish your own contributions from team work.



Here’s a beginner-to-advanced question bank based on the skills listed in your resume. Work through it in order: answer each question aloud, then write code or draw a diagram when the question asks for one.
1. Java
Beginner
1. What are JDK, JRE, and JVM?
2. What are Java’s primitive types?
3. What is the difference between == and .equals()?
4. What are classes, objects, constructors, and methods?
5. What are static and final used for?
6. What is the difference between method overloading and overriding?
7. What are access modifiers?
8. What is the difference between an array and an ArrayList?
9. What is a String, and why is it immutable?
10. What are checked and unchecked exceptions?
Intermediate
1. Explain encapsulation, inheritance, polymorphism, and abstraction.
2. What is the difference between an interface and an abstract class?
3. Why should equals() and hashCode() be implemented consistently?
4. How does HashMap store and retrieve values?
5. What happens when two keys have the same hash code?
6. Compare ArrayList, LinkedList, HashSet, and TreeSet.
7. What are generics, and why are they useful?
8. What is the difference between throw and throws?
9. What are Java streams? Compare map() and filter().
10. When would you use Optional?
Advanced
1. Explain stack memory, heap memory, and garbage collection.
2. What makes an object immutable? How would you design an immutable class?
3. What are race conditions and thread safety?
4. Compare synchronized, volatile, and Lock.
5. What are ExecutorService, Callable, and Future?
6. What is the Java Memory Model?
7. How do ConcurrentHashMap and HashMap differ?
8. What are deadlock and starvation? How can they be avoided?
9. How do parallel streams work, and when can they hurt performance?
10. What causes memory leaks in Java even when garbage collection exists?
11. Data structures and algorithms
Use Java for all coding practice. For each problem, explain your approach, complexity, and edge cases.
Beginner
1. Reverse a string.
2. Check whether a string is a palindrome.
3. Find the largest and smallest values in an array.
4. Find the sum of an array.
5. Count the frequency of each character.
6. Remove duplicates from an array.
7. Find whether an array contains a target value.
8. Check whether two strings are anagrams.
9. Find the second-largest number.
10. Find the missing number from a sequence.
Intermediate
1. Two Sum.
2. Find the first non-repeating character.
3. Find the longest substring without repeating characters.
4. Merge two sorted arrays.
5. Move all zeroes to the end of an array.
6. Find the maximum subarray sum.
7. Validate balanced parentheses.
8. Find the next greater element.
9. Detect a cycle in a linked list.
10. Search in a rotated sorted array.
11. Find the top K frequent elements.
12. Perform level-order traversal of a binary tree.
Advanced
1. Find the median of two sorted arrays.
2. Find the longest increasing subsequence.
3. Find the lowest common ancestor in a binary tree.
4. Find the shortest path in a weighted graph.
5. Find strongly connected components in a graph.
6. Solve the word ladder problem.
7. Design an LRU cache.
8. Find the minimum window substring.
9. Find all possible combinations that sum to a target.
10. Explain how you would choose between a heap, balanced tree, hash map, or trie for a problem.
11. Spring Boot and REST APIs
Beginner
1. What is Spring Boot, and what does it simplify?
2. What is dependency injection?
3. What do @RestController, @Service, and @Repository do?
4. What is the purpose of @SpringBootApplication?
5. What is a REST API?
6. What are GET, POST, PUT, PATCH, and DELETE used for?
7. What are common HTTP status codes?
8. How do you read path variables and query parameters in Spring?
9. What is the purpose of a DTO?
10. How do you validate an incoming request?
Intermediate
1. Why separate controller, service, and repository layers?
2. How do you implement global exception handling?
3. How do you add pagination and sorting to an endpoint?
4. How do you configure different development and production settings?
5. What is the difference between authentication and authorization?
6. How does JWT authentication work in a Spring application?
7. How do you prevent clients from setting fields they should not control?
8. How would you version an API?
9. How would you document an API for other developers?
10. What should a consistent API error response contain?
Advanced
1. How would you protect an API from excessive requests?
2. How would you make a POST endpoint safe to retry?
3. How would you handle timeouts when calling another service?
4. How would you prevent one failing dependency from overwhelming your service?
5. How would you implement authorization by user role and resource ownership?
6. How would you trace one request across multiple services?
7. How would you roll out a breaking API change?
8. How would you make API behavior consistent across multiple services?
9. Hibernate, JPA, and databases
Beginner
1. What are JPA and Hibernate?
2. What is an entity?
3. What do @Entity, @Id, and @GeneratedValue mean?
4. What is the difference between a primary key and a foreign key?
5. What are one-to-one, one-to-many, and many-to-many relationships?
6. What is a repository?
7. What is CRUD?
8. What is a database transaction?
9. What is a database index?
10. What is normalization?
Intermediate
1. What are lazy and eager loading?
2. What is the N+1 query problem?
3. What do CascadeType and orphanRemoval do?
4. What is the difference between save() and saveAndFlush()?
5. What are ACID properties?
6. How do indexes improve reads, and what costs do they add?
7. How would you model vendors, products, orders, and order items?
8. How would you prevent two users from booking the same appointment slot?
9. How do you investigate a slow SQL query?
10. What are pessimistic and optimistic locking?
Advanced
1. Explain transaction isolation levels and common anomalies.
2. What is the difference between offset and keyset pagination?
3. How would you handle schema changes while deploying a new application version?
4. How do connection pools work, and what happens if the pool is exhausted?
5. How would you design an order workflow that updates several related records?
6. When would you denormalize a database?
7. How would you find and resolve database deadlocks?
8. How would you decide whether a query belongs in JPA or native SQL?
9. How would you partition or archive a rapidly growing table?
10. How would you keep search results fast as the product catalogue grows?
11. MySQL, PostgreSQL, MongoDB, and Redis
12. When would you choose a relational database over MongoDB?
13. What is the difference between SQL and NoSQL databases?
14. How do primary keys, foreign keys, and unique constraints protect data?
15. How do you use JOIN, GROUP BY, and HAVING?
16. What is an execution plan, and what would you inspect in one?
17. What is the difference between a clustered and non-clustered index?
18. When would Redis be useful in your application?
19. How do cache expiration and cache invalidation work?
20. How can stale cached data cause problems?
21. How would you prevent a cache stampede?
22. When would you use MongoDB for a feature in your projects?
23. How would you back up and restore production data?
24. Microservices and system design
Beginner
1. What is a microservice?
2. What is the difference between a monolith and microservices?
3. What does it mean for a service to own its data?
4. What is synchronous communication? What is asynchronous communication?
5. What is a load balancer?
6. What is caching?
7. What is horizontal scaling?
8. What is a health check?
9. What information should application logs contain?
10. What is a single point of failure?
Intermediate
1. Design a doctor appointment booking service.
2. Design a multi-vendor marketplace.
3. Design a service-request management platform like QuickJal.
4. How would you split responsibilities between services?
5. How would you prevent duplicate orders after a client retry?
6. How would you handle payment success when the callback arrives late?
7. How would you make a booking flow reliable?
8. How would you handle a slow or unavailable third-party API?
9. What metrics would you monitor after deployment?
10. How would you design pagination and filtering for a large product catalogue?
Advanced
1. What is eventual consistency?
2. What is the Saga pattern?
3. How can distributed systems handle retries without creating duplicate side effects?
4. What is a message queue, and when would you use one?
5. What are at-most-once, at-least-once, and exactly-once delivery?
6. How would you handle a service that is receiving more traffic than it can process?
7. How would you design for regional outages?
8. What is the tradeoff between consistency and availability during a network partition?
9. How would you deploy a database change without downtime?
10. How would you identify whether a performance bottleneck is in the app, database, network, or a dependency?
11. Maven, Git, CI/CD, Docker, Nginx, and VPS
12. What does Maven do? What is in a pom.xml?
13. What are Maven lifecycle phases such as compile, test, and package?
14. What is the difference between Git merge and rebase?
15. How do you resolve a merge conflict?
16. What steps should a CI pipeline run before deployment?
17. What is a Docker image? What is a container?
18. What is the purpose of a Dockerfile?
19. How do you pass configuration and secrets to a container safely?
20. What does Nginx do in front of an application?
21. How would you diagnose an application that works locally but fails on a VPS?
22. What happens when a deployment fails halfway through?
23. How would you roll back a bad release?
24. What logs and metrics would you check after deployment?
25. How would you make sure the correct application version is running?
26. Node.js, Express, React, and TypeScript
Your resume also lists full-stack experience, so expect basic questions even for a Java role.
1. What is the Node.js event loop?
2. What is middleware in Express?
3. How do you validate incoming Express requests?
4. How do you handle errors in an Express application?
5. What is the difference between var, let, and const?
6. What are promises and async/await?
7. What is the difference between JavaScript and TypeScript?
8. What are interfaces and types in TypeScript?
9. What are React props and state?
10. What are React hooks, and what does useEffect do?
11. How does a frontend safely store and send an authentication token?
12. How do you avoid unnecessary API calls or repeated rendering?
13. Authentication and third-party integrations
Your resume mentions JWT, OAuth, Firebase Auth, Razorpay, Stripe, AWS, and Cloudinary.
1. What information should and should not go in a JWT?
2. How does a server validate a JWT?
3. What is the difference between access and refresh tokens?
4. What is OAuth used for?
5. How should payment keys and API secrets be stored?
6. How do you verify that a payment webhook is authentic?
7. What should happen if a payment webhook is received twice?
8. How would you handle a payment that succeeds at the provider but times out in your application?
9. What is the difference between uploading a file to your server and using object storage?
10. How would you restrict file types and sizes for uploads?
11. Agile, communication, and project questions
12. How do you clarify an unclear requirement?
13. How do you break a feature into smaller tasks?
14. How do you estimate work when there are unknowns?
15. How do you handle a bug reported by a customer?
16. Tell me about a code review comment that changed your implementation.
17. Describe a disagreement about a technical decision and how it was resolved.
18. How do you report a delay to a stakeholder?
19. What did you personally build in QuickJal?
20. What was your specific role in WedBazar?
21. How did you measure the 30% API response-time improvement?
22. Describe a production problem you handled from diagnosis to release.
23. What would you improve in one of your projects if you had another month?
How to use this bank
Start with the beginner questions and mark each Ready, Needs practice, or Not learned. Prioritize Java, Spring Boot, JPA/SQL, DSA, and your project explanations for Java backend interviews. Then cover deployment and full-stack topics so you can answer questions about every technology listed on your resume.
For coding questions, practice in Java and explain your reasoning aloud. For system design, draw the API and database model before discussing scaling. For resume questions, use specific examples and metrics you can support.



