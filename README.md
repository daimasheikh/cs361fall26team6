# JAY Scanner and Parser

CS 361, Fall 2026, Team 6

**Team members:** Daima and Kailyn

A scanner and parser for **JAY**, a small Java-like language.

---

# Scanner

The scanner reads a JAY file one character at a time and breaks it into tokens. Each token gets a type and a value.

**Files:** `Token.java`, `TokenStream.java`, `ScannerDemo.java`

## Token types

| Type | Examples |
|---|---|
| Keyword | `boolean` `else` `if` `int` `main` `while` `void` |
| Identifier | `x`, `counter`, `a3`, `True`, `While` |
| Literal | `7`, `100`, `true`, `false` |
| Operator | `+ - * / = < > !` and `<= >= == != && \|\|` |
| Separator | `( ) { } ; ,` |
| Other | anything invalid, like `@`, `2.5`, `3aaa2`, or a single `&` or `\|` |

JAY is case-sensitive, so `While` and `True` are identifiers. Comments start with `//` and are skipped.

## Testing

### Input (`prog1.jay`)

```
void main(){
int i;
i = 7;
}
```

### Output

```
Token 1 - Type: Keyword - Value: void
Token 2 - Type: Keyword - Value: main
Token 3 - Type: Separator - Value: (
Token 4 - Type: Separator - Value: )
Token 5 - Type: Separator - Value: {
Token 6 - Type: Keyword - Value: int
Token 7 - Type: Identifier - Value: i
Token 8 - Type: Separator - Value: ;
Token 9 - Type: Identifier - Value: i
Token 10 - Type: Operator - Value: =
Token 11 - Type: Literal - Value: 7
Token 12 - Type: Separator - Value: ;
Token 13 - Type: Separator - Value: }
```

---

# Parser

The parser takes the tokens from the scanner, checks that the program follows JAY's grammar, and prints its abstract syntax tree. If there's a syntax error, it prints what it expected and what it found, then stops.

The parser checks grammar, not meaning. A semantic error like `x = true;` when `x` is an `int` is not caught.

**Files:** `ConcreteSyntax.java`, `Program.java`, `ParserDemo.java`

## Testing

To test the parser, we used `prog1.jay` and kept updating it with each test program, then ran it again.

### Input (`prog1.jay`)

```
void main(){
int i;
i = 7;
}
```

### Output

```
Abstract syntax of the JAY Program:
  Declarations:
    Declarations = {<i, int>}
  Block:
    Assignment:
      Variable: i
      Value: 7
```
