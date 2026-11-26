# Command-Based Turing Tape Simulator

A console program that reads a small assembly-like program from a text file, checks it for errors, and runs it on a Turing-style tape. Written in Java for Automata Theory (individual project).

---

## Language and version

- **Java** (developed and tested with Java 25.0.4 in VS Code).
- Standard library only. No external dependencies and no internet connection needed.

## Project structure

```
Turing Machine/
├── src/
│   ├── App.java          Entry point: file input, tape input, step limit, Step/Run/Reset/Quit menu
│   ├── Validate.java     Checks the whole program before it runs (two passes) and builds the Instructions
│   ├── Instruction.java  One program line, already split: file line, label, command, arg1, arg2
│   ├── Line.java         The executor: program counter, step count, status; runs one instruction at a time
│   └── Tape.java         The tape cells and the head position
├── (sample program files)
└── (test record, design notes)
```

## Setup and running

**In VS Code:** open the `Turing Machine` folder and press **Run** on `App.java`.

**From a terminal**, inside the `Turing Machine` folder:

```
javac -d bin src/*.java
java -cp bin App
```

The program asks three questions, in this order:

1. **Program file path**, relative to the project folder (for example `t.txt` or `samples/append.txt`).
   - Any readable text file is accepted; the extension is not checked.
   - A missing file, a folder, or an unreadable file (such as an image) is rejected and the question is asked again.
   - The program is then validated. If it has an error, the error is printed and the simulator stops (see *Validation*).
2. **Input tape** (see *Input tape format*). Press Enter on an empty line for an empty tape.
3. **Step limit**: a positive whole number, or press Enter to use the default of **10,000**. `0`, negative numbers and non-numbers are rejected and the question is asked again.

## Controls

After the three questions, the current configuration is shown, followed by the menu:

```
[S] Step - [R] Run - [X] Reset - [Q] Quit
```

Type a letter and press Enter. Upper or lower case both work.

| Key | Action |
|---|---|
| **S** | Execute **one** instruction, then show the configuration again. |
| **R** | Keep executing until HALT, a runtime error, or the step limit, then show the configuration. |
| **X** | Reset: restore the original input tape, head at position 0, first instruction, step count 0, status RUNNING. The program and step limit stay the same. |
| **Q** | Quit. |

Any other input prints `Please input one of the letters within the menu.`

When the machine has stopped (HALTED, ERROR or LIMIT REACHED), **S** and **R** are refused with:

```
Machine is HALTED. Press X to reset before running again.
```

## Display

The configuration is shown at the start, after every Step, and after Run stops:

```
Index:  0    1    2    3
Symbol: 1    0    1    _
Head:        ^
Head is at index 1
Status: RUNNING | Steps: 2 | Next: Line 3 GOTO scan
```

- **Index / Symbol**: every cell from position 0 to the furthest cell visited, so no nonblank cell is ever hidden.
- **Head**: a `^` under the current cell, plus the head index.
- **Status**: `RUNNING`, `HALTED`, `ERROR` or `LIMIT REACHED`.
- **Steps**: total instructions executed since the last reset.
- **Next**: the file line and the instruction that will run next. After HALT it shows the HALT instruction. After falling past the end it shows `none (ran past the last instruction without HALT)`.

## Program file format

One instruction per line. An optional label can come first on the same line, followed by a colon.

```
scan: IF _ GOTO append
RIGHT
GOTO scan
append: WRITE 1
HALT
```

| Command | Meaning |
|---|---|
| `LEFT` | Move the head one cell left. Stays at 0 if already there (still counts as a step). |
| `RIGHT` | Move the head one cell right. A new blank cell `_` is created if needed. |
| `WRITE s` | Replace the current cell with symbol `s`. Never shifts other cells. `WRITE _` erases a cell. |
| `IF s GOTO label` | If the current cell is `s`, jump to `label`; otherwise go to the next instruction. |
| `GOTO label` | Jump to `label`. |
| `HALT` | Stop successfully. |

Rules:

