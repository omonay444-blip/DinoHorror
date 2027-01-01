package com.dinohorror.client.model;

import com.dinohorror.entity.VelociraptorEntity;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import net.minecraft.client.renderer.entity.model.EntityModel;
import net.minecraft.util.math.vector.Vector3f;
import net.minecraft.util.math.MathHelper;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/** Loads the imported CC0 mesh generated from the animated GLB in CI. */
public class VelociraptorModel extends EntityModel<VelociraptorEntity> {
    private static final String OBJ = "/assets/dinohorror/models/entity/velociraptor.obj";
    private final List<float[]> vertices = new ArrayList<>();
    private float gait;
    private float swing;
    private float age;
    private float aggression;

    public VelociraptorModel() {
        loadMesh();
    }

    private void loadMesh() {
        try (InputStream stream = VelociraptorModel.class.getResourceAsStream(OBJ)) {
            if (stream == null) throw new IllegalStateException("Missing imported velociraptor OBJ: " + OBJ);
            List<float[]> positions = new ArrayList<>();
            List<float[]> uvs = new ArrayList<>();
            List<float[]> normals = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, "UTF-8"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("v ")) {
                        String[] p = line.trim().split("\\s+");
                        positions.add(new float[]{Float.parseFloat(p[1]), Float.parseFloat(p[2]), Float.parseFloat(p[3])});
                    } else if (line.startsWith("vt ")) {
                        String[] p = line.trim().split("\\s+");
                        uvs.add(new float[]{Float.parseFloat(p[1]), Float.parseFloat(p[2])});
                    } else if (line.startsWith("vn ")) {
                        String[] p = line.trim().split("\\s+");
                        normals.add(new float[]{Float.parseFloat(p[1]), Float.parseFloat(p[2]), Float.parseFloat(p[3])});
                    } else if (line.startsWith("f ")) {
                        String[] p = line.trim().split("\\s+");
                        for (int i = 2; i < p.length - 1; i++) {
                            addVertex(p[1], positions, uvs, normals);
                            addVertex(p[i], positions, uvs, normals);
                            addVertex(p[i + 1], positions, uvs, normals);
                        }
                    }
                }
            }
        } catch (Exception e) {
            throw new IllegalStateException("Could not load velociraptor mesh", e);
        }
    }

    private void addVertex(String token, List<float[]> positions, List<float[]> uvs, List<float[]> normals) {
        String[] ix = token.split("/");
        float[] p = positions.get(Integer.parseInt(ix[0]) - 1);
        float[] uv = ix.length > 1 && !ix[1].isEmpty() ? uvs.get(Integer.parseInt(ix[1]) - 1) : new float[]{0, 0};
        float[] n = ix.length > 2 && !ix[2].isEmpty() ? normals.get(Integer.parseInt(ix[2]) - 1) : new float[]{0, 1, 0};
        vertices.add(new float[]{p[0], p[1], p[2], uv[0], uv[1], n[0], n[1], n[2]});
    }

    @Override
    public void render(MatrixStack stack, IVertexBuilder buffer, int light, int overlay,
                       float red, float green, float blue, float alpha) {
        stack.push();
        float bob = Math.abs(MathHelper.sin(swing * 0.8F)) * gait * 0.055F
            + MathHelper.sin(age * 0.09F) * (1.0F - gait) * 0.018F;
        stack.translate(0.0D, bob, 0.0D);
        stack.rotate(Vector3f.XP.rotation(-0.025F - gait * 0.10F - aggression * 0.10F));
        stack.rotate(Vector3f.YP.rotation(MathHelper.sin(age * 0.055F) * 0.025F));
        stack.scale(0.055F, 0.055F, 0.055F);
        stack.translate(0.0D, -13.0D, 0.0D);
        net.minecraft.util.math.vector.Matrix4f matrix = stack.getLast().getMatrix();
        net.minecraft.util.math.vector.Matrix3f normalMatrix = stack.getLast().getNormal();
        for (float[] v : vertices) {
            float x = v[0], y = v[1], z = v[2];
            // Procedural secondary motion for the imported static mesh:
            // alternating leg stride and a flexible tail sway.
            float legWeight = MathHelper.clamp((9.0F - y) / 7.0F, 0.0F, 1.0F)
                * (Math.abs(z) < 6.0F ? 1.0F : 0.0F)
                * (Math.abs(x) > 0.35F ? 1.0F : 0.0F);
            float legPhase = swing * 0.8F + (x > 0.0F ? (float)Math.PI : 0.0F);
            z += MathHelper.sin(legPhase) * 1.15F * legWeight * gait;
            float tailWeight = MathHelper.clamp((Math.abs(z) - 5.0F) / 9.0F, 0.0F, 1.0F);
            x += MathHelper.sin(age * 0.16F + z * 0.22F) * tailWeight * tailWeight * 1.35F;
            float attackNod = aggression * MathHelper.sin(ageInAttackPhase()) * 0.08F;
            y += attackNod * MathHelper.clamp((y - 11.0F) / 7.0F, 0.0F, 1.0F);
            buffer.pos(matrix, x, y, z).color(red, green, blue, alpha)
                .tex(v[3], 1.0F - v[4]).overlay(overlay).lightmap(light)
                .normal(normalMatrix, v[5], v[6], v[7]).endVertex();
        }
        stack.pop();
    }

    private float ageInAttackPhase() { return age * 0.45F; }

    @Override
    public void setRotationAngles(VelociraptorEntity entity, float limbSwing, float limbSwingAmount,
                                  float ageInTicks, float netHeadYaw, float headPitch) {
        this.gait = Math.min(1.0F, limbSwingAmount);
        this.swing = limbSwing;
        this.age = ageInTicks;
        this.aggression = entity.isAggressive() ? 1.0F : 0.0F;
    }
}