FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY src ./src
COPY lib ./lib
COPY build.sh test.sh ./

RUN chmod +x ./build.sh ./test.sh && ./build.sh

ENTRYPOINT ["java", "-cp", "build/classes", "devopsquiz.DevOpsQuizApp"]
