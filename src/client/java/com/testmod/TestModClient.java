package com.testmod;


import com.testmod.screen.Canvas;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class TestModClient implements ClientModInitializer {
	private static Minecraft minecraft;
	private static Canvas canvas;

	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering



		HudElementRegistry.addFirst(ResourceLocation.parse("testmod"), new HudElement() {
			@Override
			public void render(GuiGraphics context, DeltaTracker tickCounter) {
				TestModClient.renderSetScreen(context, tickCounter);
			}
        });
		//HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, ResourceLocation.parse("testmod"), TestModClient::renderSetScreen);
	}

	private static void renderSetScreen(GuiGraphics graphics, DeltaTracker tickCounter){
		canvas = Canvas.getInstance();
		minecraft = Minecraft.getInstance();
		minecraft.setScreen(canvas);
	}

	private static void render(GuiGraphics context, DeltaTracker tickCounter){
		context.fill(0, 0, 10, 10, 0xFFFF0000);
	}

}