# WaterBuget

Simple Java project that computes/solves a water jug (solver) problem. The repository contains a small client (static HTML), server build/run scripts, and Java source code arranged under `src/`.

## Contents

- client/: Static frontend files (open `client/index.html` in a browser).
- server/: Build and run. Source code in src/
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
rec/
  bridge.php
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
cd server # if you're not inside the server folder yet
./run.sh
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
