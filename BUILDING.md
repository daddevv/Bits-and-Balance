# Building Bits and Balance 2.3.1

The active build targets Minecraft 26.2 on Fabric. The `neoforge/` directory is
retained for history, but Gradle does not configure or ship it.

## Arch Linux setup

Install Java 25 and the standard development utilities. Do not install the
system Gradle package; this repository's wrapper supplies Gradle 9.5.1.

```bash
sudo pacman -Syu --needed jdk25-openjdk git unzip
```

Select Java 25 globally:

```bash
sudo archlinux-java set java-25-openjdk
source /etc/profile
java -version
javac -version
```

Alternatively, select it only in the current shell:

```bash
export JAVA_HOME=/usr/lib/jvm/java-25-openjdk
export PATH="$JAVA_HOME/bin:$PATH"
java -version
javac -version
```

## Build

```bash
cd /home/bobbitt/projects/Bits-and-Balance
chmod +x gradlew
./gradlew --stop
./gradlew --version
./gradlew --refresh-dependencies :fabric:genSources
./gradlew :fabric:validateAccessWidener
./gradlew :fabric:build
```

`./gradlew --version` must report Gradle 9.5.1 running on Java 25. The release
artifact is `fabric/build/libs/bitsandbalance-fabric-2.3.1.jar`.

Use these additional checks during development:

```bash
./gradlew :fabric:runClient
./gradlew :fabric:runClientQuickPlay
./gradlew :fabric:runServer
./gradlew verifyCurseForgeSafety
```

Jade and JEI are optional and are not bundled. Enable both only for a
development smoke test:

```bash
./gradlew -Penable_jade_runtime=true -Penable_jei_runtime=true :fabric:runClient
```

## IntelliJ IDEA

Optionally install IntelliJ:

```bash
sudo pacman -S --needed intellij-idea-community-edition
```

Open the repository as a Gradle project. Choose **Gradle wrapper** as the
distribution and `/usr/lib/jvm/java-25-openjdk` for both the project SDK and
the Gradle JVM.
