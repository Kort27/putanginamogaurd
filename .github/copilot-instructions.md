# Copilot Instructions for putanginamogaurd

## Project Overview
This is a simple Java console application implementing a menu-driven food options manager. The core functionality revolves around a single `menu.java` file with a main class that handles user input via Scanner and displays a text-based menu.

## Architecture
- **Single-file structure**: All logic resides in `menu.java` with one public class
- **Console-based UI**: Uses `System.out.println` for menu display and `Scanner` for input
- **Menu-driven flow**: Infinite do-while loop presenting options until exit
- **Data storage**: String array for food items (size determined at runtime)

## Key Patterns
- **Input handling**: Always use `Scanner scan = new Scanner(System.in)` for user input
- **Menu structure**: Print numbered options, prompt for choice, use `scan.nextInt()` for selection
- **Class naming**: Follows unconventional lowercase class names (e.g., `menu` instead of `Menu`)
- **Array management**: Declare arrays after size determination, use `new String[size]`

## Development Workflow
- **Compilation**: `javac menu.java` (no build tools required)
- **Execution**: `java menu` (note: lowercase class name matches filename)
- **Debugging**: Add `System.out.println` statements for variable inspection
- **Testing**: Manual testing via console input/output

## Code Style
- **Imports**: Minimal, only `java.util.Scanner`
- **Variable naming**: Standard camelCase (e.g., `scan`, `choice`)
- **Control flow**: Do-while loops for menu repetition
- **Error handling**: None implemented - focus on basic functionality

## Common Tasks
- **Adding menu options**: Extend the printed menu and add corresponding if/switch logic
- **Array operations**: Resize or manipulate the `food` array based on user actions
- **Input validation**: Check for valid integer choices and handle invalid inputs
- **Exit condition**: Break the loop when choice == 3

## File References
- `menu.java`: Main application file containing all logic