print("Order your Pizza Now")
print("-----------------------")
pizza_size = input(" What size do you want ('L','S','M')? ")
Pepperoni = input(" Do you want pepperoni('Y','N')? ")
Extra_cheese = input("Do you want some extra cheese('Y','N')? ")
bill_count = 0

if pizza_size == "L":
    bill_count = bill_count + 25
    if Pepperoni == "Y":
        bill_count += 3
    
elif pizza_size == "S":
    bill_count += 15
    if Pepperoni == "Y":
        bill_count += 2
    
elif pizza_size == "M":
    bill_count += 20
    if Pepperoni == "Y":
        bill_count += 3
    
else:
    print(" We dont have such size, please chose an appropriate one.")

if Extra_cheese == "Y":
        bill_count += 1
print(f"Your Final Bill is: ${bill_count}")



