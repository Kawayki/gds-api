package com.csg.api;

import com.csg.auth.service.AuthUserService;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;


@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = ApiApplication.class)
@ComponentScan(basePackages = "com.csg")
class ApplicationTests {


    @Autowired
    private AuthUserService authUserService;



    @Test
    public void Test(){
        System.out.println("test");
    }




}
