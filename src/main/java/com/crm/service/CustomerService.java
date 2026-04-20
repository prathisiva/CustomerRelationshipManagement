package com.crm.service;


import com.crm.model.Designation;
import com.crm.model.Education;
import com.crm.repository.DesignationRepository;
import com.crm.repository.EducationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.crm.model.Customer;
import com.crm.repository.CustomerRepository;
import org.springframework.data.domain.Page;  // ✅ CORRECT
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;
    @Autowired
    private EducationRepository educationRepo;

    @Autowired
    private DesignationRepository designationRepo;

    public List<Education> getAllEducation() {
        return educationRepo.findAll();
    }

    public List<Designation> getAllDesignation() {
        return designationRepo.findAll();
    }

    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }
    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }


    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }
    public List<Customer> searchCustomers(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return repository.searchCustomers(keyword);
        }
        return repository.findAll();
    }
    public Customer save(Customer customer) {
        return repository.save(customer);
    }
    public Page<Customer> getCustomers(String keyword,
                                       Long educationId,
                                       Long designationId,
                                       int page) {

        Pageable pageable = PageRequest.of(page, 5);

        return repository.searchCustomers(keyword, educationId, designationId, pageable);
    }
    public Customer getCustomerById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }
    private final String UPLOAD_DIR = "uploads";

    public String saveImage(MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            return null;
        }

        Path uploadPath = Paths.get(UPLOAD_DIR);

        // SAFE: no exception if folder exists
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        Path filePath = uploadPath.resolve(filename);

        Files.copy(file.getInputStream(), filePath);

        return filename;
    }
}