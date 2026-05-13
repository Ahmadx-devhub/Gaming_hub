# Setup & Compilation Guide for GameVerse Hub

## 🖥️ System Requirements

- **OS:** Windows, macOS, or Linux
- **Java Version:** Java 8 or higher
- **IDE (Optional):** VS Code, IntelliJ IDEA, Eclipse, or NetBeans
- **RAM:** Minimum 512MB available
- **Disk Space:** ~50MB for source files

---

## 📥 Quick Setup (5 minutes)

### Step 1: Navigate to Project Directory

**macOS/Linux:**

```bash
cd /Users/apple/Desktop/projects/java_gaming_hub
```

**Windows:**

```bash
cd C:\Users\YourUsername\Desktop\projects\java_gaming_hub
```

### Step 2: Create Build Directory

**macOS/Linux:**

```bash
mkdir -p bin
```

**Windows:**

```bash
mkdir bin
```

### Step 3: Compile

**macOS/Linux:**

```bash
javac -d bin src/com/gamereverse/hub/**/*.java
```

**Windows:**

```bash
javac -d bin src\com\gamereverse\hub\*.java src\com\gamereverse\hub\models\*.java src\com\gamereverse\hub\services\*.java src\com\gamereverse\hub\games\*.java src\com\gamereverse\hub\ui\*.java src\com\gamereverse\hub\utils\*.java
```

### Step 4: Run

**macOS/Linux:**

```bash
java -cp bin com.gamereverse.hub.Main
```

**Windows:**

```bash
java -cp bin com.gamereverse.hub.Main
```

---

## 🛠️ IDE-Specific Setup

### VS Code

**Prerequisites:**

- Install Extension Pack for Java (Microsoft)

**Setup Steps:**

1. Open VS Code
2. File → Open Folder → Select `java_gaming_hub` folder
3. Wait for Java extension to load
4. Open `src/com/gamereverse/hub/Main.java`
5. Click the "Run" button above the `main` method

**Debugging:**

- Set breakpoints (Click line number)
- Right-click `Main.java` → Run with Debug

---

### IntelliJ IDEA

**Setup Steps:**

1. Launch IntelliJ IDEA
2. File → Open
3. Select the `java_gaming_hub` folder
4. Mark `src` as source root:
   - Right-click `src` → Mark Directory as → Sources Root
5. Right-click `Main.java` → Run 'Main.main()'

**Project Structure Verification:**

- Should show proper package hierarchy
- All files should be marked as Java files

---

### Eclipse

**Setup Steps:**

1. File → Import → General → Projects from Folder or Archive
2. Select `java_gaming_hub` folder
3. Click Finish
4. Right-click project → Configure → Convert to Java Project (if needed)
5. Right-click `Main.java` → Run As → Java Application

---

### NetBeans

**Setup Steps:**

1. File → Open Project
2. Select `java_gaming_hub` folder
3. Right-click Project → Properties
4. Ensure `src` is marked as source folder
5. Right-click `Main.java` → Run File (F6)

---

## 🔧 Troubleshooting Compilation

### Error: "javac: command not found"

**Solution:** Java is not in PATH. Install Java or update PATH:

**macOS (Homebrew):**

```bash
brew install openjdk
export PATH="/usr/local/opt/openjdk/bin:$PATH"
```

**macOS (Manual):**

- Download from oracle.com
- Add to ~/.zshrc:

```bash
export PATH="/Library/Java/JavaVirtualMachines/jdk-XX.X.X.jdk/Contents/Home/bin:$PATH"
```

**Linux:**

```bash
sudo apt-get install openjdk-17-jdk
```

**Windows:**

- Download JDK from oracle.com
- Add to System Environment Variables (JAVA_HOME)

### Error: "Invalid source release"

**Solution:** Update compilation target version:

```bash
javac -source 11 -target 11 -d bin src/com/gamereverse/hub/**/*.java
```

### Error: "Package not found"

**Solution:** Ensure all source files are in correct directories:

```bash
# Verify directory structure
find src -type f -name "*.java"
```

---

## 📦 One-Command Compilation Script

### For macOS/Linux

Create `compile.sh`:

```bash
#!/bin/bash
set -e
echo "🔨 Compiling GameVerse Hub..."
mkdir -p bin
javac -d bin -sourcepath src src/com/gamereverse/hub/*.java \
                              src/com/gamereverse/hub/**/*.java
echo "✓ Compilation successful!"
echo "🚀 Running application..."
java -cp bin com.gamereverse.hub.Main
```

Run with:

```bash
chmod +x compile.sh
./compile.sh
```

### For Windows

Create `compile.bat`:

