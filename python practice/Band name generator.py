#Write a python program that generates a band name from a 
#combination of a members pet's name and the name of the 
#city he/she was born in

print("WELCOME TO THE BAND NAME GENERATOR")
city_name=input("What is the name of the city yo were born in?")
pet_name=input("what is your pet's name?")
Band_name = city_name + pet_name
print("Your Band Name could be f{Band_name}")