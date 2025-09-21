package com.tengjiao.aicodehelper.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 健康检查控制器
 * 提供服务健康状态检查接口
 *
 * @author 沈鸣杰
 * @since 2025-09-21
 */
@RestController
@RequestMapping("/health")
public class HealthController {

    /**
     * 基础健康检查
     */
    @GetMapping
    public Mono<ResponseEntity<Map<String, Object>>> health() {
        return Mono.fromCallable(() -> {
            Map<String, Object> response = new HashMap<>();
            response.put("status", "UP");
            response.put("timestamp", LocalDateTime.now());
            response.put("service", "ai-code-helper");
            response.put("version", "1.0.0");
            
            return ResponseEntity.ok(response);
        });
    }

    /**
     * 详细健康检查
     */
    @GetMapping("/detailed")
    public Mono<ResponseEntity<Map<String, Object>>> detailedHealth() {
        return Mono.fromCallable(() -> {
            Map<String, Object> response = new HashMap<>();
            
            // 基本信息
            response.put("status", "UP");
            response.put("timestamp", LocalDateTime.now());
            response.put("service", "ai-code-helper");
            
            // 系统信息
            Map<String, Object> system = new HashMap<>();
            Runtime runtime = Runtime.getRuntime();
            system.put("javaVersion", System.getProperty("java.version"));
            system.put("osName", System.getProperty("os.name"));
            system.put("osVersion", System.getProperty("os.version"));
            system.put("availableProcessors", runtime.availableProcessors());
            system.put("freeMemory", runtime.freeMemory());
            system.put("totalMemory", runtime.totalMemory());
            system.put("maxMemory", runtime.maxMemory());
            system.put("usedMemory", runtime.totalMemory() - runtime.freeMemory());
            response.put("system", system);
            
            // 内存使用率
            double memoryUsage = (double) (runtime.totalMemory() - runtime.freeMemory()) / runtime.maxMemory() * 100;
            response.put("memoryUsagePercent", String.format("%.2f%%", memoryUsage));
            
            return ResponseEntity.ok(response);
        });
    }

    /**
     * 简单的 ping 接口
     */
    @GetMapping("/ping")
    public Mono<ResponseEntity<String>> ping() {
        return Mono.just(ResponseEntity.ok("pong"));
    }

    /**
     * 就绪检查 - 检查服务是否准备好接收请求
     */
    @GetMapping("/ready")
    public Mono<ResponseEntity<Map<String, Object>>> ready() {
        return Mono.fromCallable(() -> {
            Map<String, Object> response = new HashMap<>();
            
            // 这里可以添加具体的就绪检查逻辑
            // 比如检查数据库连接、外部服务连接等
            boolean isReady = checkReadiness();
            
            response.put("ready", isReady);
            response.put("timestamp", LocalDateTime.now());
            
            if (isReady) {
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(503).body(response);
            }
        });
    }

    /**
     * 存活检查 - 检查服务是否还活着
     */
    @GetMapping("/live")
    public Mono<ResponseEntity<Map<String, Object>>> live() {
        return Mono.fromCallable(() -> {
            Map<String, Object> response = new HashMap<>();
            response.put("alive", true);
            response.put("timestamp", LocalDateTime.now());
            
            return ResponseEntity.ok(response);
        });
    }

    /**
     * 检查服务就绪状态
     */
    private boolean checkReadiness() {
        try {
            // 这里可以添加具体的就绪检查逻辑
            // 例如：
            // - 检查数据库连接
            // - 检查 AI 服务连接
            // - 检查必要的配置是否加载
            
            return true; // 暂时返回 true，可以根据实际需求调整
        } catch (Exception e) {
            return false;
        }
    }
}