```batch
@echo off
echo Compiling GameVerse Hub...
if not exist bin mkdir bin
javac -d bin ^
    src\com\gamereverse\hub\*.java ^
    src\com\gamereverse\hub\models\*.java ^
    src\com\gamereverse\hub\services\*.java ^
    src\com\gamereverse\hub\games\*.java ^
    src\com\gamereverse\hub\ui\*.java ^
    src\com\gamereverse\hub\utils\*.java
echo Compilation successful!
echo Running application...
java -cp bin com.gamereverse.hub.Main
pause
```

Run with:

```batch
compile.bat
```

---

## 📋 File Compilation Order (if manual)

If automatic compilation fails, compile in this order:

1. **Utilities** (no dependencies):

   ```bash
   javac -d bin src/com/gamereverse/hub/utils/*.java
   ```

2. **Models** (uses utilities):

   ```bash
   javac -d bin -cp bin src/com/gamereverse/hub/models/*.java
   ```

3. **Services** (uses models):

   ```bash
   javac -d bin -cp bin src/com/gamereverse/hub/services/*.java
   ```

4. **UI Components** (uses utilities):

   ```bash
   javac -d bin -cp bin src/com/gamereverse/hub/ui/AnimatedButton.java \
                          src/com/gamereverse/hub/ui/AnimatedCard.java \
                          src/com/gamereverse/hub/ui/AnimatedTextField.java \
                          src/com/gamereverse/hub/ui/GradientPanel.java \
                          src/com/gamereverse/hub/ui/GlassPanel.java \
                          src/com/gamereverse/hub/ui/ParticleEffect.java
   ```

5. **Panels** (uses UI components and services):

   ```bash
   javac -d bin -cp bin src/com/gamereverse/hub/ui/LoginPanel.java \
                          src/com/gamereverse/hub/ui/SplashScreen.java
   ```

6. **Games** (uses models and services):

   ```bash
   javac -d bin -cp bin src/com/gamereverse/hub/games/*.java
   ```

7. **Dashboard & MainWindow** (uses games and UI):

   ```bash
   javac -d bin -cp bin src/com/gamereverse/hub/ui/DashboardPanel.java \
                          src/com/gamereverse/hub/ui/MainWindow.java
   ```

8. **Main Entry Point** (uses all):
   ```bash
   javac -d bin -cp bin src/com/gamereverse/hub/Main.java
   ```

---

## ✅ Verification Checklist

After successful compilation:

- [ ] `bin` directory created
- [ ] All .class files generated in `bin/com/gamereverse/hub/`
- [ ] No compilation errors displayed
- [ ] Application window opens on startup
- [ ] Login screen displays correctly
- [ ] Demo credentials work (admin/admin123)
- [ ] Games are clickable
- [ ] Animations run smoothly

---

## 🎯 Running with Different Options

### Run with Debug Output

```bash
java -Xmx512m -cp bin com.gamereverse.hub.Main
```

### Run with Maximum Memory

```bash
java -Xmx1024m -Xms512m -cp bin com.gamereverse.hub.Main
```

### Run with Verbose Class Loading

```bash
java -verbose:class -cp bin com.gamereverse.hub.Main 2>&1 | head -50
```

---

## 🔄 Clean & Rebuild

If experiencing strange compilation issues:

```bash
# Clean
rm -rf bin

# Rebuild
mkdir -p bin
javac -d bin src/com/gamereverse/hub/**/*.java

# Run
java -cp bin com.gamereverse.hub.Main
```

---

## 📊 Build Information

**Project Statistics:**

- **Total Files:** 21 Java classes
- **Lines of Code:** ~3,500+
- **Classes:** 21
- **Methods:** 100+
- **Compiled Size:** ~200KB
- **Runtime Memory:** ~150-200MB

---

## 🚀 Performance Optimization

For better performance:

```bash
# Compile with optimizations
javac -g:none -O -d bin src/com/gamereverse/hub/**/*.java

# Run with JIT compiler optimization
java -XX:+AggressiveOpts -cp bin com.gamereverse.hub.Main
```

---

## 📞 Common Issues & Solutions

| Issue                   | Solution                                     |
| ----------------------- | -------------------------------------------- |
| Application won't start | Check Java version (8+), try rebuild         |
| Slow animations         | Close other apps, increase `-Xmx` memory     |
| UI scales incorrectly   | Check system DPI settings                    |
| Games crash             | Try changing system theme to "Dark"          |
| High CPU usage          | Reduce particle count in ParticleEffect.java |

---

## Next Steps

After successful compilation:

1. **Explore the Code:** Read through Main.java
2. **Test Games:** Try all three games
3. **Review Architecture:** Study the package structure
4. **Modify & Extend:** Add new features
5. **Optimize:** Improve performance or visuals

---

Enjoy compiling! 🎉
