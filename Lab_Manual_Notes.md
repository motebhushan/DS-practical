# LP-V (Distributed System) Lab Manual Notes
**Semester:** VIII | **Subject Code:** 414454 (SPPU 2019 Course)

Below are the summarized notes extracted directly from the official lab manual you uploaded. It includes the theoretical foundations, objectives, and Viva FAQs for each assignment.

*(Note: The assignment numbers in the lab manual differ slightly from your repository folders. In the manual, Socket Programming is Assignment 1, which shifts the rest down by one).*

---

## Assignment 1: Socket Programming (Extra in Repo)
**Objectives:** Study interprocess communication and learn client-server communication using sockets.
**Theory:** Sockets are endpoints of network communication. TCP (Transmission Control Protocol) provides reliable, connection-oriented communication, while UDP (User Datagram Protocol) provides connectionless, packet-based transmission.
**Outcomes:** Students develop applications using Java Sockets.
**Important Viva FAQs:**
- What is interprocess communication?
- Difference between TCP and UDP socket communication?
- What is a port? State the application of a port.

## Assignment 2: Remote Method Invocation (Assign1 in Repo)
**Objectives:** Understand multi-threaded client/server communication and develop an RMI application.
**Theory:** RMI allows an application on one JVM to invoke methods on another JVM. It uses **Stubs** (client-side proxies) and **Skeletons** (server-side gateways) to marshal and unmarshal parameters over the network. The RMI Registry acts as a bootstrap naming service.
**Outcomes:** Develop interprocess communication applications using JAVA RMI.
**Important Viva FAQs:**
- What is marshaling and unmarshalling?
- What is the role of the RMI registry? Why do we start it first?
- What is the difference between Exception and RemoteException?

## Assignment 3: CORBA (Assign2 in Repo)
**Objectives:** Understand CORBA architecture and develop a distributed application to demonstrate object brokering.
**Theory:** CORBA (Common Object Request Broker Architecture) allows applications written in different languages and on different OS to communicate. It uses IDL (Interface Definition Language) to define language-independent interfaces and an ORB (Object Request Broker) as middleware to route requests.
**Outcomes:** Students understand CORBA architecture and implement string/arithmetic object brokering.
**Important Viva FAQs:**
- What is ORB?
- What is an IDL interface?
- List the applications of CORBA and use cases of middleware.

## Assignment 4: Message Passing Interface - MPI (Assign3 in Repo)
**Objectives:** Introduce the fundamentals of MPI and write message-passing programs.
**Theory:** MPI is used for symmetric communication in parallel computing (distributing tasks among multiple processors). It uses communicators (`MPI_COMM_WORLD`), process ranks (IDs), and operations like `Scatter` (distributing data) and `Gather` (collecting results). MPJ Express is a Java library that brings MPI to Java.
**Outcomes:** Students design parallel algorithms using the MPI library.
**Important Viva FAQs:**
- Why use MPI over threads? (Threads use shared memory; MPI works across distributed memory/clusters).
- What is `MPI_ABORT` and `MPI_FINALIZE`?
- Explain MPI operations like Scatter and Gather.

## Assignment 5: Berkeley Algorithm / Clock Synchronization (Assign4 in Repo)
**Objectives:** Understand physical/logical clocks and implement the Berkeley synchronization algorithm.
**Theory:** Used when there is no accurate UTC server. A chosen master node pings slave nodes for their times, calculates the average difference (ignoring huge outliers), and tells each slave how much to adjust their clock to achieve synchronization.
**Outcomes:** Students implement the Berkeley algorithm.
**Important Viva FAQs:**
- What is the difference between a logical clock and a physical clock?
- Why is it necessary to synchronize clocks in distributed systems?
- How does the Berkeley algorithm handle network latency?

## Assignment 6: Token Ring Mutual Exclusion (Assign5 in Repo)
**Objectives:** Understand starvation, race conditions, and achieve mutual exclusion via token exchange.
**Theory:** Processes are arranged in a logical ring. A "token" is passed continuously around the ring. A process can only enter its Critical Section if it currently holds the token. Once done, it passes the token on.
**Outcomes:** Implement a token-ring mutual exclusion algorithm.
**Important Viva FAQs:**
- What are race conditions and deadlocks?
- What is Mutual Exclusion?
- What happens if the token gets lost in the ring?

## Assignment 7: Leader Election Algorithms (Assign6 in Repo)
**Objectives:** Enable decentralized leader selection in distributed systems handling failures.
**Theory:** 
- **Bully Algorithm:** The process with the highest ID bullies others. If a leader crashes, a node holds an election. The node with the biggest ID wins.
- **Ring Algorithm:** Processes form a ring. When the leader fails, an "ELECTION" message is sent around the ring accumulating IDs. The highest ID in the accumulated list becomes the new coordinator.
**Outcomes:** Students develop Bully and Ring algorithms for leader election.
**Important Viva FAQs:**
- Who is a process coordinator and what are its responsibilities?
- Why is it called the "Bully" algorithm?

## Assignment 8: Web Services (Assign7 in Repo)
**Objectives:** Understand the fundamentals of web services, architectures, and create a simple service.
**Theory:** A Web Service uses open protocols (XML/JSON/HTTP) to exchange data. The main types are SOAP (XML-based, uses WSDL) and REST (Architectural style, uses URIs). Major roles include Service Provider, Service Requestor, and Service Registry (UDDI).
**Outcomes:** Develop and consume a simple web service.
**Important Viva FAQs:**
- What is WSDL and UDDI?
- Differentiate between SOAP and REST?
- Explain the architecture of web services (Provider, Requestor, Registry).
