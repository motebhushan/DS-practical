# Execution Commands for DS Practicals (Windows CMD)

This file contains the step-by-step commands to run each practical assignment. Depending on whether you are using **Java 8** or a newer version like **Java 17 / 21**, some commands differ or are unsupported.

For all assignments, start by opening your `cmd` and navigating to your project directory:
```cmd
cd "C:\Users\HP\Desktop\Ds Practical"
```

---

## Assignment 1: Java RMI
*Requires 4 separate `cmd` windows.*

**Window 1 (Compile):**
```cmd
cd Assign1
javac *.java
```
*(If you are using **Java 8**, you must also run `rmic AddServerImpl` here. If you are using **Java 17/21**, SKIP the `rmic` command as it was permanently removed.)*

**Window 2 (Start Registry):**
```cmd
cd Assign1
rmiregistry
```
**Window 3 (Start Server):**
```cmd
cd Assign1
java AddServer
```
**Window 4 (Run Client):**
```cmd
cd Assign1
java AddClient 127.0.0.1 5 8
```

---

## Assignment 2: CORBA
*Requires 3 separate `cmd` windows.* 
> [!WARNING]
> **Strictly Requires Java 8.** This will fail on Java 11/17/21 because CORBA was removed from modern Java.

**Window 1 (Compile & Naming Service):**
```cmd
cd Assign2
idlj -fall ReverseModule.idl
javac *.java ReverseModule/*.java
orbd -ORBInitialPort 1056
```
**Window 2 (Start Server):**
```cmd
cd Assign2
java ReverseServer -ORBInitialPort 1056
```
**Window 3 (Run Client):**
```cmd
cd Assign2
java ReverseClient -ORBInitialPort 1056 -ORBInitialHost localhost
```

---

## Assignment 3: MPI (Array Sum)
*Requires 1 `cmd` window. (Note: You must have MPJ Express extracted)*
> [!WARNING]
> **Highly Recommended to use Java 8.** MPJ Express struggles with the Java 9+ Module System.

Replace `C:\path\to\mpj` with your actual MPJ Express folder.
```cmd
cd Assign3
set MPJ_HOME=C:\path\to\mpj
set PATH=%MPJ_HOME%\bin;%PATH%
javac -cp "%MPJ_HOME%\lib\mpj.jar" ArrSum.java
mpjrun.bat -np 4 ArrSum
```

---

## Assignment 4: Berkeley Algorithm (Python)
*Requires 2 separate `cmd` windows. (Java version does not apply).*

**Window 1 (Start Server):**
```cmd
cd Assign4
python server.py
```
**Window 2 (Run Client):**
```cmd
cd Assign4
python client.py
```

---

## Assignment 5: Token Ring Mutual Exclusion
*Requires 1 `cmd` window.*
> [!TIP]
> **Works identically on both Java 8 and Java 17/21.**

```cmd
cd Assign5
javac Tring.java
java Tring
```

---

## Assignment 6: Leader Election (Bully & Ring)
*Requires 1 `cmd` window.*
> [!TIP]
> **Works identically on both Java 8 and Java 17/21.**

**To run the Bully Algorithm:**
```cmd
cd Assign6
javac Bully.java
java Bully
```
**To run the Ring Algorithm:**
```cmd
cd Assign6
javac Ring.java
java Ring
```

---

## Assignment 7: Web Services
Because this is a Java Enterprise/Web Service, it doesn't have standard command-line execution steps. 
> [!WARNING]
> **Strictly Requires Java 8.** Requires Glassfish 4.1.1 which crashes on Java 17/21. `javax.jws` was also removed from modern Java.

* Open Apache Netbeans.
* Open the `Assign7` project.
* Build the project.
* Right-click the project and select **Run** (This automatically starts Glassfish Server).

---

## Extra Assignment: Java Sockets
*Requires 2 separate `cmd` windows.*
> [!TIP]
> **Works identically on both Java 8 and Java 17/21.**

**Window 1 (Start Server):**
```cmd
cd Sockets
javac *.java
java Server
```
**Window 2 (Run Client):**
```cmd
cd Sockets
java Client
```
