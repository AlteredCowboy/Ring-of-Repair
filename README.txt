Ring of Repair - NeoForge mod for Minecraft 26.1.2 (All the Mods 11)

BUILD (needs JDK 25):  ./gradlew build     (Windows: gradlew.bat build)
OUTPUT: build/libs/ringofrepair-1.0.0.jar
Drop the jar into the mods folder of your ATM11 instance (and the server's mods folder if you play multiplayer).

SPEED: after first launch edit config/ringofrepair-common.toml
  repairIntervalTicks (10 = twice a second), repairAmount (durability per pulse)
Recipe: data/ringofrepair/recipe/ring_of_repair.json

NO LOCAL BUILD (e.g. Windows Smart App Control blocks Gradle/Java):
1. Make a free GitHub account, create a new repository, and upload ALL files from this folder
   (including the hidden .github folder - use "Add file > Upload files" and drag the whole folder contents).
2. Open the repo's "Actions" tab, wait for "Build Ring of Repair" to finish (green check).
3. Click the run, scroll to "Artifacts", download ringofrepair-jar, unzip it, put the .jar in your mods folder.
