------JAVA------
@REM 1) the difference of == and equals.
@REM == compares memory addresses for Objects, values or primitives
@REM .equals() compares logical equality
@REM String s1 = new String("hi"); String s2 = new String("hi")
@REM s1 == s2 // false
@REM "hi" == "hi" // true
@REM always use .equals() for Strings

@REM 2) whats the contract between equals() and hashCode()?
@REM Two objects are equal via equals() have to return the same hashCode()
@REM The reverse is not required

3) ArrayList vs LinkedList?
ArrayList is backed by a dynamic array - o(1) random access, O(n) insertion in the middle
LinkedList O(n) random access, O(1) insertion in you have node reference

4) HashMap vs LinkedHashMap vs TreeMap?
HashMap- no order, O(1) average get/put.
LinkedHashMap - maintains insertion order, still o(1)
TreeMap - keys sorted by natural order or comparator, O(log n)

@REM 5) checked and unchecked Exceptions?
@REM checked extend Exception but not RuntimeException, must be declared of caught ex. IOException, SQLException
@REM unchecked extend RuntimeException ex NullPointerException, IllegalArgumentException
@REM errors extend Error and should not be caught
@REM """
@REM     Throwable
@REM ├── Error              (unchecked — don't catch)
@REM │   ├── OutOfMemoryError
@REM │   └── StackOverflowError
@REM └── Exception          (checked by default)
@REM     ├── IOException        ← checked
@REM     ├── SQLException       ← checked
@REM     └── RuntimeException   (unchecked)
@REM         ├── NullPointerException
@REM         ├── IllegalArgumentException
@REM         ├── ClassCastException
@REM         └── IndexOutOfBoundsException
@REM     """


@REM 6) Abstract class vs interface?
@REM Abstract class - have state, constractors, mixed concrete/ abstract methods, single inheritance.
@REM interface -no instance state, only static final contstants, multiple inheritance, default and static methods, private methods
@REM Use Interface for capability abstract for shared partial implementation;

@REM 7) What does final do on a class, method, variable?
@REM final class cannot by subclassed (String)
@REM final method cannot be overridden
@REM final variable must be assigned once
@REM final reference doesnt make the Object immutable, the reference can't be reassigned, but the object internals can still mutate

@REM 8) Override vs Overload?
@REM @Override same signature in subclass, runtime polymorphism, marked with it.
@REM @Overload same name, different parameters, compile time resolution. Return type alone doesnt make an overload.

@REM 9) Autoboxing?
@REM Auto-conversion between primitives and wrappers int-Integer
@REM trap:
@REM Integer a = 127;
@REM Integer b = 127;
@REM a == b //true because it's cached
@REM Integer a = 128;
@REM Integer b = 128;
@REM a == b // false because new Objects
@REM Always use .equals

@REM 10) String, StringBuilder, StringBuffer?
@REM String is immutable,
@REM StringBuilder is mutable, not thread safe, faster
@REM StringBuffer is mutable synchronized, slower
@REM For loops use StringBuilder

11) PECS, when to use <? extends T> vs <? super T>?
Producer Extends Consumer Super. 
List<? extends T> you read Number out (Producer)
List<? super T> you writer Integer in (Consumer)

@REM 12) Static keyword?
@REM Belongs to the class not the instance. 
@REM Static methods can't access instance state directly. 
@REM Static fields shared across all instances.
@REM Static blocs run once at class loading
@REM like Math.max()- max is static, dont need no Math math = new Math()

13) Pillars of OOP?
-Encapsulation: Bundling data (fields) and the methods that operate on it inside a class, 
where hiding internal state behind a controller interface (private fields, getters an setters)
-Inheritance: A class acquires fields and methods from a parent class via extends. 
Models an "is-a" relationship Dog is-an Animal
-Classes have singe inheritance (one parent only) but multiple for interfaces (a class can implement many)
-Polymorphism: the same method call behaves differently depending on the actual object type
-Abstraction: Exposing only essential features and hiding implementation complexity. 
Achieved through abstract classes and interfaces
-Encapsulation>> hides state, expose behavior
-Inheritance>> child class acquires from parent
-Polymorphism>> same call different behavior based on actual type
-Abstraction>> hide implementation, expose contract

@REM 14) Design principles, SOLID?
@REM Single Responsibility - one class, one reason to change
@REM Open/ Close - open for extension, closed for modification
@REM Liskov Substitution - subclasses must be usable wherever the parent is expected
@REM Interface Segregation - many small interfaces beat one fat one
@REM Dependency Inversion - depend on abstractions, not concretions (this is what DI in Spring is built on)

