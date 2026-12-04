FROM ubuntu:latest
LABEL authors="dalndev"

ENTRYPOINT ["top", "-b"]