# Distributed Systems Practicals - Comprehensive Study Guide

This document is a comprehensive guide for all Distributed Systems (DS) assignments. For each assignment, you will find an explanation of how it works, the role of each file, the important functions used, and common Viva Q&A.

---

## Assignment 1: Java RMI (Remote Method Invocation)
**How it Works:** 
RMI allows a Java program (client) to invoke methods on an object residing in another Java Virtual Machine (server) across a network. It uses a registry (a phonebook) to look up remote objects.
**Role of Files:**
* `AddServerIntf.java`: The Remote Interface. Acts as a contract declaring which methods can be invoked remotely (e.g., `add()`).
* `AddServerImpl.java`: The Implementation. Contains the actual logic (`return d1 + d2`) and extends `UnicastRemoteObject` to export itself to the network.
* `AddServer.java`: The Server application. It creates the implementation object and registers it in the `rmiregistry` with a specific name.
* `AddClient.java`: The Client application. Looks up the remote object in the registry and calls its methods.
**Important Functions:**
* `Naming.rebind(name, object)`: Used by the server to register the object in the registry.
* `Naming.lookup(url)`: Used by the client to fetch the remote object reference (stub).
* `UnicastRemoteObject`: A superclass that automatically exports the remote object to accept network calls.
**Q&A:**
* **Q:** What is a Stub and Skeleton? 
  **A:** A stub is a client-side proxy representing the remote object. A skeleton is the server-side helper that receives calls from the stub and passes them to the actual object.
* **Q:** What is `rmiregistry`? 
  **A:** It is a naming service that maps names to remote object references.

---

## Assignment 2: CORBA (Common Object Request Broker Architecture)
**How it Works:** 
CORBA is a standard that enables software components written in *different* languages and running on *different* computers to work together. It uses an Object Request Broker (ORB) as the middleware.
**Role of Files:**
* `ReverseModule.idl`: Interface Definition Language (IDL) file. Describes the interface independent of any programming language.
* `ReverseServer.java`: Initializes the ORB, creates the servant (implementation) object, and registers it with the Naming Context.
* `ReverseClient.java`: Initializes the ORB, looks up the servant in the Naming Context, and invokes the remote method.
* `ReverseImpl.java`: The actual implementation of the methods defined in the IDL.
**Important Functions:**
* `ORB.init()`: Initializes the Object Request Broker.
* `rootpoa.activate_object(servant)`: Activates the servant object in the Portable Object Adapter (POA).
* `ncRef.resolve_str(name)`: Client-side lookup to find the object in the naming service (`orbd`).
**Q&A:**
* **Q:** What is IDL? 
  **A:** Interface Definition Language. It is a language-agnostic way to define the interface of a distributed object.
* **Q:** What is ORB? 
  **A:** The middleware that establishes the client-server relationships between objects, routing requests and responses.

---

## Assignment 3: MPI (Message Passing Interface) - Array Sum
**How it Works:** 
Uses MPJ Express to parallelize the addition of a large array of numbers. The master process divides (scatters) the array among multiple worker processes. Each worker computes its partial sum and sends it back (gathers) to the master, which calculates the final sum.
**Role of Files:**
* `ArrSum.java`: Contains both master and slave logic, differentiated by the processor's "Rank".
**Important Functions:**
* `MPI.Init(args)`: Initializes the MPI execution environment.
* `MPI.COMM_WORLD.Rank()`: Returns the ID (rank) of the current processor (0 is usually master).
* `MPI.COMM_WORLD.Size()`: Returns the total number of processors.
* `MPI.COMM_WORLD.Scatter()`: Splits an array and sends chunks to different processors.
* `MPI.COMM_WORLD.Gather()`: Collects elements from all processors back into a single array on the master.
**Q&A:**
* **Q:** Why use MPI over threads? 
  **A:** Threads run on a single machine (shared memory), while MPI can distribute work across multiple physical computers in a cluster (distributed memory).

---

