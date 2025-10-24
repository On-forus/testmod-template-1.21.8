package com.testmod.widget;

import com.mojang.datafixers.FunctionType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ReloadableResourceManager;

public class Line {

    private final Font font;
    private final EditBox editBox;

    public Line() {
        this.font = getFont();
        this.editBox = createEditBox();
    }

    private Font getFont() {
        return new Font(new FunctionType<ResourceLocation, FontSet>() {
            @Override
            public FontSet apply(ResourceLocation resourceLocation) {
                return new FontSet(new TextureManager(new ReloadableResourceManager(PackType.CLIENT_RESOURCES)), resourceLocation);
            }
        }, true);
    }

    private EditBox createEditBox(){
       return new EditBox(Minecraft.getInstance().font, 40, 80, 120, 20, Component.translatable("text.cursor"));
    }

    public EditBox getEditBox(){
        return editBox;
    }


    public void clear(int size){
        // todo
    }

}
