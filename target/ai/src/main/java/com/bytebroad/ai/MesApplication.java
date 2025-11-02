
/*
@(#) MesApplication.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyrigt 润建股份有限公司
@factory 000厂
*/
package com.bytebroad.ai;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
/**
 * Spring Boot启动类
 * 
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 * @factory 000厂
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.bytebroad.ai")
@MapperScan("com.bytebroad.ai.persistence.mapper")
public class MesApplication {
    /**
     * Spring Boot应用启动入口方法
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(MesApplication.class, args);
    }
}
        
