package cn.edu.shmtu.qhzj.controller.rag;

import cn.edu.shmtu.qhzj.enumerate.ResponseCode;
import cn.edu.shmtu.qhzj.pojo.Response;
import cn.edu.shmtu.qhzj.service.rag.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class RagController {

    private final ChatService chatService;

    @Autowired
    public RagController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/ask")
    public Response<String> query(@RequestParam String question) {

        String answer = chatService.query(question);
        return Response.success(ResponseCode.SUCCESS, "success",answer);

    }
}
