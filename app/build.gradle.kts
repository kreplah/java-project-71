plugins {
    id("java")
    application
    id("com.diffplug.spotless") version "8.1.0"
    jacoco
}

group = "hexlet.code"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

spotless {
    java {
        importOrder()
        removeUnusedImports()
        googleJavaFormat().aosp()
        formatAnnotations()
        leadingTabsToSpaces(4)
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("info.picocli:picocli:4.7.6")
    implementation("tools.jackson.core:jackson-databind:3.0.0")
    implementation("tools.jackson.dataformat:jackson-dataformat-yaml:3.0.0")
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport) // формирование отчёта сразу после тестов
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    reports {
        xml.required.set(true)
        html.required.set(true) // отчёт в браузере (app/build/reports/jacoco/test/html/index.html)
    }
}

tasks.jacocoTestCoverageVerification {
    violationRules {
        rule {
            limit {
                minimum = "0.80".toBigDecimal() // минимальный порог покрытия (80%)
            }
        }
    }
}

tasks.check {
    dependsOn(tasks.jacocoTestCoverageVerification) // запуск  проверкb порога при ./gradlew check
}

application {
    mainClass = "hexlet.code.App"
}