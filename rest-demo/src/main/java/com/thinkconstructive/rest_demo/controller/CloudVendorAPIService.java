package com.thinkconstructive.rest_demo.controller;

import com.thinkconstructive.rest_demo.model.model.CloudVendor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorAPIService {

    CloudVendor cloudVendor;
    //get method
    @GetMapping("{vendorId}")
    public CloudVendor getCloudVendorDetails(String vendorId){
        return cloudVendor;
    }

    @PostMapping
    public String newCloudVendor(@RequestBody CloudVendor cloudvendor){

        this.cloudVendor = cloudvendor;
        return "Cloud Vendor created successfully";
    }

    @PutMapping("{vendorId}")
    public String updateCloudVendor(@RequestBody CloudVendor cloudVendor){
        this.cloudVendor = cloudVendor;
        return "Cloud vendor updated successfully";
    }

    @DeleteMapping("{vendorId}")
    public String deleteCloudVendor(String vendorId){
        this.cloudVendor =null;
        return "Cloud vendor deleted successfully";
    }


}
