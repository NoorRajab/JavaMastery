#Write a program that calculates the Body Mass Index (BMI)
#from a under's weight and height.
#The BMI is a measure of some's weight taking into account their 
#height. e.g If a tall person and a short person both weigh the same amount, the short person is sually more overweight.
#The BMI is calclated by dividing a person's weight (in kg)
#by the square of their height (in m)

height_m = int(input("Enter your height in metres: "))
weight_kg = int(input("Enter your weight in kg: "))
squared_height = height_m*height_m
BMI = weight_kg/squared_height
print(f"BMI: {BMI}")