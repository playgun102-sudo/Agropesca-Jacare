#!/usr/bin/env python3
"""Verificações estáticas do projeto Agropesca Jacaré (sem Minecraft/Gradle)."""
from pathlib import Path
import json
import re
import struct
import sys

ROOT = Path(__file__).resolve().parent
RES = ROOT / "src" / "main" / "resources"
errors = []
checks = []


def ok(message):
    checks.append(message)


def fail(message):
    errors.append(message)

# 1) JSON syntax and duplicate keys.
def no_duplicates(pairs):
    result = {}
    for key, value in pairs:
        if key in result:
            raise ValueError(f"chave duplicada: {key}")
        result[key] = value
    return result

json_files = sorted(RES.rglob("*.json"))
for path in json_files:
    try:
        json.loads(path.read_text(encoding="utf-8"), object_pairs_hook=no_duplicates)
    except Exception as exc:
        fail(f"JSON inválido {path.relative_to(ROOT)}: {exc}")
if not errors:
    ok(f"{len(json_files)} arquivos JSON válidos (sem chaves duplicadas)")

# 2) Main mod metadata.
mod_file = RES / "fabric.mod.json"
try:
    metadata = json.loads(mod_file.read_text(encoding="utf-8"))
    if metadata.get("id") != "agropesca_jacare":
        fail("fabric.mod.json: id do mod não corresponde ao namespace esperado")
    if "br.com.agropescajacare.AgropescaJacare" not in metadata.get("entrypoints", {}).get("main", []):
        fail("fabric.mod.json: entrypoint principal ausente")
    if "br.com.agropescajacare.client.AgropescaJacareClient" not in metadata.get("entrypoints", {}).get("client", []):
        fail("fabric.mod.json: entrypoint client ausente")
    if metadata.get("depends", {}).get("java") != ">=25":
        fail("fabric.mod.json: dependência Java não está em >=25")
    else:
        ok("metadados Fabric e entrypoints conferidos")
except Exception as exc:
    fail(f"não foi possível validar fabric.mod.json: {exc}")

# 3) Item model texture references.
for path in sorted((RES / "assets" / "agropesca_jacare" / "models" / "item").glob("*.json")):
    try:
        model = json.loads(path.read_text(encoding="utf-8"))
        for key, value in model.get("textures", {}).items():
            if not isinstance(value, str):
                continue
            namespace, _, asset = value.partition(":")
            if not asset:
                asset, namespace = namespace, "minecraft"
            if namespace == "agropesca_jacare":
                target = RES / "assets" / namespace / "textures" / (asset + ".png")
                if not target.is_file():
                    fail(f"textura referenciada ausente em {path.relative_to(ROOT)}: {value}")
    except Exception as exc:
        fail(f"falha lendo modelo {path.relative_to(ROOT)}: {exc}")
if not errors:
    ok("referências de texturas dos modelos de item conferidas")

# 4) Required resource files.
required = [
    RES / "assets/agropesca_jacare/sounds/banjo_riff.ogg",
    RES / "assets/agropesca_jacare/sounds.json",
    RES / "assets/agropesca_jacare/textures/entity/jacare.png",
    RES / "assets/agropesca_jacare/textures/entity/agropesca_hat.png",
    RES / "data/agropesca_jacare/fabric/biome_modifier/jacare_spawns.json",
]
for path in required:
    if not path.is_file() or path.stat().st_size == 0:
        fail(f"recurso obrigatório ausente/vazio: {path.relative_to(ROOT)}")
if not errors:
    ok("recursos essenciais presentes")

# 5) PNG signature and dimensions.
pngs = sorted((RES / "assets" / "agropesca_jacare").rglob("*.png"))
for path in pngs:
    data = path.read_bytes()
    if len(data) < 24 or data[:8] != b"\x89PNG\r\n\x1a\n":
        fail(f"PNG inválido: {path.relative_to(ROOT)}")
        continue
    width, height = struct.unpack(">II", data[16:24])
    if width < 1 or height < 1:
        fail(f"dimensão PNG inválida: {path.relative_to(ROOT)}")
