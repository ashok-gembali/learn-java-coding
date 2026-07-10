# learn-java-coding

Java coding practice repo — one folder per problem, each with a runnable `main` method.

## Structure

```text
src/main/java/com/ashok/learnjava/problems/<problem-name>/
    <ProblemName>.java          # solution + main() for quick runs
src/test/java/com/ashok/learnjava/problems/<problem-name>/
    <ProblemName>Test.java      # JUnit tests (optional)
```

## Add a new problem

1. Create folder: `src/main/java/com/ashok/learnjava/problems/my-problem/`
2. Add class with `solve(...)` + `main(String[] args)`
3. Optionally add tests under `src/test/java/...`

## Run a single problem

**From IDE:** open the class and run `main`.

**From terminal:**

```bash
# compile everything
mvn compile

# run one class
mvn exec:java -Dexec.mainClass="com.ashok.learnjava.problems.twosum.TwoSum"
```

**Without Maven:**

```bash
javac -d out src/main/java/com/ashok/learnjava/problems/twosum/TwoSum.java
java -cp out com.ashok.learnjava.problems.twosum.TwoSum
```

## Run tests

```bash
mvn test
```

## Push to GitHub

```bash
git init   # already done if cloned from remote
gh repo create learn-java-coding --private --source=. --push
```
