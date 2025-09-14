package com.example.usermanager;

import com.newrelic.api.agent.NewRelic;
import com.newrelic.api.agent.Trace;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.newrelic.api.agent.NewRelic;
import com.example.usermanager.jmx.UserStats;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;
import com.newrelic.api.agent.Trace;
import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;
@Component
public class DebugRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("DebugRunner is running...");
       // Add MBean registration without affecting your logic
        try {
            MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
            ObjectName name = new ObjectName("com.example.usermanager.jmx:type=UserStats");
            UserStats mbean = new UserStats();
            mbs.registerMBean(mbean, name);
            System.out.println(":white_check_mark: UserStats MBean registered.");
        } catch (Exception e) {
            System.err.println(":x: Failed to register MBean: " + e.getMessage());
        }
        // :repeat: This line remains untouched from your original code
        runBackgroundTask();
    }
    @Trace(dispatcher = true)
    public void runBackgroundTask() {
        System.out.println(":arrow_forward: Debug background task started");
        try {
            Thread.sleep(2000); // example task
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(":white_check_mark: Debug background task completed");
    }
}







