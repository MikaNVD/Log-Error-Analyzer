## Automated Log Error Analyzer (Java)

This little console app pretends to be your “on-call brain” when you’re staring at a wall of server logs. It reads a fake log file, grabs all the errors, and tells you how many of each type it found.

### What’s in here

- `server-log.txt` – Fake server log with around 100 lines of mixed `INFO`, `WARNING`, and `ERROR` messages.
- `AutomatedLogErrorAnalyzer.java` – Java program that reads the log and summarizes the errors.

### What the program does

- Reads `server-log.txt` line by line using standard Java file I/O.
- Looks for lines that contain `[ERROR]`.
- Pulls out a short label for the problem (for example, `Database Timeout` or `Authentication Failure`).
- Counts how many times each error type shows up.
- Prints a summary, for example:

```text
Found 5 Errors. 3 Database Timeouts, 2 Authentication Failures.
```

With the sample `server-log.txt` in this folder, you should see **3 `Database Timeout` errors** and **2 `Authentication Failure` errors** (5 total).

### How to run it on Windows

1. Open a command prompt in this folder:
   - Press `Win + R`, type `cmd`, press Enter.
   - Then run:
     ```bat
     cd /d "C:\Users\mikas\Downloads\Error Log"
     ```

2. Compile the Java file:
   ```bat
   javac AutomatedLogErrorAnalyzer.java
   ```

3. Run the analyzer (it will use `server-log.txt` in the current folder by default):
   ```bat
   java AutomatedLogErrorAnalyzer
   ```

4. (Optional) Point it at a different log file:
   ```bat
   java AutomatedLogErrorAnalyzer path\to\some-other-log.txt
   ```

