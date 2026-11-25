# Command-Based Turing Tape Simulator

A console program that reads a small assembly-like program from a text file and runs it on a Turing-style tape. Written in Java for Automata Theory (individual project).

> **Draft.** Sections marked **TODO** depend on features that aren't finished yet (Step/Run/Reset menu, step limit, executor). Update them before submission.

---

## Language and version

- **Java 25** (developed and tested with 25.0.4 in VS Code). **TODO:** confirm with `java -version`.
- Standard library only. No external dependencies, no internet needed.

## Project structure

```
Turing Machine/
├── src/
│   ├── App.java          Entry point: loads the program file, reads the input tape, runs the menu
│   ├── Validate.java     Checks the whole program before execution (two passes) and builds Instructions
│   ├── Instruction.java  One parsed program line: file line, label, command, arg1, arg2
│   ├── Line.java         Executor: program counter, step count, status; runs one instruction at a time
│   └── Tape.java         Tape cells and head position
├── bin/                  Compiled .class files (not submitted)
├── samples/              Sample program files            TODO: create
└── tests/                Test record                     TODO: create
```

## Setup and running

**In VS Code:** open the `Turing Machine` folder and press **Run** on `App.java`.

**From a terminal**, in the `Turing Machine` folder:

```
javac -d bin src/*.java
java -cp bin App
```

The program then asks for:

1. **The program file path**, relative to the project folder (for example `samples/append1.txt`). Any readable text file is accepted; the extension isn't checked. If the file doesn't exist, is a folder, or can't be read, it asks again.
2. **The input tape**, typed on one line (see *Input tape format*). Press Enter on an empty line for an empty tape.
3. **The step limit.** **TODO:** describe the prompt (positive integer, default 10,000).

## Controls

**TODO:** fill in once the menu is built. Planned:

| Key / option | Action |
|---|---|
| Step | Execute one instruction and show the configuration |
| Run | Execute until HALT, an error, or the step limit |
| Reset | Restore the original program and input tape, head at 0, first instruction, step count 0 |
| Quit | Exit |

After the machine reaches HALTED, ERROR, or LIMIT REACHED, Step and Run are refused until you Reset.

## Program file format

One instruction per line. An optional label can come before the instruction on the same line, followed by a colon.

```
scan: IF _ GOTO append
RIGHT
GOTO scan
append: WRITE 1
HALT
```

| Command | Meaning |
|---|---|
| `LEFT` | Move the head one cell left (stays at 0 if already there) |
| `RIGHT` | Move the head one cell right |
| `WRITE s` | Replace the current cell with symbol `s` (never shifts cells) |
| `IF s GOTO label` | If the current cell is `s`, jump to `label`; otherwise go to the next line |
| `GOTO label` | Jump to `label` |
| `HALT` | Stop successfully |

Rules:

- Commands must be **uppercase**.
- Labels are case-sensitive, must match `[A-Za-z][A-Za-z0-9_]*`, and must be unique. A line with only a label is invalid.
- A symbol is exactly **one** non-whitespace character. `_` means blank.
- Words can be separated by any number of spaces or tabs. Leading/trailing whitespace and blank lines are ignored.
- Comments are **not** supported and are rejected.
- Forward jumps are allowed (a `GOTO` can point to a label further down).

### Validation

The whole program is checked **before** anything runs. The first error found is reported with its file line number (as shown in VS Code) and a reason, and the program does not start.

| Error | Example |
|---|---|
| Malformed label | `1scan: RIGHT` |
| Duplicate label | `scan:` defined on line 1 and again on line 3 (the message names both lines) |
| Label with no instruction | `scan:` alone on a line |
| Unknown command | **TODO** |
| Wrong number of arguments | **TODO** |
| Symbol not exactly one character | **TODO** |
| Undefined jump target | **TODO** |
| Empty program | **TODO** |

## Input tape format

- Type the tape as one string, for example `101`. Each character is one cell, starting at position 0.
- Symbols are case-sensitive (`A` and `a` are different).
- `_` is a blank cell. Any cell to the right that was never visited is also `_`.
- **No whitespace** is allowed in the input. If there is any, the input is rejected and you're asked again.
- An empty input gives a tape with a single blank cell at position 0.
- The head always starts at position 0.

## Display

**TODO:** confirm once the full display is built. The configuration is shown at the start, after every Step, and when Run stops:

- the tape cells with their indices
- a `^` marker under the head
- the head index
- the next instruction, or the final status (HALTED / ERROR / LIMIT REACHED)
- the total number of steps

## Execution rules

- Every executed instruction counts as **one step**, including `IF`, `GOTO`, `HALT`, and `LEFT` at position 0. Labels and blank lines are not steps.
- After `HALT`, the program counter stays on the HALT line.
- Running past the last instruction without a `HALT` is a **runtime error**. The tape, head, and step count at that moment are kept.
- If the machine is still running when the step limit is reached, it stops with **LIMIT REACHED**. This only means the run was cut off; it does **not** prove the program would never halt.

## Example

Using the program above (scans to the first blank and appends `1`):

| Input | Result |
|---|---|
| `101` | HALTED after 12 steps, tape `1011`, head at 3 |
| (empty) | HALTED after 3 steps, tape `1`, head at 0 |

## Known limitations

- Some emoji and other characters outside the basic range are split into **two** cells, because the input is split with `split("")`.
- Very long tapes (thousands of cells) make the display very wide, and indices of 5+ digits break the column alignment.
- **TODO:** add anything found during testing.

## Related documents

- `tests/` — test record (program, input, expected, actual, pass/fail). **TODO**
- Design explanation and AI-assistance disclosure. **TODO**