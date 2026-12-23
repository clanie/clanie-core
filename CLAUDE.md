# CLAUDE.md

Guidance for Claude Code (claude.ai/code) and every other coding agent working in this repository.
`AGENTS.md` and `.github/copilot-instructions.md` point here; do not keep a second copy of the rules
in them.

**The rules of the workspace also apply here.** This repository is normally checked out as
`core/` inside a workspace whose root holds an umbrella `CLAUDE.md` (the `clanie-workspace`
repository) with the rules every project shares. Read that file too when it is there. This file
holds only what is particular to this library.

**This is a public repository, used by more than one application.** Nothing private goes in it,
this file included: no secrets, no hostnames, nothing about an application that uses it.

## Changing and releasing

- This is its own Git repository. Inside the workspace, `cd` into it before any git operation.
- Code moves into a library on its second real use, never speculatively, and as a pure move plus an
  import change in the application, committed and deployed on its own.
- After a change: bump the version in `pom.xml`, update the reference in the consumer's `pom.xml` or
  in the parent POM, and run `./mvnw clean install` here before building the consumer.

## Project Overview
Core classes and utilities shared across Clanie Java projects.

## Tech Stack
- **Backend:** Java 25+, Spring Boot 4.x
- **Build Tool:** Maven 3.x
- **Testing:** JUnit 5, Spring Boot Test

## Coding Standards

### Java
- Use Java 25 syntax and features where appropriate
- Always use imports rather than fully qualified class names in code
- Follow Spring Boot best practices
- Use Lombok annotations to reduce boilerplate (e.g., `@Data`, `@Builder`, `@Slf4j`)
- Prefer constructor injection over field injection
- Use meaningful variable and method names
- Keep methods focused and single-purpose
- Add 2 blank lines between methods
- Every Java file must start with the GPL copyright/license notice:
  ```java
  /*
   * Copyright (C) <year>, Claus Nielsen, clausn999@gmail.com
   *
   * This program is free software; you can redistribute it and/or modify
   * it under the terms of the GNU General Public License as published by
   * the Free Software Foundation; either version 3 of the License, or
   * (at your option) any later version.
   *
   * This program is distributed in the hope that it will be useful,
   * but WITHOUT ANY WARRANTY; without even the implied warranty of
   * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
   * GNU General Public License for more details.
   *
   * You should have received a copy of the GNU General Public License along
   * with this program; if not, write to the Free Software Foundation, Inc.,
   * 51 Franklin Street, Fifth Floor, Boston, MA 02110-1301 USA.
   */
  ```

### Testing
- Write unit tests
- Use `@SpringBootTest` for integration tests
- Mock external API calls in tests

## Security Guidelines
- Never commit sensitive credentials
- Use environment variables for secrets
