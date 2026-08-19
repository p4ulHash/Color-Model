# ? Java RGB Color Space & Bitwise Operations

> A custom object-oriented Color management class implementing bitwise manipulation, HTML hex conversions, and color blending algorithms in Java.

## ? About The Project
This project explores digital color representation in computer graphics, mapping 24-bit RGB values into single integers using low-level bitwise shifting and masking. It was developed as part of an Algorithms and Data Structures university course.

### ? The Assignment
The objective was to build a robust `Color` class capable of handling multiple constructor formats (RGB integers, discrete channels, and HTML hex strings) alongside color transformation features.

**Core Features:**
* **Bitwise Manipulation:** Utilizes left-shift (`<<`), right-shift (`>>`), and bitwise OR/AND (`|`, `&`) operators to pack and unpack red, green, and blue channels within a 32-bit integer structure.
* **Format Conversions:** Generates 6-digit uppercase HTML hex representations (`#RRGGBB`) and overrides `toString()`.
* **Color Transformations:** Calculates complementary colors via channel-wise inversion and blends two distinct colors via arithmetic averages.
* **Visualization Support:** Interfaces with a provided `ColorVisualizer` tool to graphically render and verify custom color outputs.

## ?? Built With
* **Language:** Java
* **IDE:** IntelliJ IDEA
* **Core Concepts:** Bitwise Operators, Number Systems (Hex/Decimal/Binary), Object-Oriented Design

## ? Getting Started
1. Clone the repository: `git clone https://github.com/p4ulHash/Color-Model.git`
2. Open the project in IntelliJ IDEA.
3. Ensure the `ColorVisualizer.java` utility is included in your source directory.
4. Run the main class to test color mixing and open visualizer windows.

## ? Author
**Paul Lang**
* GitHub: [@p4ulHash](https://github.com/p4ulHash)