if not errors:
    ok(f"{len(pngs)} texturas PNG com cabeçalho e dimensões válidos")

# 6) Sound event points to an existing OGG.
try:
    sounds = json.loads((RES / "assets/agropesca_jacare/sounds.json").read_text(encoding="utf-8"))
    event = sounds.get("banjo_riff", {})
    sound_entries = event.get("sounds", [])
    if not any(entry.get("name") == "agropesca_jacare:banjo_riff" for entry in sound_entries if isinstance(entry, dict)):
        fail("sounds.json não aponta para agropesca_jacare:banjo_riff")
    ogg = RES / "assets/agropesca_jacare/sounds/banjo_riff.ogg"
    if ogg.is_file() and not ogg.read_bytes().startswith(b"OggS"):
        fail("banjo_riff.ogg não possui cabeçalho Ogg válido")
    if not errors:
        ok("evento e arquivo de áudio OGG conferidos")
except Exception as exc:
    fail(f"falha validando áudio: {exc}")

# 7) Biome modifier structure.
try:
    spawn = json.loads((RES / "data/agropesca_jacare/fabric/biome_modifier/jacare_spawns.json").read_text(encoding="utf-8"))
    expected = {"minecraft:river", "minecraft:swamp", "minecraft:mangrove_swamp"}
    if spawn.get("type") != "fabric:add_spawns":
        fail("modificador de bioma não usa fabric:add_spawns")
    if set(spawn.get("biomes", [])) != expected:
        fail("biomas de spawn não correspondem a rios, pântanos e manguezais")
    if not any(s.get("type") == "agropesca_jacare:jacare" and s.get("count") == 2 and s.get("weight") == 5 for s in spawn.get("spawners", [])):
        fail("entrada de spawn do Jacaré ausente ou fora do formato Fabric 26.4")
    if "minCount" in str(spawn) or "maxCount" in str(spawn):
        fail("spawn usa minCount/maxCount; Fabric 26.4 espera count")
    if not errors:
        ok("configuração de spawn natural conferida")
except Exception as exc:
    fail(f"falha validando spawn: {exc}")


# 8) Maven repository required by Fabric dependencies.
build_file = ROOT / "build.gradle"
build_text = build_file.read_text(encoding="utf-8")
if "https://maven.fabricmc.net/" not in build_text:
    fail("build.gradle não declara o Maven oficial do Fabric")
else:
    ok("repositório Maven oficial do Fabric declarado para resolver Loader/API")

# 9) CI workflow should build with the required Java toolchain.
workflow = ROOT / ".github" / "workflows" / "build.yml"
if not workflow.is_file():
    fail("workflow de compilação do GitHub Actions ausente")
else:
    workflow_text = workflow.read_text(encoding="utf-8")
    if "java-version: '25'" not in workflow_text or "gradle-version: '9.9.0'" not in workflow_text or "gradle --no-daemon clean build" not in workflow_text:
        fail("workflow de CI não configura Java 25, Gradle 9.9.0 e tarefa build")
    elif "!build/libs/*-sources.jar" not in workflow_text:
        fail("workflow de CI pode publicar o JAR de fontes em vez de apenas o mod instalável")
    else:
        ok("workflow de CI configura Java 25/Gradle 9.9 e publica somente o JAR instalável")

# 10) Java source sanity: referenced client layer class must be imported.
renderer = ROOT / "src/main/java/br/com/agropescajacare/client/renderer/JacareRenderer.java"
renderer_text = renderer.read_text(encoding="utf-8")
if "AgropescaJacareClient.JACARE_LAYER" in renderer_text and "import br.com.agropescajacare.client.AgropescaJacareClient;" not in renderer_text:
    fail("JacareRenderer.java referencia AgropescaJacareClient sem importar a classe")
else:
    ok("referências entre pacotes do renderizador conferidas")

