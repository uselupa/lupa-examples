<p align="center">
  <a href="https://github.com/uselupa/lupa">
    <picture>
      <source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/uselupa/lupa/main/docs/brand/lupa-wordmark-dark.svg">
      <img alt="Lupa" src="https://raw.githubusercontent.com/uselupa/lupa/main/docs/brand/lupa-wordmark-light.svg" height="56">
    </picture>
  </a>
</p>

<h1 align="center">Lupa — examples</h1>

<p align="center">
  <a href="https://github.com/uselupa/lupa-examples/actions/workflows/cicd.yml"><img alt="CI/CD" src="https://github.com/uselupa/lupa-examples/actions/workflows/cicd.yml/badge.svg?event=push"></a>
  <a href="LICENSE"><img alt="License: Apache 2.0" src="https://img.shields.io/badge/license-Apache%202.0-FF6B4A?style=flat-square"></a>
  <a href="https://github.com/uselupa/lupa-examples/releases/latest"><img alt="Latest release" src="https://img.shields.io/github/v/release/uselupa/lupa-examples?style=flat-square&color=1C0F23&label=release"></a>
  <a href="https://github.com/uselupa/lupa"><img alt="Part of Lupa" src="https://img.shields.io/badge/part%20of-Lupa-FFC857?style=flat-square"></a>
</p>

<p align="center"><i>Part of <a href="https://github.com/uselupa/lupa"><b>Lupa</b></a> — watch any line of a running program. No redeploy. No restart.</i></p>

---

Small programs to watch with Lupa: `plain-demo` (plain Java), `spring-demo` (Spring Boot 3.5 with the Lupa starter), `edge-cases` (hard-to-instrument Java methods), `bench` (what Lupa costs on a hot path), and `kotlin-demo` for Kotlin, and `python-demo`, `fastapi-demo`, `django-demo`, [`flask-demo`](flask-demo/README.md) for Python.

Check that everything builds:

    javac --release 17 -g -d /tmp/lupa-demo plain-demo/src/demo/*.java
    cd spring-demo && mvn -B package    # takes lupa-spring-boot-starter 0.42.0 from Maven Central

The end-to-end checks that run these against a real server live in [lupa](https://github.com/uselupa/lupa) (`scripts/`).

Part of [Lupa](https://github.com/uselupa/lupa).

---

<p align="center">
  <a href="https://github.com/uselupa/lupa">Lupa</a> ·
  <a href="https://github.com/uselupa/.github/blob/main/CONTRIBUTING.md">Contributing</a> ·
  <a href="https://github.com/uselupa/.github/blob/main/SECURITY.md">Security</a> ·
  <a href="https://github.com/uselupa/.github/blob/main/CODE_OF_CONDUCT.md">Code of conduct</a> ·
  <a href="LICENSE">Apache 2.0</a>
</p>
