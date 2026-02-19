# Assignment Title: Rescue Robot – Multi-Inheritance

## Student Information

* Name: นาย ปณต สีลา
* Student ID: 68122250051
* Submission Date: 19/2/2569

---

## Problem Description

ระบบนี้คือหุ่นยนต์กู้ภัย (RescueRobot) ที่มีหลายความสามารถ ได้แก่ การบิน การขับเคลื่อน การตรวจจับความร้อน และการสื่อสาร
เนื่องจาก Java ไม่สามารถสืบทอดหลาย class ได้ จึงใช้หลาย interface และ composition แทน

---

## Learning Objectives

* เข้าใจการใช้หลาย interface กับ class เดียว
* เข้าใจ composition ใน OOP
* แก้ปัญหา default method ชื่อชนกัน

---

## System Design

### Key Classes

* RescueRobot → คลาสหลักของหุ่นยนต์
* Battery → จัดการพลังงาน
* GPSTracker → เก็บตำแหน่ง
* ThermalCamera → ตรวจจับอุณหภูมิ

---

## OOP Concepts Used

**Inheritance (Interfaces)**
RescueRobot implements Flyable, Drivable, ThermalSensor, Communicable

**Composition**
RescueRobot มี Battery, GPSTracker และ ThermalCamera

**Polymorphism**
RescueRobot ใช้เมธอดจากหลาย interface

**Abstraction**
interface กำหนดพฤติกรรมโดยไม่ระบุรายละเอียดภายใน

---

## คำตอบจากใบงาน

**1. Java สืบทอดหลาย class ไม่ได้เพราะอะไร**
เพราะถ้าสืบทอดหลาย class แล้วมี method ชื่อเหมือนกัน จะไม่รู้ว่าควรใช้ของ class ไหน
Java จึงให้สืบทอดได้แค่ 1 class

**2. เราใช้ interface + composition แทนอย่างไร**
ใช้หลาย interface เพื่อบอกความสามารถของ RescueRobot
และใช้ composition โดยให้ RescueRobot มี Battery, GPSTracker และ ThermalCamera อยู่ภายใน

**3. การแก้ปัญหา default method ชื่อชนกัน**
Flyable และ Drivable มี method status() เหมือนกัน
จึงเขียน status() ใหม่ใน RescueRobot และเรียก
Flyable.super.status() และ Drivable.super.status() มารวมกัน

---

## How to Compile and Run

```bash
javac *.java
java Main
```

---

## UML Diagram
<img width="996" height="394" alt="RescueRobotUML" src="https://github.com/user-attachments/assets/ed253925-9c3b-4dcf-9eac-0fe60b17da0c" />

