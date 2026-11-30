import java.util.Properties

val versionPropsFile = rootProject.file("android/version.properties")
val versionProps = Properties()
if (versionPropsFile.canRead()) {
    versionPropsFile.inputStream().use { versionProps.load(it) }
}

var currentCode = (versionProps.getProperty("VERSION_CODE") ?: "1").toInt()
val bumpCode = (project.findProperty("bumpedCode") as? String)?.toBoolean() == true
if (bumpCode) {
    currentCode += 1
    versionProps.setProperty("VERSION_CODE", currentCode.toString())
    versionPropsFile.outputStream().use { versionProps.store(it, null) }
}
