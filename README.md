# University information system — Lab 10

UML modelling and Java round-trip engineering of a university's scientific staff. This version follows the practice instructor's seven requirements; only demonstration output is implemented, with fictional data.

| Requirement | Artifact |
| --- | --- |
| Class diagram: 6–8 classes | [Eight domain classes](models/classes.svg) |
| Use case diagram | [Three user goals within one system](models/use-cases.svg) |
| Activity diagram: at least 5 elements | [UC-02: eight nodes, including five actions](models/activity.svg) |
| Sequence diagram with alternatives | [UC-02: `alt` branches for present/absent projects](models/sequence.svg) |
| Generate code from the class model | [Visual Paradigm Java skeletons](generated/edu/university), [generation screenshot](screenshots/generation.png) |
| Run the code | [Minimal runnable version](src/main/java/edu/university), [execution screenshot](screenshots/execution.jpg), [output](screenshots/execution.log) |
| Reverse engineer the class diagram | [Separate recovered model](models/reverse/university.vpp), [recovered diagram](models/reverse/classes.svg) |

Open [university.vpp](models/university.vpp) in Visual Paradigm 18.1. The diagram contains `University`, `Faculty`, `Institute`, `Person`, `Research`, `Participation`, `Project` and `Course`. A shared `Printable` interface in the code defines `render()`; it is not an additional domain class. Sequence lifelines and calls reference the same classes and operations. Trial exports contain Visual Paradigm watermarks.

## Run

Requires JDK 25 and Maven 3.9 or later:

```sh
mvn verify
jshell --execution local --class-path target/classes scripts/demo.jsh
```

The demo uses JShell to avoid adding a ninth launcher class. There is no command parser, database or application service layer. Eleven tests cover rendering, both alternatives and concurrent reads.

## Repeat the round trip

In Visual Paradigm, use **Tools → Code → Instant Generator → Java → Model Elements**, select `edu`, and choose an output directory. Disable the Ant build file, abstract-operation implementation and association-operation generation. The `generated/` directory retains the resulting skeletons; `src/main/java/` supplies constructor assignments, immutable lists and simple display bodies in place of the generated placeholders.

Then create a separate project and use **Tools → Code → Instant Reverse → Java** on `src/main/java/`. Add the eight recovered domain classes to a class diagram. The result is saved in `models/reverse/`; native XML exports accompany both models.