# 11) Every Java source file must declare a package matching its folder.
java_root = ROOT / "src/main/java"
for java_file in sorted(java_root.rglob("*.java")):
    relative_parent = java_file.parent.relative_to(java_root)
    expected_package = ".".join(relative_parent.parts)
    source = java_file.read_text(encoding="utf-8")
    match = re.search(r"^package\s+([\w.]+);", source, re.MULTILINE)
    if not match or match.group(1) != expected_package:
        fail(f"pacote Java não corresponde à pasta: {java_file.relative_to(ROOT)} (esperado {expected_package})")
if not errors:
    ok("declarações de package Java correspondem à estrutura de pastas")

# 12) Imports internos precisam apontar para classes existentes.
known_classes = set()
for java_file in java_root.rglob("*.java"):
    source = java_file.read_text(encoding="utf-8")
    package_match = re.search(r"^package\s+([\w.]+);", source, re.MULTILINE)
    class_match = re.search(r"\b(?:class|interface|enum|record)\s+(\w+)", source)
    if package_match and class_match:
        known_classes.add(package_match.group(1) + "." + class_match.group(1))
for java_file in java_root.rglob("*.java"):
    source = java_file.read_text(encoding="utf-8")
    for imported in re.findall(r"^import\s+(br\.com\.agropescajacare\.[\w.]+);", source, re.MULTILINE):
        if imported not in known_classes:
            fail(f"import interno sem classe correspondente em {java_file.relative_to(ROOT)}: {imported}")
if not errors:
    ok("imports internos apontam para classes existentes")

# 13) Entity atlas dimensions and dedicated UV regions for the hat/banjo.
entity_texture = RES / "assets/agropesca_jacare/textures/entity/jacare.png"
try:
    image_data = entity_texture.read_bytes()
    width, height = struct.unpack(">II", image_data[16:24])
    model_source = (ROOT / "src/main/java/br/com/agropescajacare/client/model/JacareModel.java").read_text(encoding="utf-8")
    if (width, height) != (128, 64):
        fail(f"atlas da entidade deveria ser 128x64, encontrado {width}x{height}")
    if "LayerDefinition.create(mesh, 128, 64)" not in model_source:
        fail("JacareModel não declara o tamanho 128x64 do atlas")
    for uv in ("texOffs(80, 0)", "texOffs(80, 20)", "texOffs(80, 36)", "texOffs(80, 44)"):
        if uv not in model_source:
            fail(f"região UV dedicada ausente no modelo: {uv}")
    if not errors:
        ok("atlas 128x64 e regiões UV do chapéu/banjo conferidos")
except Exception as exc:
    fail(f"falha validando atlas da entidade: {exc}")

# 14) Mob type must provide attributes, ground spawn placement and client renderers.
entities_source = (ROOT / "src/main/java/br/com/agropescajacare/registry/ModEntities.java").read_text(encoding="utf-8")
client_source = (ROOT / "src/main/java/br/com/agropescajacare/client/AgropescaJacareClient.java").read_text(encoding="utf-8")
for token in ("defaultAttributes(JacareEntity::createAttributes)", "spawnPlacement(SpawnPlacementType.ON_GROUND", "Heightmap.Types.MOTION_BLOCKING_NO_LEAVES"):
    if token not in entities_source:
        fail(f"registro da entidade sem configuração esperada: {token}")
for token in ("ModEntities.JACARE", "ModEntities.PINGA_PROJECTILE", "ModEntities.AGUA_PROJECTILE"):
    if token not in client_source:
        fail(f"renderizador não registrado para: {token}")
if not errors:
    ok("atributos, posicionamento de spawn e três renderizadores conferidos")

