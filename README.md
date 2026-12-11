# Lupa — examples

Small programs to watch with Lupa: `plain-demo` (plain Java), `spring-demo` (Spring Boot 3.3 with the Lupa starter), `edge-cases` (hard-to-instrument Java methods), `bench` (what Lupa costs on a hot path), and `python-demo`, `fastapi-demo`, `django-demo` for Python.

Check that everything builds:

    javac --release 17 -g -d /tmp/lupa-demo plain-demo/src/demo/*.java
    cd spring-demo && mvn -B package    # needs lupa-spring-boot-starter 0.18.0 installed locally

The end-to-end checks that run these against a real server live in [lupa](https://github.com/lupa-dev/lupa) (`scripts/`).

Part of [Lupa](https://github.com/lupa-dev/lupa).
