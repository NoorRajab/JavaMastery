import random

test_seed = int(input("Please insert the seed: "))
random.seed(test_seed)

namesCSV = input("Please insert the names of the eaters seperated by a comma:")
names = namesCSV.split(", ")
size=len(names)
randomChoice= random.randint(0,size-1)
choice = names[randomChoice]
print(choice+" will pay")
