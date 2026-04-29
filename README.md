# Apache Camel

I had more important stuff to do, so I procrastinated and played around a bit with [Apache Camel][camel]...

It was a little bit of a PITA to get working, as I - lo and behold - haven't used Maven before. But now
it works and builds a runnable Docker image.

## Route

There's one test "route", a timer that ticks every 1000 millisecond. It logs a string to the console.

## Docker image

It's a multi-stage build that creates a runnable image. 

- Build like this: `demo > docker build -t integration:latest .`
- Run: `demo > docker run -it --rm integration:latest`

[camel]: https://camel.apache.org/