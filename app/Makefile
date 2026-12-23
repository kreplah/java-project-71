install:
	./gradlew installDist

run-dist:
	./build/install/app/bin/app src/test/resources/file1.json src/test/resources/file2.json

test:
	./gradlew test

check:
	./gradlew check

.PHONY: build lint

lint:
	./gradlew spotlessCheck


