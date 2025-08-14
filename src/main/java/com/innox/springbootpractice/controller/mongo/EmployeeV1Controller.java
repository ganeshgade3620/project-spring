    package com.innox.springbootpractice.controller.mongo;


    import com.innox.springbootpractice.model.mongo.EmployeeDocument;
    import com.innox.springbootpractice.service.EmployeeMongoServiceImpl;
    import org.slf4j.Logger;
    import org.slf4j.LoggerFactory;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    @RequestMapping("/employee")
    public class EmployeeV1Controller {

    private static final Logger logger= LoggerFactory.getLogger(EmployeeV1Controller.class);

        // Used to call methods from the EmployeeMongoService class, which handles employee data in MongoDB
        @Autowired
        private EmployeeMongoServiceImpl employeeMongoService;

        // API endpoint to return all employee documents from MongoDB
        @GetMapping("/all")
        public List<EmployeeDocument> getAll() {
            logger.info("Fetching all employees");
            return employeeMongoService.getAll();  // Call to service method
        }

        @PostMapping("/save")
        public boolean createModel(@RequestBody EmployeeDocument mymodel){
             employeeMongoService.saveModel(mymodel);
             return true;
        }

    }
