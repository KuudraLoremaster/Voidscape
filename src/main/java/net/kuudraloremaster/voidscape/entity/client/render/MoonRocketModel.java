package net.kuudraloremaster.voidscape.entity.client.render;

import net.kuudraloremaster.voidscape.entity.vehicle.MoonRocketEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class MoonRocketModel<T extends Entity> extends HierarchicalModel<MoonRocketEntity> {
	private final ModelPart MoonRocket;
	private final ModelPart window;
	private final ModelPart rocket;
	private final ModelPart body;
	private final ModelPart cone;
	private final ModelPart nozzle;
	private final ModelPart west_fin;
	private final ModelPart east_fin;
	private final ModelPart north_fin;
	private final ModelPart south_fin;

	public MoonRocketModel(ModelPart root) {
		this.MoonRocket = root.getChild("MoonRocket");
		this.window = this.MoonRocket.getChild("window");
		this.rocket = this.MoonRocket.getChild("rocket");
		this.body = this.rocket.getChild("body");
		this.cone = this.rocket.getChild("cone");
		this.nozzle = this.rocket.getChild("nozzle");
		this.west_fin = this.nozzle.getChild("west_fin");
		this.east_fin = this.nozzle.getChild("east_fin");
		this.north_fin = this.nozzle.getChild("north_fin");
		this.south_fin = this.nozzle.getChild("south_fin");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition MoonRocket = partdefinition.addOrReplaceChild("MoonRocket", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition window = MoonRocket.addOrReplaceChild("window", CubeListBuilder.create().texOffs(43, 16).addBox(0.0F, -2.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -12.0F, 0.0F));

		PartDefinition rocket = MoonRocket.addOrReplaceChild("rocket", CubeListBuilder.create(), PartPose.offset(3.0F, 9.0F, -3.0F));

		PartDefinition body = rocket.addOrReplaceChild("body", CubeListBuilder.create().texOffs(11, 42).addBox(-3.0F, -7.5F, -3.0F, 6.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -18.5F, 3.0F));

		PartDefinition cone = rocket.addOrReplaceChild("cone", CubeListBuilder.create().texOffs(-6, 40).addBox(-3.0F, 2.9167F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(2, 22).addBox(-2.5F, 1.9167F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 60).addBox(-1.5F, 0.9167F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(22, 25).addBox(-1.0F, -0.0833F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(1, 50).addBox(-0.5F, -4.0833F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(2, 28).addBox(-1.0F, -6.0833F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -28.9167F, 3.0F));

		PartDefinition nozzle = rocket.addOrReplaceChild("nozzle", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition west_fin = nozzle.addOrReplaceChild("west_fin", CubeListBuilder.create().texOffs(56, 0).addBox(-2.5F, -2.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-2.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-1.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-1.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, -11.0F, 3.5F));

		PartDefinition east_fin = nozzle.addOrReplaceChild("east_fin", CubeListBuilder.create().texOffs(56, 0).addBox(-1.5F, -2.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-1.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5F, -11.0F, 3.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition north_fin = nozzle.addOrReplaceChild("north_fin", CubeListBuilder.create().texOffs(56, 0).addBox(0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-1.5F, -2.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-1.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -11.0F, -1.5F, 0.0F, 1.5708F, 0.0F));

		PartDefinition south_fin = nozzle.addOrReplaceChild("south_fin", CubeListBuilder.create().texOffs(56, 0).addBox(0.5F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-1.5F, -2.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-1.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 0).addBox(0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -11.0F, 7.5F, 0.0F, -1.5708F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public ModelPart getRocket() {
		return rocket;
	}

	public ModelPart getWindow() {
		return window;
	}

	@Override
	public ModelPart root() {
		return MoonRocket;
	}

	@Override
	public void setupAnim(MoonRocketEntity moonRocketEntity, float v, float v1, float v2, float v3, float v4) {

	}
}