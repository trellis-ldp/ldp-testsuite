# Test Suite for the Linked Data Platform 1.0

![Build Status](https://github.com/trellis-ldp/ldp-testsuite/workflows/GitHub%20CI/badge.svg)

This project is a fork of the [W3C LDP testsuite](http://w3c.github.io/ldp-testsuite).


## Running the test suite

The test suite requires Java 21 or later.

    mvn package
    java -jar target/ldp-testsuite-*-shaded.jar --server http://localhost:8080/container/ --basic

Use `--help` to list the available options.

JSON-LD responses may use any JSON-LD 1.1 features. JSON-LD requests use the expanded form, which is valid for both
JSON-LD 1.0 and 1.1 servers.
