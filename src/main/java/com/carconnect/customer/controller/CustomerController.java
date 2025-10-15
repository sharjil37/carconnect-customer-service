package com.carconnect.customer.controller;

import java.security.Principal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.carconnect.customer.entity.Customer;
import com.carconnect.customer.model.CreateCarReq;
import com.carconnect.customer.model.CreateCustomerReq;
import com.carconnect.customer.model.CreateCustomerToCar;
import com.carconnect.customer.model.LoginUserReq;
import com.carconnect.customer.model.Request;
import com.carconnect.customer.model.Response;
import com.carconnect.customer.model.ShowCarResponse;
import com.carconnect.customer.repo.CustomerRepo;
import com.carconnect.customer.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customers")
public class CustomerController {

	@Autowired
    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping("/addCustomer")
    public ResponseEntity<Response> addCustomer(@Valid @RequestBody CreateCustomerReq req) {
        try {
            service.createCustomer(req);
            return ResponseEntity.ok(new Response("✅ Customer created successfully", "200"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new Response("⚠️ " + e.getMessage(), "400"));
        }
    }

    @GetMapping("/getAllCustomers")
    public List<Customer> getAll() {
        return service.getAllCustomers();
    }

    @GetMapping("/getCustomerById/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id, Principal principal) {
        return service.getCustomerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

//@RestController
//@RequestMapping("/customer")
//public class CustomerController {
//	
//	@Autowired
//	private CustomerRepo custRepo;
//	
//	@Autowired
//	private LoginUserRepo loginRepo;
//	
//	@Autowired
//	private RestTemplateBuilder builder;
//
//	
//	
//	@PostMapping("/registerUser")
//	@ResponseStatus(HttpStatus.OK)
//	public ResponseEntity<Response> registerUser(@RequestBody LoginUserReq user) {
//		    LoginUser loginUser = new LoginUser();
//		    loginUser.setUsername(user.getUsername());
//		    loginUser.setPassword(user.getPassword());
//
//		    Response resp = new Response();
//		    try {
//		        loginRepo.createUser(loginUser);
//		        resp.setresult("✅ User created successfully!");
//				resp.setResp("200");
//		    } catch (RuntimeException e) {
//		    	resp.setresult("⚠️ " + e.getMessage());
//				resp.setResp("400");
//		    }
//		    return new ResponseEntity<Response> (resp, HttpStatus.OK);
//		}
//	
//	@PostMapping("/addCustomer")
//	@ResponseStatus(HttpStatus.OK)
//	public ResponseEntity<Response> addCustomer(@RequestBody CreateCustomerReq req) {
//
//
//	    Response resp = new Response();
//	    try {
//	        Optional<LoginUser> userOpt = loginRepo.findByUsername(req.getUsername());
//	        if (userOpt.isEmpty()) {
//	            throw new RuntimeException("Invalid username");
//	        }
//
//	        LoginUser user = userOpt.get();
//
//	        // Prepare Car objects
//	        List<Car> cars = new ArrayList<>();
//	        if (req.getCars() != null) {
//	            for (CreateCarReq cr : req.getCars()) {
//	                if (cr != null) {
//	                    Car car = new Car();
//	                    car.setCarName(cr.getCarName());
//	                    car.setCarType(cr.getCarType());
//	                    car.setCarVariant(cr.getCarVariant());
//	                    car.setCost(cr.getCost());
//	                    car.setCarCompany(cr.getCarCompany());
//	                    cars.add(car);
//	                }
//	            }
//	        }
//
//	        // Create Customer
//	        custRepo.createCustomerForUser(
//	                user,
//	                req.getFirstName(),
//	                req.getLastName(),
//	                req.getContactNum(),
//	                cars
//	        );
//
//	        resp.setresult("✅ Customer created successfully!");
//	        resp.setResp("200");
//	    } catch (Exception e) {
//	        resp.setresult("⚠️ " + e.getMessage());
//	        resp.setResp("400");
//	    }
//
//	    return new ResponseEntity<>(resp, HttpStatus.OK);
//	}
//	
////	@PostMapping("/addCustomer")
////	@ResponseStatus(HttpStatus.OK)
////	public ResponseEntity<Response> addCustomer(@RequestBody CreateCustomerReq req) {
////		
////		Customer c = new Customer();
////		c.setFirstName(req.getFirstName());
////		c.setLastName(req.getLastName());
////		c.setCotactNum(req.getContactNum());
////		
////		
////		for(CreateCarReq cr : req.getCars()) {
////			if(cr != null) {
////			Car car = new Car();
////			car.setCarName(cr.getCarName());
////			car.setCarType(cr.getCarType());
////			car.setCarVariant(cr.getCarVariant());
////			car.setCost(cr.getCost());
////			car.setCarCompany(cr.getCarCompany());
////			c.addCar(car);
////			}
////			
////			
////			
////		}
////		
//////		c.setCar(carList);
////		
////		
////		
////		Response resp = new Response();
////		try {
////			Optional<LoginUser> user = loginRepo.findByUsername(req.getUsername());
////			if(user.isPresent()) {
////				c.setLoginUser(user.get());
////				custRepo.addCustomer(c);
////				resp.setresult("Success");
////				resp.setResp("200");
////			} else {
////				throw new RuntimeException("username is invalid");
////			}
////		} catch (Exception e) {
////			// TODO: handle exception
////			resp.setresult(e.getMessage());
////			resp.setResp("400");
////		}
////		
////		return new ResponseEntity<Response> (resp, HttpStatus.OK);
////		
////	}
//	
//	@GetMapping("/showCars")
//	@ResponseStatus(HttpStatus.OK)
//	public ResponseEntity<ShowCarResponse> addCar() {
//		
//			
//	RestTemplate restTemplate = this.builder.build();
//	ShowCarResponse resp = new ShowCarResponse();
//	List<CreateCarReq> cars = new ArrayList<>();
//	try {
//		CreateCarReq[] carsArray = restTemplate.getForObject(
//		        "http://localhost:8080/cars/getAllCars",
//		        CreateCarReq[].class);
//
//		cars = Arrays.asList(carsArray);
//		resp.setStatus("Success");
//		resp.setCarList(cars);
//
//		
//		return new ResponseEntity<ShowCarResponse> (resp, HttpStatus.OK);
//		} catch (Exception e) {
//		// TODO: handle exception
//			resp.setStatus("Error connecting to Car Service");
//			return new ResponseEntity<ShowCarResponse> (resp, HttpStatus.OK);
//		
//	}
//	
//	
//	
//}
//	
//	
////	@PostMapping("/addCar")
////	@ResponseStatus(HttpStatus.OK)
////	public ResponseEntity<Response> addCar(@RequestBody CreateCustomerToCar req) {
////		
////		Customer c = new Customer();
////		c.setFirstName(req.getFirstName());
////		c.setLastName(req.getLastName());
////		c.setCotactNum(req.getContactNum());
////	
////			Car car = new Car();
////			
////			CreateCarReq cr = req.getCars();
////			
////			car.setCarName(cr.getCarName());
////			car.setCarType(cr.getCarType());
////			car.setCarVariant(cr.getCarVariant());
////			car.setCost(cr.getCost());
////			car.setCarCompany(cr.getCarCompany());
////			
////			RestTemplate restTemplate = this.builder.build();
////			
////			
////			
////	
//////	c.setCar(carList);
////	
////	
////	
////	Response resp = new Response();
////	try {
////		Response res = restTemplate.postForObject("http://localhost:8080/test/addCar", cr, Response.class);
////		resp.setresult(res.getresult());
////		resp.setResp(res.getResp());
////		} catch (Exception e) {
////		// TODO: handle exception
////		resp.setresult("Failed");
////		resp.setResp("400");
////	}
////	
////	return new ResponseEntity<Response> (resp, HttpStatus.OK);
////	
////}
////	
//	@GetMapping("/showCustomer")
//	public ResponseEntity<List<CreateCustomerReq>> getAllCars() {
//	
//		List<CreateCustomerReq> custList = custRepo.getAllCustomers()
//			    .stream()
//			    .map(c -> {
//			        CreateCustomerReq cr = new CreateCustomerReq();
//			        cr.setFirstName(c.getFirstName());
//			        cr.setLastName(c.getLastName());
//			        cr.setContactNum(c.getCotactNum());
//
//			        List<CreateCarReq> carList = c.getCar().stream()
//			            .map(car -> {
//			                CreateCarReq carReq = new CreateCarReq();
//			                carReq.setCarCompany(car.getCarCompany());
//			                carReq.setCarName(car.getCarName());
//			                carReq.setCarType(car.getCarType());
//			                carReq.setCarVariant(car.getCarVariant());
//			                carReq.setCost(car.getCost());
//			                return carReq;
//			            })
//			            .toList();
//
//			        cr.setCars(carList);
//			        return cr;
//			    })
//			    .toList();
//		return new ResponseEntity<List<CreateCustomerReq>> (custList, HttpStatus.OK);
//		
//	}
//	
//}


