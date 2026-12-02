# IDEAlize

Generate intellij project configuration files detached from your build tool.
You can't get hit by a supply chain attack if you cut the supply chain.

## What it does

- Point it to your build script
- It reads and resolves/materialize all dependencies
- It renders the .iml file, modules.xml, libraries/*.xml and misc.xml

## Requirements

It runs on [jbang][jbang]

[jbang]: https://jbang.dev/

## Usage

> $ jbang idealize@sombriks/idealize [_OPTIONS_] _BUILD-SCRIPT_

Use `-pr` or `--project-root` to choose the directory where generated project
files will be placed. By default, it is the current working directory.

```bash
jbang idealize@sombriks/idealize --project-root path/to/my-project pom.xml
```

Use `-f` or `--force` to overwrite existing files in `.idea` folder.

```bash
jbang idealize@sombriks/idealize --force build.gradle
```

Digest Gradle:

```bash
jbang idealize@sombriks/idealize build.gradle
```

Digest maven:

```bash
jbang idealize@sombriks/idealize pom.xml
```

Digest jbang:

```bash
jbang idealize@sombriks/idealize JbangScriptName.java
```

A nice `.idea` folder will appear and intellij will be happy.

## Roadmap

- [X] digest jbang scripts
- [ ] digest gradle builds
- [ ] digest maven builds
- [ ] borg mode, create jbang roots from other tools

## Motivation

I needed to debug [a thing][hello-javafx].

[hello-javafx]: https://github.com/sombriks/hello-javafx

## Noteworthy

- [Jbang catalogs][catalogs] are extremely powerful

[catalogs]: https://www.jbang.dev/documentation/jbang/latest/publishing-app-catalogs.html
