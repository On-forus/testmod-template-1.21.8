package com.testmod.service;

import com.testmod.Notification;
import com.testmod.SenderGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

public class NotificationService{

    public Notification.Response sendMessageRequest(Notification.Message request){
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9099).usePlaintext().build();
        SenderGrpc.SenderBlockingStub stub = SenderGrpc.newBlockingStub(channel);
        Notification.Response response = stub.sendMessage(request);

        channel.shutdown();
        return response;
    }


}
