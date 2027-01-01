package com.dinohorror.client.model;

import com.dinohorror.entity.VelociraptorEntity;
import net.minecraft.client.renderer.entity.model.EntityModel;
import net.minecraft.client.renderer.IVertexBuilder;
import net.minecraft.client.renderer.matrix.MatrixStack;
import net.minecraft.client.renderer.model.ModelRenderer;
import net.minecraft.util.math.MathHelper;

public class VelociraptorModel extends EntityModel<VelociraptorEntity> {
    private final ModelRenderer body;
    private final ModelRenderer chest;
    private final ModelRenderer neck;
    private final ModelRenderer head;
    private final ModelRenderer jaw;
    private final ModelRenderer tail1;
    private final ModelRenderer tail2;
    private final ModelRenderer leftArm;
    private final ModelRenderer rightArm;
    private final ModelRenderer leftLeg;
    private final ModelRenderer rightLeg;

    public VelociraptorModel() {
        this.textureWidth = 64;
        this.textureHeight = 64;

        body = new ModelRenderer(this, 0, 20);
        body.setRotationPoint(0.0F, 13.0F, 1.0F);
        body.addBox(-4.0F, -4.0F, -7.0F, 8, 8, 14);

        chest = new ModelRenderer(this, 0, 0);
        chest.setRotationPoint(0.0F, -1.0F, -5.0F);
        chest.addBox(-3.5F, -4.0F, -4.0F, 7, 7, 7);
        body.addChild(chest);

        neck = new ModelRenderer(this, 30, 0);
        neck.setRotationPoint(0.0F, -2.0F, -7.0F);
        neck.rotateAngleX = -0.42F;
        neck.addBox(-2.0F, -2.0F, -6.0F, 4, 4, 7);
        body.addChild(neck);

        head = new ModelRenderer(this, 0, 44);
        head.setRotationPoint(0.0F, -1.0F, -5.5F);
        head.addBox(-2.5F, -3.0F, -4.5F, 5, 5, 6);
        neck.addChild(head);

        jaw = new ModelRenderer(this, 24, 44);
        jaw.setRotationPoint(0.0F, 1.0F, -3.0F);
        jaw.addBox(-2.0F, 0.0F, -3.5F, 4, 2, 5);
        head.addChild(jaw);

        tail1 = new ModelRenderer(this, 38, 18);
        tail1.setRotationPoint(0.0F, 0.0F, 6.0F);
        tail1.addBox(-2.5F, -2.0F, 0.0F, 5, 5, 9);
        body.addChild(tail1);

        tail2 = new ModelRenderer(this, 42, 32);
        tail2.setRotationPoint(0.0F, 0.0F, 8.0F);
        tail2.addBox(-1.5F, -1.0F, 0.0F, 3, 3, 10);
        tail1.addChild(tail2);

        leftArm = new ModelRenderer(this, 0, 56);
        leftArm.setRotationPoint(3.0F, -1.0F, -6.0F);
        leftArm.addBox(-0.5F, 0.0F, -1.0F, 2, 5, 2);
        body.addChild(leftArm);

        rightArm = new ModelRenderer(this, 0, 56);
        rightArm.setRotationPoint(-3.0F, -1.0F, -6.0F);
        rightArm.addBox(-1.5F, 0.0F, -1.0F, 2, 5, 2);
        body.addChild(rightArm);

        leftLeg = new ModelRenderer(this, 12, 54);
        leftLeg.setRotationPoint(3.0F, 2.0F, 4.0F);
        leftLeg.addBox(-1.5F, 0.0F, -2.0F, 3, 8, 4);
        body.addChild(leftLeg);

        rightLeg = new ModelRenderer(this, 12, 54);
        rightLeg.setRotationPoint(-3.0F, 2.0F, 4.0F);
        rightLeg.addBox(-1.5F, 0.0F, -2.0F, 3, 8, 4);
        body.addChild(rightLeg);
    }

    @Override
    public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay,
                       float red, float green, float blue, float alpha) {
        body.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setRotationAngles(VelociraptorEntity entity, float limbSwing, float limbSwingAmount,
                                  float ageInTicks, float netHeadYaw, float headPitch) {
        head.rotateAngleY = netHeadYaw * ((float)Math.PI / 180F);
        head.rotateAngleX = -0.12F + headPitch * ((float)Math.PI / 180F);
        jaw.rotateAngleX = 0.08F;
        float speed = Math.min(1.0F, limbSwingAmount);
        leftLeg.rotateAngleX = MathHelper.cos(limbSwing * 0.9F) * 1.25F * speed;
        rightLeg.rotateAngleX = MathHelper.cos(limbSwing * 0.9F + (float)Math.PI) * 1.25F * speed;
        leftArm.rotateAngleX = -0.45F + leftLeg.rotateAngleX * 0.28F;
        rightArm.rotateAngleX = -0.45F + rightLeg.rotateAngleX * 0.28F;
        tail1.rotateAngleY = MathHelper.cos(ageInTicks * 0.12F) * 0.12F;
        tail2.rotateAngleY = MathHelper.cos(ageInTicks * 0.12F - 0.4F) * 0.16F;
        body.rotateAngleX = speed > 0.15F ? 0.08F : 0.0F;
        body.rotateAngleY = 0.0F;
        neck.rotateAngleX = -0.42F + MathHelper.sin(ageInTicks * 0.08F) * 0.035F;
        if (entity.isAggressive()) {
            jaw.rotateAngleX = 0.48F + MathHelper.sin(ageInTicks * 0.8F) * 0.08F;
            body.rotateAngleX = -0.12F;
            tail1.rotateAngleY *= 1.6F;
        } else if (speed < 0.05F) {
            body.rotateAngleX = MathHelper.sin(ageInTicks * 0.08F) * 0.025F;
            head.rotateAngleX += MathHelper.sin(ageInTicks * 0.05F) * 0.035F;
        }
    }

}