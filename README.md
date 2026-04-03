# Private Set Intersection Demo

Compact cryptographic protocol demo for privacy-preserving set overlap discovery.

## Problem
This repository demonstrates a private set intersection workflow where two parties learn only the overlap between their sets and avoid revealing non-intersecting elements. The demo uses an additive homomorphic cryptosystem to evaluate a polynomial encoding of the client set on the server side.

## Approach
- The client encodes its set as polynomial roots, encrypts the coefficients, and shares the encrypted payload with the server.
- The server evaluates the encrypted polynomial at each server-side input, blinds the result with a random scalar, and returns encrypted responses.
- The client decrypts each response and identifies exact intersections without learning the rest of the server set.

## Results
- The repository includes a self-contained demo input pair:
  - Client set: `1..10`
  - Server set: `8..17`
  - Expected intersection: `8, 9, 10`
- `run_demo.ps1` compiles the Java sources and executes the full client/server/client round trip locally.

## Security Relevance
This project is a compact supporting crypto demo rather than a flagship repository, but it is directly relevant to privacy-preserving analytics, secure collaboration between organizations, and cryptographic protocol engineering.

## How to Run
- Development environment used for local validation:
  - JDK `25.0.1`
  - Source compatibility expectation: Java `8+`
- Execute the demo workflow:

```powershell
powershell -ExecutionPolicy Bypass -File .\run_demo.ps1
```

- Sequence overview:

```mermaid
sequenceDiagram
    participant Client
    participant Server
    Client->>Server: Encrypted polynomial coefficients + public key
    Server->>Server: Evaluate and blind encrypted responses
    Server-->>Client: Encrypted response set
    Client->>Client: Decrypt matches and recover intersection
```
