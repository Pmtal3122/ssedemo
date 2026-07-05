package com.sse.ssedemo.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@CrossOrigin(origins = "*")
public class SseController {

    @GetMapping(value = "/sse", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter  sseEmitter() {
        SseEmitter sseEmitter = new SseEmitter();
        sseEmitter.onCompletion(() ->
                System.out.println("SSE completed"));

        sseEmitter.onTimeout(() ->
                System.out.println("SSE timed out"));

        sseEmitter.onError(error ->
                System.out.println("SSE error: " + error.getMessage()));
        new Thread(() -> {emit(sseEmitter);}).start();
        return sseEmitter;
    }

    private void emit(SseEmitter emitter) {
        try {
           for(int i=0; i<10; i++) {
               Thread.sleep(1000);
               emitter.send(
                       SseEmitter.event()
                               .name("message")
                               .data(i+1)
               );
           }

            emitter.complete();
        } catch (Exception e) {
            emitter.completeWithError(e);
        }
    }

}
