package com.crm.controller;

import com.crm.model.Customer;
import com.crm.service.CustomerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService service;






    @GetMapping("/editCustomer/{id}")
    public String editCustomer(@PathVariable Long id, Model model) {
        Customer customer = service.getCustomerById(id);
        model.addAttribute("customer", customer);
        return "customer-form";
    }

    @GetMapping("/deleteCustomer/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        service.deleteCustomer(id);
        return "redirect:/customers";
    }
    @GetMapping("/customers/search")
    public String listCustomers(@RequestParam(required = false) String keyword, Model model) {
        List<Customer> customers = service.searchCustomers(keyword);
        model.addAttribute("customers", customers);
        model.addAttribute("keyword", keyword);
        return "customer-list";
    }
    @GetMapping("/customers")
    public String listCustomers(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long educationId,
            @RequestParam(required = false) Long designationId,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Page<Customer> customers =
                service.getCustomers(keyword, educationId, designationId, page);

        model.addAttribute("customers", customers.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", customers.getTotalPages());

        model.addAttribute("educationList", service.getAllEducation());
        model.addAttribute("designationList", service.getAllDesignation());

        model.addAttribute("keyword", keyword);
        model.addAttribute("educationId", educationId);
        model.addAttribute("designationId", designationId);

        return "customer-list";
    }
    @PostMapping("/saveCustomer")
    public String saveCustomer(@ModelAttribute Customer customer,
                               @RequestParam("imageFile") MultipartFile file) throws IOException {

        String fileName = service.saveImage(file);

        customer.setImageName(fileName);

        service.save(customer);

        return "redirect:/customers";
    }
    @GetMapping("/customer-form")
    public String showForm(Model model) {

        model.addAttribute("customer", new Customer());

        model.addAttribute("educationList", service.getAllEducation());
        model.addAttribute("designationList", service.getAllDesignation());

        return "customer-form";
    }
    @GetMapping("/customer/profile/{id}")
    public String customerProfile(@PathVariable Long id, Model model) {

        Customer customer = service.getCustomerById(id);

        model.addAttribute("customer", customer);

        return "customer-profile";
    }
}