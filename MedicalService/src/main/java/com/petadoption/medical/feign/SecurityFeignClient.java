package com.petadoption.medical.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "SecurityService")
public interface SecurityFeignClient {
    
    @GetMapping("/security/authorize")
    boolean authorize(@RequestHeader("Authorization") String token,
                      @RequestHeader("Role") String role);

}
