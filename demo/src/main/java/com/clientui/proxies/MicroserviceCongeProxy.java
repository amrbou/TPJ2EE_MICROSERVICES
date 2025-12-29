package com.clientui.proxies;

import com.clientui.beans.CongeBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
import java.util.Optional;

@FeignClient(name = "microservice-conge")
public interface MicroserviceCongeProxy {

    @GetMapping(value = "/conges")
    List<CongeBean> listConges();

    @GetMapping( value = "/conges/{id}")
    CongeBean getConge(@PathVariable("id") Long id);

}