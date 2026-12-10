import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
	kotlin("jvm") version "2.4.21"
	kotlin("plugin.serialization") version "2.4.21"
	id("org.jetbrains.kotlinx.binary-compatibility-validator") version "0.18.2"
}

group = "com.parseapi"
version = "1.15.0"

repositories {
	mavenCentral()
}

dependencies {
	api(kotlin("stdlib", "2.2.21"))
	api("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
	api("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")
	testImplementation(kotlin("test"))
}

// JVM 11 bytecode so Android projects consume it without desugaring surprises.
kotlin {
	compilerOptions {
		// Preserve JVM method names used by already-compiled clients.
		moduleName.set("parseapi")
		languageVersion.set(KotlinVersion.KOTLIN_2_2)
		jvmTarget.set(JvmTarget.JVM_11)
	}
}

java {
	sourceCompatibility = JavaVersion.VERSION_11
	targetCompatibility = JavaVersion.VERSION_11
}

tasks.test {
	useJUnitPlatform()
 testLogging { exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL; events("failed") }
	systemProperty("parseapi.artifact.version", project.version.toString())
}

// Live smoke against the edge: gradle smoke (PARSEAPI_KEY in the env).
sourceSets {
	create("smoke") {
		kotlin.srcDir("smoke")
		compileClasspath += sourceSets.main.get().output + configurations.runtimeClasspath.get()
		runtimeClasspath += output + compileClasspath
	}
}

tasks.register<JavaExec>("smoke") {
	group = "verification"
	description = "Live smoke against the edge (PARSEAPI_KEY required)"
	classpath = sourceSets["smoke"].runtimeClasspath
	mainClass.set("SmokeKt")
}
