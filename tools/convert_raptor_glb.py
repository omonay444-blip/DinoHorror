import os, sys
import numpy as np
import trimesh
from PIL import Image

src = sys.argv[1]
out_dir = "src/main/resources/assets/dinohorror"
os.makedirs(out_dir + "/models/entity", exist_ok=True)
os.makedirs(out_dir + "/textures/entity", exist_ok=True)

scene = trimesh.load(src, force="scene")
meshes = [g for g in scene.geometry.values() if isinstance(g, trimesh.Trimesh)]
if not meshes:
    raise RuntimeError("GLB contains no triangle mesh")
# Keep the textured source mesh intact. Concatenating meshes can silently
# replace the GLB material/UV data with a default visual, producing a wrong skin.
textured = [g for g in meshes
            if getattr(g.visual, "uv", None) is not None
            and getattr(getattr(g.visual, "material", None), "baseColorTexture", None) is not None]
if len(textured) != 1:
    raise RuntimeError("Expected exactly one UV-mapped textured raptor mesh; found %d" % len(textured))
combined = textured[0]
material = combined.visual.material
texture = material.baseColorTexture
# Preserve the source's fine skin detail, but shift the pale gray-brown scan
# toward a natural muted olive/brown predator palette. Keep near-white belly,
# teeth and claw regions pale instead of tinting them green.
from PIL import ImageEnhance
skin = texture.convert("RGB")
pixels = np.asarray(skin, dtype=np.float32)
luma = pixels[:,:,0] * 0.299 + pixels[:,:,1] * 0.587 + pixels[:,:,2] * 0.114
shade = np.clip((luma - 18.0) / 220.0, 0.0, 1.0)
tint = np.stack([
    luma * 1.10 + 13.0,
    luma * 1.00 + 12.0,
    luma * 0.78 + 7.0
], axis=-1)
# Retain a little of the original material hue and all its high-frequency detail.
pixels = np.clip(tint * 0.72 + pixels * 0.28, 0, 255)
pale = np.clip((luma - 185.0) / 55.0, 0.0, 1.0)[:,:,None]
pixels = pixels * (1.0 - pale * 0.82) + np.asarray(skin, dtype=np.float32) * (pale * 0.82)
texture = Image.fromarray(pixels.astype(np.uint8), "RGB")
texture.save(out_dir + "/textures/entity/velociraptor.png")

v = np.asarray(combined.vertices, dtype=np.float64)
uv = np.asarray(combined.visual.uv, dtype=np.float64)
n = np.asarray(combined.vertex_normals, dtype=np.float64)
faces = np.asarray(combined.faces, dtype=np.int64)
# Center horizontally, put feet on Y=0, and scale to Minecraft model units.
lo, hi = v.min(axis=0), v.max(axis=0)
scale = 28.0 / max(hi[0]-lo[0], hi[1]-lo[1], hi[2]-lo[2])
center_x = (lo[0] + hi[0]) * 0.5
center_z = (lo[2] + hi[2]) * 0.5
lines = ["# CC0 animated Velociraptor source mesh converted for Minecraft 1.16.5", "o Velociraptor"]
for x,y,z in v:
    lines.append("v %.6f %.6f %.6f" % ((x-center_x)*scale, (hi[1]-y)*scale, (z-center_z)*scale))
for u,w in uv:
    lines.append("vt %.6f %.6f" % (u, 1.0-w))
for x,y,z in n:
    lines.append("vn %.6f %.6f %.6f" % (x, -y, z))
# Reverse winding because Y is flipped above.
for face in faces:
    a,b,c = [int(q)+1 for q in face[::-1]]
    lines.append("f %d/%d/%d %d/%d/%d %d/%d/%d" % (a,a,a,b,b,b,c,c,c))
with open(out_dir + "/models/entity/velociraptor.obj", "w", encoding="utf-8") as f:
    f.write("\n".join(lines) + "\n")
print("Imported GLB:", len(v), "vertices,", len(faces), "triangles; texture", texture.size)
