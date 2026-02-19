# README – RescueRobot
นาย ปณต สีลา
68122250051

## 1. Java สืบทอดหลาย class ไม่ได้เพราะอะไร

เพราะถ้าสืบทอดหลาย class แล้วมี method ชื่อเหมือนกัน
จะไม่รู้ว่าควรใช้ของ class ไหน
Java จึงให้สืบทอดได้แค่ 1 class เพื่อป้องกันความสับสน

## 2. เราใช้ interface + composition แทนอย่างไร

ใช้หลาย interface เพื่อบอกความสามารถของ RescueRobot
คือ Flyable, Drivable, ThermalSensor และ Communicable
และใช้ composition โดยให้ RescueRobot มี
Battery, GPSTracker และ ThermalCamera อยู่ภายใน

## 3. การแก้ปัญหา default method ชื่อชนกัน

Flyable และ Drivable มี method status() เหมือนกัน
จึงเขียน status() ใหม่ใน RescueRobot
แล้วเรียก
Flyable.super.status() และ Drivable.super.status()
มารวมกันเป็นข้อความเดียว
