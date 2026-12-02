# Java membership discounts

Java console post-test calculating sequential spending-tier and membership discounts with conditional expressions and switch.

## Coursework identity

Original repository: `sanalif/105223004_PostTest_M3_W3`. This README retains the original assignment identifier. Repository name: `java-membership-discounts`.

## Features

- Spending-tier discount selected with nested conditional expressions
- Platinum, gold, and silver membership discount switch
- Sequential discounted totals and console status message

## Source map

- `Diskon.java`

## Requirements

- JDK with javac and java; exact supported version is not specified
- Java standard library only; no external library imports found

## Installation and run status

No installation or run procedure has been verified for this snapshot. Executable setup commands are intentionally withheld from this draft. Review the requirements and known limitations first; an isolated build or preview is needed before publishing a tested procedure.

## Known limitations and review findings

- A negative purchase total prints an error but calculation continues (Diskon.java:9-11).
- totalDisc adds nominal rates even though prices are discounted sequentially, misrepresenting the effective combined discount (Diskon.java:34-37).
- Membership matching is case-sensitive and Scanner.next reads only one token despite the multiword no-membership prompt (Diskon.java:13-20).
- Thresholds use strict greater-than comparisons; exact boundary behavior is not documented (Diskon.java:16).
- No project-specific README is supplied.
- No automated tests or build-tool manifest are present in the collected snapshot.

## Suggested follow-up (not implemented)

- Stop or reprompt for negative/invalid input.
- Report the effective discount from the actual final price, with a zero-total guard.
- Normalize membership input and document/test exact spending thresholds.
- Add project-specific setup notes and focused tests while retaining the original assignment identifier.

## Review scope and evidence

Static review of the downloaded default-branch snapshot only; no commit-history scan, dependency installation, compilation, or runtime execution was performed. No source files or remote repositories were modified.

- `Diskon.java:7-17`
- `Diskon.java:19-37`
- `Diskon.java:41-43`

## Attribution and licensing

This is documentation for the existing coursework in `sanalif/105223004_PostTest_M3_W3`; it does not assert new authorship or relicense the code. No license file was present in the collected snapshot. No license changes are proposed or applied; confirm reuse permissions with the owner.
## Repository identity

Current repository: `sanalif/java-membership-discounts`. Original repository identifier: `105223004_PostTest_M3_W3`. The original coursework context and contribution history are retained.
