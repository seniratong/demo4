package com.example.demo.entity;

/**
 * 学生实体类
 * 对应第5周任务：JavaBean / 实体类创建
 */
public class Student {

    // 学生属性
    private String id;      // 学号
    private String name;    // 姓名
    private String clazz;   // 班级
    private String major;   // 专业

    // 无参构造（必须！）
    public Student() {
    }

    // 全参构造
    public Student(String id, String name, String clazz, String major) {
        this.id = id;
        this.name = name;
        this.clazz = clazz;
        this.major = major;
    }

    // Getter & Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClazz() {
        return clazz;
    }

    public void setClazz(String clazz) {
        this.clazz = clazz;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
}