- Commands must be **uppercase** (`right` is an unknown command).
- Labels are case-sensitive, must match `[A-Za-z][A-Za-z0-9_]*` (start with a letter, then letters, digits or `_`), and must be unique. A label must be followed by an instruction on the same line.
- A symbol is exactly **one** non-whitespace character. `_` means blank. Symbols are case-sensitive (`A` and `a` are different).
- Words may be separated by any number of spaces or tabs. Leading and trailing whitespace and blank lines are ignored.
- **Comments are not supported** and are rejected (for example `# note` is an unknown command, and `RIGHT # note` has the wrong number of arguments).
- Jumps may go forward or backward.

### Validation

The whole program is checked **before** anything runs, in two passes:

- **Pass 1** collects every label (so forward jumps can be checked) and checks the labels themselves.
- **Pass 2** checks every instruction and builds the list the executor runs.

The **first** error found is printed with its file line number (as shown in VS Code), and the simulator does not start.

| Error | Example | Message (shape) |
|---|---|---|
| Empty program | empty file, or only blank lines | `The program file is empty.` |
| Malformed label | `1scan: RIGHT` | `Label: '1scan:' in line 1 is a malformed label. (...)` |
| Duplicate label | `scan:` on lines 1 and 3 | `Label: 'scan:' in line 3 is a duplicate of the label on line 1` |
| Label with no instruction | `scan:` | `Label: 'scan:' in line 1 doesn't have any following commands or arguments.` |
| Unknown command | `JUMP` | `Unknown command at line 1, titled: 'JUMP'` |
| Wrong number of arguments | `WRITE` | `Wrong argument count at line 1: WRITE needs 1, found 0` |
| Symbol not one character | `WRITE 10` | `WRITE needs a single-character symbol, found '10' at line: 1` |
| Missing `GOTO` in IF | `IF _ GOTA x` | `IF command must contain a GOTO, found 'GOTA' at line: 1` |
| Undefined jump target | `GOTO nowhere` | `Target jump titled: 'nowhere' on line: 1 is not an existing label.` |

## Input tape format

- Type the tape as one string, for example `101`. Each character is one cell, starting at position 0.
- `_` is a blank cell. Any cell to the right that has never been visited is also `_`.
- **No whitespace** is allowed anywhere in the input. If there is any, the input is rejected and asked again.
- An empty input gives a tape with a single blank cell at position 0.
- The head always starts at position 0.

## Execution rules

- Every executed instruction counts as **one step**, including `IF`, `GOTO`, `HALT`, and `LEFT` at position 0. Labels and blank lines are not steps. (A line inside a loop is counted every time it runs.)
- After `HALT`, the program counter stays on the HALT instruction.
- Running past the last instruction without a `HALT` is a **runtime error** (status `ERROR`). The tape, head and step count at that moment are kept.
- If the machine is still running when the total number of steps since the last reset reaches the step limit, Run stops with **LIMIT REACHED**. If the last allowed step is a HALT or causes an error, the status is HALTED or ERROR instead.
- **LIMIT REACHED does not mean the program never halts.** It only means the run was cut off at that number of steps.

## Example

With the program above (scan right to the first blank, then write `1`):

| Input tape | Result |
|---|---|
| `101` | HALTED after 12 steps, tape `1011`, head at 3 |
| (empty) | HALTED after 3 steps, tape `1`, head at 0 |

## Known limitations

- The step limit is checked by **Run** only. Pressing **S** repeatedly can go past the limit. *(Delete this line once Step also checks the limit.)*
- Only the **first** validation error is reported; fix it and run again to see the next one.
- Some emoji and other characters outside the basic range are split into **two** cells, because the input is split with `split("")`. The same characters are rejected as program symbols, since they count as more than one character.
- Very long tapes make the display very wide, and indices with 5 or more digits break the column alignment.
- The program file is read once at the start. To run a different program, quit and start again.

## Related documents

- Test record (program, input, expected, actual, pass/fail).
- Design explanation and AI-assistance disclosure.