## Assignment 4: Berkeley Algorithm (Clock Synchronization)
**How it Works:** 
A time server (master) periodically queries all clients (slaves) for their local times. It computes an average time (including its own) and tells each client how much to adjust their clocks to stay synchronized.
**Role of Files:**
* `server.py`: Acts as the time daemon. Collects times, calculates the average, and sends adjustments.
* `client.py`: Represents a node. Sends its time to the server and adjusts its clock when instructed.
**Important Functions:**
* `socket.socket()`: Creates a network connection.
* Python threading / loop functions: Used to poll multiple clients concurrently.
**Q&A:**
* **Q:** Why not just have the server broadcast its exact time? 
  **A:** Network latency would make the broadcasted time inaccurate by the time it reaches the client. Berkeley averages times to account for network delays and faulty clocks.

---

## Assignment 5: Token Ring (Mutual Exclusion)
**How it Works:** 
A logical ring of processes is formed. A special message called a "Token" circulates around the ring. A process can only enter its Critical Section (e.g., writing to a shared file) if it possesses the token. Once done, it passes the token to its neighbor.
**Role of Files:**
* `Tring.java`: Simulates the ring and the passing of the token using standard loops and arrays.
**Important Functions:**
* Conditional logic checking if `token == current_process_id` before allowing critical section execution.
**Q&A:**
* **Q:** What is Mutual Exclusion? 
  **A:** Ensuring that no two processes can access a shared resource (critical section) at the exact same time.
* **Q:** What happens if the token is lost? 
  **A:** The system deadlocks. A mechanism is needed to detect a lost token and regenerate it.

---

## Assignment 6: Leader Election (Bully & Ring)
**How it Works:** 
In distributed systems, a "coordinator" or "leader" is often needed. 
* **Bully Algorithm:** The process with the highest ID bullies its way into leadership. If a node detects the leader is dead, it sends an "ELECTION" message to all nodes with *higher* IDs. If no one responds, it declares itself the leader.
* **Ring Algorithm:** Processes are arranged in a ring. If the leader dies, a process sends an "ELECTION" message around the ring, appending its own ID. When the message completes the circle, the process with the highest ID in the list becomes the new leader.
**Role of Files:**
* `Bully.java`: Simulates the Bully election process.
* `Ring.java`: Simulates the Ring election process.
**Important Functions:**
* Array logic to simulate pinging nodes, simulating crashes (setting state to inactive/down), and broadcasting `COORDINATOR` messages.
**Q&A:**
* **Q:** When do we need Leader Election? 
  **A:** When the central coordinator of a distributed system crashes, a new one must be chosen autonomously to keep the system running.

---

## Assignment 7: Web Services
**How it Works:** 
A server exposes a service over HTTP (like a Calculator). The client sends an HTTP request (usually SOAP/XML or REST/JSON) with parameters. The server processes it and returns an HTTP response.
**Role of Files:**
* Usually involves Netbeans generated files containing a class annotated with `@WebService`.
**Important Functions:**
* `@WebService`: Annotation that marks a Java class as a Web Service.
* `@WebMethod`: Annotation that exposes a specific method to the network.
**Q&A:**
* **Q:** Difference between Web Services and RMI? 
  **A:** RMI is strictly Java-to-Java. Web Services are platform/language independent (a Python client can consume a Java Web Service via HTTP).

---

## Extra Assignment: Java Sockets
**How it Works:** 
The most fundamental level of network communication. A Server binds to a specific Port on its IP and listens. A Client opens a connection to that IP and Port. They exchange byte streams.
**Role of Files:**
* `Server.java`: Binds to a port and waits for connections.
* `Client.java`: Connects to the server's port.
**Important Functions:**
* `ServerSocket(port)`: Opens a port for listening on the server.
* `Socket(ip, port)`: Connects to a server from the client.
* `DataInputStream` / `DataOutputStream`: Used to read and write strings/bytes over the network connection.
**Q&A:**
* **Q:** Difference between TCP and UDP sockets? 
  **A:** TCP is connection-oriented and guarantees delivery (reliable). UDP is connectionless, fast, but doesn't guarantee delivery (unreliable).
