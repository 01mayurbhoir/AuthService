package com.example.authservice.serializer;

import java.util.Map;

import com.example.authservice.eventProducer.UserInfoEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Serializer;

public class UserInfoSerializer implements Serializer<UserInfoEvent> {
    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {

    }

    @Override
    public byte[] serialize(String s, UserInfoEvent userInfoEvent) {
        byte[] retVal= null;
        ObjectMapper objectMapper= new ObjectMapper();
        try{
            retVal= objectMapper.writeValueAsString(userInfoEvent).getBytes();
        }catch (Exception e){
            e.printStackTrace();
        }
        return retVal;

    }


    @Override
    public void close() {

    }
}

