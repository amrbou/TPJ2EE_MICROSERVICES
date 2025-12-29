package com.clientui.controller;

import com.clientui.beans.EmployeeBean;
import com.clientui.proxies.MicroserviceEmployeeProxy;
import com.clientui.proxies.MicroserviceCongeProxy;
import com.clientui.beans.CongeBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class ClientController {

    @Autowired
    private MicroserviceEmployeeProxy employeeProxy;

    @Autowired
    private MicroserviceCongeProxy congeProxy;

    @RequestMapping("/details-conge/{id}")
    public String detailsConge(Model model, @PathVariable long id){
        CongeBean conge = congeProxy.getConge(id);
        model.addAttribute("conge", conge);
        return "DetailsConge";
    }

    @RequestMapping("/")
    public String accueil(Model model) {
        List<EmployeeBean> employees = employeeProxy.listeDesEmployees();
        List<CongeBean> conges = congeProxy.listConges();
        model.addAttribute("employees", employees);
        model.addAttribute("conges", conges);

        return "Accueil";
    }

    @RequestMapping("/details-employee/{id}")
    public String ficheEmployee(@PathVariable int id, Model model) {
        EmployeeBean employee = employeeProxy.recupererUnEmployee(id);
        model.addAttribute("employee", employee);
        return "FicheEmployee";
    }
}
