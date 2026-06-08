import os
import shutil

print("=== Test WordCount CombineFileInputFormat ===\n")

JAR_PATH = "target/SmallFileCombine.jar"
INPUT_DIR = "input"
OUTPUT_DIR = "output"

# Supprimer ancien output
if os.path.exists(OUTPUT_DIR):
    shutil.rmtree(OUTPUT_DIR)

print("🚀 Lancement du job...")

# Commande complète
cmd = f'hadoop jar {JAR_PATH} com.hatime.WordCountWithCombine {INPUT_DIR} {OUTPUT_DIR}'

os.system(cmd)

# Afficher résultat
print("\n" + "="*50)
print("RÉSULTAT FINAL :")
print("="*50)

if os.path.exists(f"{OUTPUT_DIR}/part-r-00000"):
    with open(f"{OUTPUT_DIR}/part-r-00000", "r", encoding="utf-8") as f:
        print(f.read())
else:
    print("Pas de résultat. Vérifie les erreurs ci-dessus.")