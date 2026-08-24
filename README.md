# WaterBuget

Simple Java project that computes/solves a water jug (solver) problem. The repository contains a small client (static HTML), server build/run scripts, and Java source code arranged under `src/`.

## Contents

- client/: Static frontend files (open `client/index.html` in a browser).
- server/: Build and run helpers and runtime `bin/` files.
- server/src/: Java source code.
- rec/: The php bridge between client and server

Top-level layout:

```
client/
  index.html
server/
  compile.sh
  run.sh
  bin/
src/
  algo/
    Solver.java
  main/
    Main.java
  utils/
    Node.java
    State.java
```

## Prerequisites

- Java JDK 11 or newer
- A POSIX shell to run the provided scripts (`bash` on Linux)
- Apache2

## Build & Run

Don't forget to move the `rec` folder to your apache2 host first, then start apache2.

Recommended: use the existing scripts in `server/`.

Build:

```bash
cd server
./compile.sh
```

Run:

```bash
cd server
./run.sh
```

If you prefer to compile and run manually from `src/`:

```bash
mkdir -p server/bin
javac -d server/bin src/main/Main.java src/algo/Solver.java src/utils/*.java
java -cp server/bin main.Main
```

## Client

Open `client/index.html` in a browser.

## Contributing

- Open an issue to discuss larger changes.
- Send pull requests for bug fixes or improvements.

## License

Please read the `LICENSE` file.

---

Created for the WaterBuget project.
