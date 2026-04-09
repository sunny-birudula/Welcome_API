package com.BhavanaCollege.Mobile.Controller;

import com.BhavanaCollege.Mobile.Entity.Mobile;
import com.BhavanaCollege.Mobile.Service.MobileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller// its a controller layer class
public class MobileController {
    @Autowired
    public MobileService mobileService;

        @PostMapping("/inserting")
    public Mobile save(Mobile mobile) {
            String save = mobileService.save(mobile);
            return mobile;
        }

        @GetMapping("gettingData/{id}")
    public ResponseEntity<Mobile>  gettingmobile(@PathVariable Integer id){
            Mobile mobile = mobileService.getMobile(id);
            return new ResponseEntity<>(HttpStatus.FOUND);
        }
}
