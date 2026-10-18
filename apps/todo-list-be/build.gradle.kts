plugins {
  kotlin("multiplatform") version "2.3.20"
}

repositories {
  mavenCentral()
}

kotlin {
  jvmToolchain(21)

  compilerOptions {
    optIn.add("kotlin.js.ExperimentalJsExport")
  }

  js {
    binaries.library()
    browser()
    generateTypeScriptDefinitions()
  }

  sourceSets {
    jsMain {
      kotlin {
        srcDir("src/main/kotlin")
        srcDir("src/main/js-stubs")
        include("nl/project/todo_list_be/model/**", "jakarta/**")
      }
    }
  }
}

tasks.register<Copy>("generateTs") {
  dependsOn("compileDevelopmentLibraryKotlinJs")
  from(layout.buildDirectory.file("compileSync/js/main/developmentLibrary/kotlin/todo-list-be.d.ts"))
  into(rootProject.file("../../libs/core/todo-service"))
}
