Logger-Library - has been asked in Real Time Interview

#Initial Features

Supports multiple log levels (INFO, DEBUG, ERROR, etc.)
Encapsulates logs using a LogMessage model
Pluggable output mechanism using Sink abstraction
Configurable logging via LoggerConfig
Central logging interface via Logger
Writes logs to a single file destination
Log rotation based on file size
Automatic compression of rotated logs (.gz format)

#new additions

Multiple sinks (File-based logging)
Log based routing (e.g., INFO → info.log, ERROR → error.log)

## 🧠 Design Patterns Used

* **Strategy Pattern**
  The `Sink` interface allows interchangeable implementations (e.g., FileSink, ConsoleSink), enabling flexible logging behavior.

* **Singleton Pattern** *(if implemented)*
  Ensures a single instance of the `Logger` is used across the application for centralized logging.

* **Open/Closed Principle (OCP)**
  The system is open for extension but closed for modification — new sinks can be added without changing existing code.

* **Single Responsibility Principle (SRP)**
  Each class has a well-defined responsibility:

  * Logger → Orchestrates logging
  * Sink → Handles output
  * LogMessage → Encapsulates data
