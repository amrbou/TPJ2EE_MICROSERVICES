package com.clientui.proxies;

import com.clientui.beans.EmployeeBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "microservice-employee", url = "http://localhost:9001")
public interface MicroserviceEmployeeProxy {

    @GetMapping("/employees")
    List<EmployeeBean> listeDesEmployees();

    @GetMapping("/employees/{id}")
    EmployeeBean recupererUnEmployee(@PathVariable("id") int id);
}
