# HelloWorld

Small Java console project prepared for publishing on GitHub.

## Included Apps

- `com.inawulot.Main`: prompts for a name and echoes it back.
- `com.inawulot.mortgagecalculator.Main`: calculates a monthly mortgage payment from console input.

## Project Layout

```text
src/
  main/
    java/
      com/
        inawulot/
          Main.java
          mortgagecalculator/
            Main.java
```

## Build And Run

Compile all sources from PowerShell:

```powershell
New-Item -ItemType Directory -Force build/classes | Out-Null
$sources = Get-ChildItem -Recurse -Filter *.java src/main/java | ForEach-Object FullName
javac --release 21 -d build/classes $sources
```

Run the hello world app:

```powershell
java -cp build/classes com.inawulot.Main
```

Run the mortgage calculator:

```powershell
java -cp build/classes com.inawulot.mortgagecalculator.Main
```

## GitHub Readiness

- `.gitignore` excludes IDE files, compiled output, and generated Qodana reports.
- `.github/workflows/ci.yml` compiles the project automatically on pushes and pull requests.
- `qodana.yaml` is kept for static analysis tooling.
