
plugins {
    `java-library`
}

dependencies {
    implementation(project(":nebula-common"))
    implementation(project(":nebula-document"))
    implementation(project(":nebula-analysis"))
    implementation(project(":nebula-index"))
    implementation(project(":nebula-storage"))
    implementation(project(":nebula-ingest"))
    implementation(project(":nebula-query"))
    implementation(project(":nebula-ranking"))
    implementation(project(":nebula-engine"))
}
