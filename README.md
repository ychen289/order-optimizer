# Packing Trial (safe/demo)

This repository is a trial/demo version of a packing optimization + recommendation system.
Sensitive details (product dimensions, API keys) are intentionally omitted.

To run:
1. Copy `.env.example` to `.env` and set values if you want to enable OpenAI.
2. Build:
   mvn clean package
3. Run:
   java -jar target/packing-trial-0.1.0.jar
or
   docker-compose up --build