# 15) Transformation lifecycle: projectile hit, water reset and persistent NBT state.
entity_source = (java_root / "br/com/agropescajacare/entity/JacareEntity.java").read_text(encoding="utf-8")
pinga_source = (java_root / "br/com/agropescajacare/entity/PingaProjectile.java").read_text(encoding="utf-8")
agua_source = (java_root / "br/com/agropescajacare/entity/AguaProjectile.java").read_text(encoding="utf-8")
for token in ("this.isAgropesca() && this.isInWaterOrBubble()", 'tag.putBoolean("AgropescaState"', 'tag.getBoolean("AgropescaState")'):
    if token not in entity_source:
        fail(f"ciclo de transformação sem comportamento esperado: {token}")
if "jacare.setAgropesca(true)" not in pinga_source:
    fail("projétil de Pinga não transforma o Jacaré ao acertá-lo")
if "jacare.setAgropesca(false)" not in agua_source:
    fail("projétil de Água não reverte a transformação")
if not errors:
    ok("transformação por impacto, reversão por água e persistência NBT conferidas")

# 16) Banjo animation and sound cadence are intentionally aligned.
model_source = (java_root / "br/com/agropescajacare/client/model/JacareModel.java").read_text(encoding="utf-8")
if "armRight.xRot" not in model_source or "banjo.xRot" not in model_source:
    fail("animação de dedilhar e balanço do banjo ausente")
if "this.tickCount % 144 == 0" not in entity_source:
    fail("cadência de reprodução do banjo não está configurada para 144 ticks")
if not errors:
    ok("animação de dedilhar e repetição musical a cada 144 ticks conferidas")


# 17) Both throwable items must spawn their matching server-side projectile.
pinga_item = (java_root / "br/com/agropescajacare/item/PingaItem.java").read_text(encoding="utf-8")
agua_item = (java_root / "br/com/agropescajacare/item/AguaItem.java").read_text(encoding="utf-8")
for source, projectile, label in ((pinga_item, "PingaProjectile", "Pinga"), (agua_item, "AguaProjectile", "Água")):
    for token in (f"new {projectile}(player, level)", "level.addFreshEntity(projectile)", "stack.shrink(1)"):
        if token not in source:
            fail(f"item {label} não implementa corretamente: {token}")
if not errors:
    ok("itens Pinga e Água criam seus projéteis no servidor e consomem uma unidade")

# 18) Creative inventory entries and spawn egg reference.
items_source = (java_root / "br/com/agropescajacare/registry/ModItems.java").read_text(encoding="utf-8")
for token in ("ModEntities.JACARE", "CreativeModeTabs.SPAWN_EGGS", "CreativeModeTabs.INGREDIENTS", "CreativeModeTabs.TOOLS_AND_UTILITIES"):
    if token not in items_source:
        fail(f"registro de itens/ovo sem referência esperada: {token}")
if not errors:
    ok("ovo do Jacaré e itens adicionados às categorias criativas previstas")

# 19) Required item models and Portuguese translations.
assets = RES / "assets/agropesca_jacare"
for item_name in ("pinga", "agua", "banjo"):
    model = assets / "models/item" / f"{item_name}.json"
    if not model.is_file():
        fail(f"modelo de item ausente: {model.relative_to(ROOT)}")
lang_file = assets / "lang/pt_br.json"
try:
    translations = json.loads(lang_file.read_text(encoding="utf-8"))
    for key in ("item.agropesca_jacare.pinga", "item.agropesca_jacare.agua", "item.agropesca_jacare.jacare_spawn_egg", "entity.agropesca_jacare.jacare"):
        if key not in translations:
            fail(f"tradução pt_br ausente: {key}")
except Exception as exc:
    fail(f"falha validando traduções pt_br: {exc}")
if not errors:
    ok("modelos dos itens com modelo próprio e traduções pt_br conferidos")

print("VERIFICAÇÃO ESTÁTICA — AGROPESCA JACARÉ")
for item in checks:
    print(f"[OK] {item}")
for item in errors:
    print(f"[ERRO] {item}")
print(f"\nResultado: {len(checks)} verificações aprovadas; {len(errors)} erro(s).")
print("ATENÇÃO: isso não compila Java nem substitui o teste dentro do Minecraft.")
sys.exit(1 if errors else 0)
