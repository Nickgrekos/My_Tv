# MyTV

MyTV is a simple educational Java application that demonstrates core Object-Oriented Programming (OOP) concepts by modeling a small TV content management system. The project was developed as part of an Object-Oriented Programming course and is intended for learning, experimentation, and grading purposes.

Key goals
- Teach and exercise OOP principles: classes, inheritance, encapsulation, polymorphism, and composition.
- Provide a small, working example of a content catalogue (movies and series), user accounts, and basic GUI pages.
- Serve as a basis for assignments, testing, and extension by students.

Main features
- Data model for Movies, Series, Seasons, Episodes, Users, Reviews, and Ratings.
- Simple account management and an admin role for adding/deleting content.
- A Swing-based GUI with pages for login, registration, search, result display, content addition, and user/admin menus.
- Persistence to a local data file (`data.dat`) for basic storage between runs.

Who is this for
- Students learning Object-Oriented Programming who want a small, hands-on project to study design choices and practice Java and GUI programming.
- Instructors who want a reference or starter project for course assignments.

Project structure (top-level)
- `src/` - Java source files.
  - `api/` - Core model and backend classes (Content, Movies, Series, User, Accounts, etc.).
  - `gui/` - Swing GUI pages and controllers.
  - `Main.java` - Project entry point.
- `lib/` - Third-party libraries used for testing (JUnit, Hamcrest).
- `data.dat` - Local file used for simple persistence (created/updated at runtime).
- `test/` - Unit tests for parts of the codebase.

How to run (development)
1. Open the project in your Java IDE (IntelliJ IDEA recommended).
2. Make sure the JDK is installed and the project's SDK is set in the IDE.
3. Compile and run `Main.java`.

Running tests
- Unit tests (if present) use JUnit 4. Run them from your IDE or using your preferred build/test workflow.

Assumptions & notes
- This is an educational/demo project and not intended for production use.
- Persistence is intentionally simple (file-based) to keep the focus on OOP design rather than infrastructure.
- You can extend the project by adding more robust storage (database), networking, or an improved UI.

Authors
- Team Member A: Nikiforos Grekos
- Team Member B: Maria Mouratidou

License
- This project is provided for educational use. Check with your instructor for licensing requirements before reuse.

If you want, I can also add a short CONTRIBUTING or DEVELOPMENT guide, or create a small run script for the project — tell me which you'd prefer next.
