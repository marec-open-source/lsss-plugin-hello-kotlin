# Hello Kotlin LSSS plugin

This project demonstrates a very simple LSSS plugin implemented in Kotlin.

## Preparations

Set the environment variable `LSSS_SOURCE_DIR` to the directory where the
[LSSS source code](https://github.com/marec-open-source/lsss)
is checked out, and execute:

```shell
./gradlew prepareLsssSourceDir
```

## Running LSSS from this project

For running LSSS from this project, execute:

```shell
./gradlew runLsss
```

## Building the plugin distribution zip

For building the plugin zip file, execute:

```shell
./gradlew distZip
```

The result is `build/distributions/lsssPluginHelloKotlin.zip`.

## Installing the plugin in LSSS

For installing the plugin in LSSS, unzip `lsssPluginKotlin.zip`
in `$HOME/.ApplicationData/lsss/plugins`.
After unzipping the plugin jar file should be located at
`$HOME/.ApplicationData/lsss/plugins/helloKotlin/lib/lsssPluginHelloKotlin.jar`.
