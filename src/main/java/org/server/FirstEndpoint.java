package org.server;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RequestMapping("/api/v1")
@RestController
public class FirstEndpoint {

    @PostMapping("/hash")
    public HashCodeDto getHashCode(@RequestBody UserDto userDto) {
        return new HashCodeDto(userDto.hashCode(), LocalDateTime.now());
    }


}
