
plugins {
    `java-library`
}

dependencies {
    implementation(project(":nebula-common"))
    implementation(project(":nebula-document"))
    implementation(project(":nebula-analysis"))
    implementation(project(":nebula-index"))
}
