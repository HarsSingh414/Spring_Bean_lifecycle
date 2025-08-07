package org.example;


import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class EmployeeBean implements DisposableBean, InitializingBean {
    // if we are using class interface approach then we have to implements initializungbean and disposalbean
    static {
        System.out.println("bean loading");
    }
    public EmployeeBean(){
        System.out.println("bean instantiation");
    }
//    public void myXMLinit(){
//        System.out.println("resource allocation");
//    }
//    it is xml approach

//    --------------------------------------------------------------------------------------------

    // for using annotation approach we have to add java annotation jar or java aop jar
//    @PostConstruct
//    public void Anoatationinit(){
//        System.out.println("resource alloaction using annotation");
//    }
    public void test(){
        System.out.println("custom method");
    }
//    public void myXMLDestroy(){
//        System.out.println("resource de-allocation");
//    }
    //    it is xml approach

//    ----------------------------------------------------------------------------------------

//    @PreDestroy     // annotation approach
//    public void AnoatationDestroy(){
//        System.out.println("resource de- alloaction using annotation");
//    }

    @Override
    public void destroy() throws Exception {
        System.out.println("resource de- alloaction using annotation");  // class interface approach
    }

    @Override
    public void afterPropertiesSet() throws Exception {
     System.out.println("resource alloaction using annotation"); // class interface approach

    }
}
