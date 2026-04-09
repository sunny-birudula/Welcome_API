package com.BhavanaCollege.Mobile.Service;

import com.BhavanaCollege.Mobile.Entity.Mobile;
import com.BhavanaCollege.Mobile.Repository.MobileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MobileService {
    @Autowired
    private MobileRepo mobileRepo;


    public String save(Mobile mobile) {
        Mobile save = mobileRepo.save(mobile);
        if (save != null) {
            return "mobile saved";
        } else {
            return "mobile could not be saved";
        }
    }

    public Mobile getMobile(Integer id) {//fetching
        Mobile mobile = mobileRepo.findById(id).get();
        if (mobile != null) {
            return mobile;
        } else {
            return null;
        }

    }
}