15) What's the difference between interface and abstract calss- when do you pick which
-Abstract class when you have shared state of partial implementation across related classes (AbstractList provides skeleton logic for list types).
-Interface when you are defining a capability that unrelated classes might have (Comparable, Serializable, Runnable). 
Modern Java blurs the line - interfaces have default and static methods since Java 8, private since Java 9 but interfaces still can't hold instance state

16) Difference between throw and throws?
-Throw is a statement that actually throws an exception: throw new IllegalArgumentException("bad input"); 
-Throws is a method declaration clause saying that method might throw a checked exception: public void readFile() throws IOException
One is action, the other is declaration

17) What does try-with-resource do?
Auto-closes resources implementing AutoClosable and the end of the block, even if exception is thrown. Replaces verbose try/finally
"""
    try(FileReader r = new FileReader("data.txt")){
      //use r
    } catch (IOException e) {
      // handle
    }
      // r.close() called automatically 
    "";

18) Whats a ConcurrentModificationException?
Throws when modify a collection while iterating it with non-concurrent iterator
for (String s : list){
  if (s.equals("x")) list.remove(s)
}
Fix: use Iterator.remove(), or removeIf(), or iterate over a copy, or use CopyOnWriteArrayList for thread-safety

19) HashMap vs HashTable vs ConcurrentHashMap?
-HashMap- not thread-safe, allows null keys and values, fastest single-threaded
-HashTable- synchronized, legacy, slow, no nulls, Dont use it
-ConcurrentHashMap, thread safe with fine-grained locking(segment/bucket level), no nulls, right for concurrent code.

20) What does volatile do? 
Ensures all threads see the latest value of a variable directly from main memory not from a thread-local cache.
Doesnt make compound operations atomic count++ is still a race condition even on a volatile field. 
For atomicity use AtomicInteger or synchronization.

21) What s the difference between synchronized and synchronized block?
-Synchronized method locks the entire method on this (or the class static methods).
-Synchronized(obj){...} locks only the block on the specific object. finer-grained ofter better performance.

22) What is Optional for?
A wrapper expressing "value might be absent" without using null.
Forces callers to consciously handle the empty case.
Optional<User> user = repo.findId(id);
    user.ifPresent(u -> System.out.println(user.getName()));
    String name = user.map(User::getName).orElse("Unknown");
Don t use Optional for fields or method parameters, only for return types where absence is meaningful

23) Whats the difference between Comparable and Comparator?
- Comparable<T> implemented by the class itself, defines its "natural ordering" via compareTo.
- Comparator<T> is an external strategy object, defines an alternative ordering via compare. Use when you want 
multiple sort orders of you can't modify the class
  list.sort(Comparator.comparing(User::getAge).reversed())

24) Stream API map vs flatMap?
- map transforms each element 1:1. Stream<String> -> Stream<Integer>
- flatMap transforms each element into stream, then flattens. Use when each element produces multiple values
  List<List<Integer>> nested = ...;
  nested.stream().flatMap(List::stream).collect(Collectors.toList());

25) What s the difference between Stream.filter and Stream.findFirst?
- filter is intermediate, lazy, returns a Stream.
- findFirst is terminal returns Optional<T>.
Streams chain intermediate ops then trigger with a terminal op.

26) Why String is immutable?
Security (used in class loaders, network connections), thread-safety (no synchronization needed),
hash code caching (computed once, since the value never changed- critical for HashMap performance) and string pool reuse.

27) What's "this" refer to?
The current object instance. Inside a constructor can also call another constructor: this(args). Static methods don't have this.

28) What's the difference between instanceof and getClass()?
-instanceof returns true for the type and all it's supertypes 
- dog instanceof Animal // true
getClass() returns the exact runtime class =dog.getClass() == Animal.class is false.
For equals() implementations, getClass() is stricter and usually safer

29) What's a functional interface?
An interface with exactly one abstract method. Can have default and static methods.
The @FunctionalInterface annotation enforces this.
Examples: Runnable, Callable, Function<T,R>,Predicate<T>, Consumer<T>,Supplier<T>. They are targets of lambda expressions.
  Predicate<String> isEmpty = s -> s.isEmpty()
  Function<String, Integer> length = String::length;

30) Lambda vs method reference?
A method reference is shorthand for a lambda that just calls a method.
  list.forEach(s -> System.out.println(s));
  list.forEach(System.out::println);

------ SPRING & SPRING BOOT------
1) @Component vs @Service vs @Repository vs @Controller?
All are stereotype annotations registering beans in the application context.
@Component is generic
@Service is semantic
@Repository adds persistence exception translation
@Controller registers as a web Controller
@RequestMapping methods and registers them with DispatcherServlet's handler mapping, @Component doesn't get this registration

2) @Controller vs @RestController? 
RestController = Controller + ResponseBody. it values are serialized directly to the response body 
(usually JSON via Jackson library) instead of resolve via names

3) What s DI and how Spring does it?
DI = an object receives it s dependencies from outside rather than constructing them itself. Spring IoC container builds the dependency 
graph at startup. 
Three injection types:
-constructor(preferred immutable, makes required deps explicit, testable without Spring)
-setter,
field (@Autowired on a field) hides dependencies and breaks immutability

4) What s @Autowired?
Tells SPring to resolve and inject a matching Bean. On a constructor, it s optional
since Spring 4.3 if there is only one constructor. By default, fails if no bean is found - use required = false to allow null

5) What s Spring bean default scope?
Singleton - one instance per Spring container.
Other scopes:
-prototype (new instance per request)
-request
-session
-application (web-aware scopes)

6) What s the role of DispatcherServlet? 
The front controller. Every Http request hits it first. It consults handler mappings to find the right @Controller method,
invokes it, runs it through view resolvers or message converters and writes the response.

7) @RequestMapping vs shortcut annotations?
@RequestMapping(method RequestMethod.Get, path = "/users") is equivalent @GetMapping("/users")

8) @PathVariable vs @RequestParam?
PathVariable extracts from URI template /users/{id} -> @PathVariable Long id
@RequestParam extracts query String, or form parameter /users?id=42 -> @PathParam Long id

9) @RequestBody vs ResponseBody?
@RequestBody -> deserialized request body (JSON) into a method parameter
@ResponseBody -> serialized return value into the response body.
Both rely on HttpMessageConverter

10) What does @SpringBootApplication do?
Combines 
@Configuration (defines beans) 
@EnableAutoConfiguration (Spring Boot auto-configuration magic - looks at the classpath and configures beans)
@ComponentScan (scans the current package and subpackages for components)

11) What is auto-configuration?
Spring boot inspects the classpath, existing beans, and properties and auto-creates beans you d otherwise write by hand.
See h2 on classpath -> auo-configures a DataSource. You can opt our with exclude on @SpringBootApplication.

12) @Entity, @Id, GeneratedValue?
@Entity -> marks a class as a JPA entity(mapped to a table)
@Id -> marks the primary key field
@GeneratedValue -> strategy for generating the ID (identity, sequence, auto, table)

13) JPA relationship annotations? 
@OneToOne
@OneToMany 
@ManyToOne,
ManyToMany
mappedBy goes on the inverse side (the side that doesn't own the foreign key)
Cascade types: PERSIST, MERGE,REMOVE,All.

14) What's a JpaRepository?
Spring Data interface giving you CRUD and pagination for free. 
You declare interface UserRepository extends JpaRepository<User, Long> and Spring generates the implementation at runtime. 
Method names like findEmailAndStatus are parsed into queries.

15) What is @Transactional? 
Wraps the method in a database transaction. If a runtime exception is thrown, transaction rolls back by default
(checked exceptions don't trigger rollback unless configured). Has propagation modes (REQUIRES is default - join existing tx or create new)

16) N +1 problem?
You fetch a list of entities, then trigger one extra query per entity to load it's lazy association -> N + 1 queries total.
Fix JOIN FETCH in JPQL or an @EntityGraph

17) What's the difference between @Configuration and @Component?
Both register beans, but @Configuration is intended for classes with @Bean -annotated methods. 
Spring proxies @Configuration classes so @Bean method calls within them return the same singleton instance.
With @Component, calling one @Bean method from another creates a new instance each time. 
Use @Configuration for bean definitions, @Component for actual beans

18) What does @Bean do and how is it different from @Component?
@Component is class-level. Spring scans for it and instantiates the class.
@Bean is method level. You write the method that returns the instance, giving you full control over construction.
Use @Bean for third party classes you can't annotate, or when construction needs custom logic.
  @Configuration
  class AppConfig{
    @Bean
    public RestTemplate restTemplate(){
      return new RestTemplate();
    }
  }

19) What's the difference between @Qualifier and @Primary?
When multiple beans of the same type exist, Spring doesnt know which to inject. 
@Primary marks one as the default
@Qualifier("name") lets the injection point pick a specific one by name.
@Qualifier wins over @Primary if both are present.

20) What us a @RestControllerAdvice/ @ControllerAdvice?
A class that applies cross-cutting logic to all controllers, most commonly global exception handling
  @RestControllerAdvice
  public class GlobalExceptionHandler {
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handle(EntityNotFoundException e){
      return ResponseEntity,status(404).body(e.getMessage())
    }
  }

21) What is @Valid for?
Triggers Bean Validation on a method parameter, typically a @RequestBody.
The DTO uses constraints like @NotNull, @Size, @Email. If validation fails, 
Spring throws MethodArgumentNotValidException(handle it in @ControllerAdvice)
  @PostMapping("/users")
  public User create(@Valid @RequestBody UserDto dto) {...}

22) What's the difference between application.properties and application.yml?
Different syntax, same purpose. Properties use flat dotted keys; YAML uses nested indentation. 
YAML is cleaner for grouped config, properties are simpler
Both support profiles via application-dev.yml/ application-prod.yml

23) What are Spring profiles?
A way to load different configuration per environment.
Activate with spring.profiles.active=dev. Beans annotated with @Profile("dev") only load in that profile.
Use cases: separate DB configs, mock services in test, real services in prod.

24) What does @Value do? 
Injects a value from properties into a field or parameter
  @Value(${app.api-key})
  private String apiKey;
Better practice for grouped properties: @ConfigurationProperties(prefix = "app")
on a class with matching fields, type-safe autocompleted in IDE, validated.

25) What is CommandLineRunner/ApplicationRunner?
A bean that runs once after the application context is fully initialized. 
Useful for seeding data, running startup checks. Implement run(String... args) and Spring calls it.

26) What is the lifecycle of a Spring bean?
1- Instantiation (constructor call)
2- Property population (dependencies injected)
3- @PostConstruct callback
4- Custom init-method if configured
5- Bean ready for use
6- @PreDestroy callback on shutdown
7- Custom destroy-method if configured

27) What's the difference between JpaRepository, CrudRepository, and PagingAndSortingRepository?
- CrudRepository: basic CRUD save findById, findAll, delete.
- PagingSortingRepository extends CrudRepository, adds pagination and sorting.
- Jpa extends PagingAndSortingRepository, adds JPA-specific bath operations like flush(), saveAndFlush(), deleteInBatch().
In practice just use JpaRepository.

28) What's the difference between findById and getReferenceById (formerly getOne)?
- findById hits the DB, returns Optional<T>/ Use when you need the actual entity.
- getReferenceById returns lazy proxy without hitting the DB. Useful when you only need the entity to set as a foreign ket reference:
other.setCustomer(customerRepo.getReferenceById(id)) saves an unnecessary SELECT.

29) What's the difference between JPQL and native SQL in Spring Data?
- JPQL queries entities, not tables "SELECT u FROM User u WHERE u.email = :email". Database agnostic
- Native SQL queries the actual database @Query(value = "SELECT * FROM users", native query = true)
Use native when you need DB specific features (window functions vendor extensions).

30) What does @Modifying do?
Marks @Query as an update/delete (not a select). Required for no-SELECT custom queries
  @Modifying
  @Query("UPDATE User u SET u.active = false WHERE u lastLogin < :date")
  int deactivateInactiveUser(@Param("date") LocalDate date)

31) What's the difference between LAZY and EAGER fetching?
- Eager association loaded immediately with the parent
- Lazy loaded on first access(proxy returned initially)
Defaults @OneToOne and ManyToOne are EAGER, @OneToMane and @ManyToMany are LAZY for to-one when possible-
eager collection outside a transaction throws LazyInitializationException.

32) What's the LazyInitializationException? 
You loaded an entity inside a transaction, the transaction closed, then you tried to access a lazy association.
The Hibernate session is gone can't fetch it. Fixes: fetch eagerly when needed (JOIN FETCH),
use @EntityGraph, or keep the transaction open with @Transactional on the calling method.

33) What is a DTO and why do you need one? 
Data Transfer Object, a plain class shaped for the API separated from your entities.
Reasons hide internal fields, avoid serialization loops in bidirectional relationships, decouple your API contract 
from your DM schema (so a DB change doesn't break consumers), shape data for the consumer

34) What is CSRF and how does Spring Security handle it?
Cross-Site Request Forgery, an attacker tricks a logged-in user's browser into submitting a state-changing request to your site.
Spring Security enables CSRF protection by default for stateful (session based) app using a token. 
For stateless REST APIs with JWT/BEARER tokens, you typically disable CSRF, the token in the Authorization header
isn't auto-sent by browsers, so CSRF doesn't apply.

35) What is the actuator?
Spring Boot module exposing operational endpoints, actuator/health, actuator/metrics, actuator/info.
Used for monitoring, health checks (Kubernetes liveness/ readiness probes), and metrics scraping (Prometheus).
Lock it down in production Spring Security.

36) What's the difference between @RestController returning a DTO vs ResponseEntity<DTO>?
- Returning DTO directly: Spring serializes it with HTTP 200 and default header. 
- Returning ResponseEntity: full control over status code headers body. Use ResponseEntity when you need 201 Created with a Location header,
204 No Content, custom headers, or conditional responses.
  @GetMapping("{id}")
  public ResponseEntity<UserDto> get(@PathVariable Long id){
    return userService.find(id)
    .map(ResponseEntity::ok)
    .orElse(ResponseEntity.notFound().build())
  }

------SQL------
1) INNER vs LEFT vs RIGHT vs FULL JOIN?
INNER -> only matching rows from both tables
LEFT -> all rows from the left, matching from the right
RIGHT -> mirror of left
FULL OUTER -> all rows from both
CROSS Cartesian product

2) WHERE vs HAVING?
WHERE filters rows before grouping
HAVING filters after group by

3) Write a query: top 3 highest-paid employees per dept
SELECT department_id, name, salary
FROM (
  SELECT department_id, name, salary, 
    RANK() OVER (PARTITION BY department_id ORDER BY salary DESC) AS rnk
  FROM employees
) t
WHERE rnk <=3;

4) Find duplicates in a table
SELECT email, COUNT(*)
FROM users
GROUP BY email
HAVING COUNT(*) > 1;

5)Second-Highest Salary?
SELECT MAN(SALARY) FROM employees
WHERE salary < (SELECT MAX(salary) FROM employees)

6) UNION vs UNION ALL?
Both stack result sets vertically. 
UNION removes duplicates (and it is slower)
UNION ALL keeps everything. 
Use UNION ALL unless you need deduplicate

7) Primary keys vs unique key?
Primary key - uniquely identifies a row, NOT NULL, one per table
Unique key - enforces uniqueness, allows NUL (typically one NULL, but vendor dependant), multiple per table.

8) What's an index? When does it hurt? 
B-tree (usually) data structure that speeds up reeds on indexed columns. 
Cost: slows down INSERT/ UPDATE/ DELETE (the index ha to be maintained), takes disk space.
Don't index columns in WHERE , JOIN, ORDER BY

9) DELETE vs TRUNCATE vs DROP?
DELETE -> removes rows can have WHERE, logged, can be rolled back, fires triggers.
TRUNCATE -> removes all rows, no WHERE, faster, usually cant be rolled back, resets identity in some DBs.
DROP -> removes table itself

10) NULL behavior trap.
NULL = NULL is NULL (not true). Use IS NULL/ IS NOT NULL.
COUNT(*) counts all rows; COUNT(column_name) ignores NULLs. 
WHERE x != 'food' excludes NULL

11) Order of execution of a SELECT?
Written: SELECT -> FROM -> WHERE -> GROUP BY -> HAVING -> ORDER BY -> LIMIT
Executed: FROM -> WHERE -> GROUP BY -> HAVING -> SELECT -> ORDER BY -> LIMIT
That's why you can't reference SELECT alias in WHERE but can in ORDER BY

12) What is normalization briefly?
Organizing tables to reduce redundancy. 
1NF - atomic columns. 
2NF - no partial dependencies on composite keys. 
3NF - no transitive dependencies.
In practice, aim for 3NF and denormalize for performance when measured.

13) INNER JOIN vs subquery - which is faster?
Modern query optimizers usually produce the same plan for an IN subquery and an equivalent JOIN. 
Correlated subqueries (referencing the outer query) can be slow because they may execute per outer row. Prefer JOIN for clarity

14) GROUP BY with aggregates
Write a query: count orders per customer where the customer has more than 5 orders
SELECT customer_id COUNT(*) as order_count
FROM orders
GROUP BY customer_id
HAVING COUNT(*) > 5;