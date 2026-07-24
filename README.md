# Android Architecture Inspector

Architecture analysis focused on modularization, dependency flow, clean code boundaries, and static inspection patterns to help engineers reason about large-scale Android systems.

Features
- Static analysis for module boundaries and dependency cycles
- Visual dependency graphs
- Rules for clean architecture adherence
- Integration with build tools (Gradle) to run checks

Tech
- Kotlin
- Static analysis (custom rules / Detekt plugin)
- Graph visualization (DOT / GraphViz)

Getting started
1. Clone the repo
2. Run analysis via Gradle task (example): ./gradlew :tools:inspectArchitecture

License
MIT
