# Fix: "No compiler is provided" Error

## Problem
Maven error: `No compiler is provided in this environment. Perhaps you are running on a JRE rather than a JDK?`

## Solution 1: Run from IntelliJ IDEA (Easiest) ✅

IntelliJ automatically uses its bundled JDK, so this avoids the issue:

1. Open IntelliJ IDEA
2. Open project: `C:\Users\L\ytech-backend\backend`
3. Right-click `YtechBackendApplication.java`
4. Click **Run 'YtechBackendApplication'**

**This is the recommended way!**

## Solution 2: Install JDK and Configure

### Step 1: Check if JDK is installed

Open Command Prompt and run:
```bash
java -version
javac -version
```

If `javac` command fails, you need to install JDK.

### Step 2: Install JDK 17

1. Download JDK 17 from:
   - Oracle: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
   - Or OpenJDK: https://adoptium.net/temurin/releases/?version=17

2. Install JDK 17
3. Set JAVA_HOME environment variable:
   - Windows: System Properties → Environment Variables
   - Add `JAVA_HOME` = `C:\Program Files\Java\jdk-17` (or your JDK path)
   - Add `%JAVA_HOME%\bin` to PATH

### Step 3: Verify

```bash
java -version
javac -version
```

Both should show version 17.

## Solution 3: Skip Tests (Quick Workaround)

If you just want to run the app without fixing JDK:

```bash
cd C:\Users\L\ytech-backend\backend
.\mvnw.cmd clean install -DskipTests
.\mvnw.cmd spring-boot:run
```

## Solution 4: Use IntelliJ's JDK for Maven

1. In IntelliJ: File → Settings → Build, Execution, Deployment → Build Tools → Maven
2. Set "JDK for importer" to your project JDK
3. Or set JAVA_HOME in IntelliJ's terminal settings

## ✅ Recommended: Use IntelliJ

**The easiest solution is to run from IntelliJ IDEA** - it handles JDK automatically!

