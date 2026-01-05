package com.ds.soap.endpoint;

import com.ds.soap.marks.MarksRequest;
import com.ds.soap.marks.MarksResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class MarksEndpoint {

    private static final String NAMESPACE = "http://ds.com/marks";

    @PayloadRoot(namespace = NAMESPACE, localPart = "MarksRequest")
    @ResponsePayload
    public MarksResponse calculate(@RequestPayload MarksRequest request) {

        int total = request.getS1() + request.getS2()
                + request.getS3() + request.getS4()
                + request.getS5()+ request.getS6();

        float percentage = total / 6.0f;

        MarksResponse response = new MarksResponse();
        response.setSuccess("Mission Successfull!!");
        response.setTotal(total);
        response.setPercentage(percentage);

        return response;
    }
}
