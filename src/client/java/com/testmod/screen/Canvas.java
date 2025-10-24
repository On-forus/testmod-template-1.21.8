package com.testmod.screen;

import com.testmod.Notification;
import com.testmod.service.NotificationService;
import com.testmod.widget.Line;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class Canvas extends Screen {

    private static final Canvas instance = new Canvas();
    private final Line line = new Line();
    private final NotificationService notificationService = new NotificationService();

    protected Canvas() {
        super(Component.empty());
    }

    @Override
    protected void init() {

        Button button = Button.builder(Component.translatable("Send"), new Button.OnPress() {
                            @Override
                            public void onPress(Button b) {
                                Canvas.this.minecraft.getToastManager().addToast(new SystemToast(SystemToast.SystemToastId.CHUNK_LOAD_FAILURE, Component.translatable("Good"), Component.translatable("Check CLI")));

                                Notification.Response response = notificationService.sendMessageRequest(Notification.Message.newBuilder()
                                        .setText(line.getEditBox().getValue())
                                        .build());
                                System.out.print("Response: " + response.toString());
                            }
                        }
                ).bounds(40, 40, 120, 20)
                .build();

        addRenderableWidget(line.getEditBox());
        addRenderableWidget(button);
    }

    public static Canvas getInstance() {
        return instance;
    }

}
