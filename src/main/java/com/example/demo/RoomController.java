package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    @PostMapping
    public String addRoom()
    {
        return "ROom added";
    }

    @GetMapping("/{id}")
    public String getRoomById(@PathVariable Long id)
    {
        return "Room fetch for id:"+id;
    }

    @GetMapping
    public String getRooms()
    {
        return "All rooms";
    }

}
