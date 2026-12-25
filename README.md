# Task Tracker CLI
Idea from [roadmap.sh - task tracker](https://roadmap.sh/projects/task-tracker)

## Installation, compilation and running the application
```shell
# Clone the repository
git clone https://github.com/RunAtTekky/task-tracker-java
cd task-tracker-java

# Compile the source code
javac -d out $(fd -e java . src/main)

# Run the application
java -cp out TaskCLI <command> [arguments]
```

## Usage
```shell
java -cp out TaskCLI list
java -cp out TaskCLI list todo
java -cp out TaskCLI list in-progress
java -cp out TaskCLI list done
java -cp out TaskCLI list deleted

java -cp out TaskCLI add <taskMsg>

java -cp out TaskCLI mark-in-progress <taskId>
java -cp out TaskCLI mark-done <taskId>

java -cp out TaskCLI delete <taskId>
```