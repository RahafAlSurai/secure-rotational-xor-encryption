# secure-rotational-xor-encryption Algorithm

## Overview
RotationalXOR is a custom Java-based encryption algorithm designed as an academic security project. It combines **bit-level rotation** and **XOR-based transformation** to produce ciphertext from plaintext, then reverses the same process for decryption.

This project emphasizes the idea of a **new encryption approach for security and data protection**, using simple but structured operations to transform plaintext into binary ciphertext.

## Security Concept
The algorithm is built around two core ideas:

1. **Rotation**
   - Plaintext characters are converted into 5-bit binary blocks.
   - These blocks are rotated to change their original order.
   - This adds diffusion by disrupting the plaintext structure.

2. **XOR with User Key**
   - The rotated binary blocks are XORed with a user-provided binary key.
   - XOR introduces a key-dependent transformation, making the ciphertext different for different keys.

Together, these steps form a compact custom encryption workflow:
- Plaintext → Binary conversion
- Binary block rotation
- XOR with key
- Ciphertext output

## Why This Project Matters
This project presents a **new encryption-style academic model** that demonstrates how binary operations can be used to strengthen confidentiality and make raw plaintext less predictable.

It is useful for:
- Information security coursework
- Learning encryption fundamentals
- Demonstrating custom algorithm design
- GitHub portfolio projects in security and cryptography

## Important Note
This is a **custom educational encryption algorithm**, not a production-grade replacement for standard cryptographic algorithms such as AES or RSA. It is best presented as a **security learning project** and a demonstration of encryption design concepts.

## Features
- Java implementation
- Custom binary encoding for A–Z
- Rotation-based transformation
- XOR-based encryption and decryption
- Interactive user input
- Clear plaintext, ciphertext, and decrypted output

## Project Structure
```text
RotationalXOR/
├── RotationalXOR.java
└── README.md
```

## How It Works
### Encryption
1. Read plaintext from the user
2. Convert each letter into a 5-bit binary representation
3. Rotate the binary blocks to the left by 2 positions
4. XOR the rotated blocks with a user-provided binary key
5. Output the resulting ciphertext

### Decryption
1. Split ciphertext into 5-bit blocks
2. XOR with the same key
3. Reverse the rotation
4. Convert binary back to letters
5. Recover the original plaintext

## Input Rules
- Plaintext must contain **letters A-Z only**
- Spaces are removed automatically
- The binary key must be exactly:

```text
plaintext length × 5 bits
```

Example:
- Plaintext: `RAHAF`
- Required key length: `25 bits`

## Compile and Run
### Compile
```bash
javac RotationalXOR.java
```

### Run
```bash
java RotationalXOR
```

## Example
```text
=== RotationalXOR Encryption Algorithm ===
Enter plaintext (letters only): RAHAF
Enter a binary key of length 25:
1010101010101010101010101

Plaintext:  RAHAF
Ciphertext: 1111110110000101111000111
Decrypted:  RAHAF
```

## Educational Value
This project demonstrates:
- Binary representation of text
- Rotational transformation
- Symmetric XOR logic
- Reversible encryption/decryption design
- Basic cryptographic thinking in Java

## Suggested GitHub Description
**A custom Java encryption algorithm that combines binary rotation and XOR operations to demonstrate a new educational approach to security and ciphertext generation.**

## Author
Rahaf Alhawiti
