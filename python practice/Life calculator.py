print("Life Calculator")
current_age = int(input("Please insert your current age?\n"))
remaining_years = 90 - current_age
days = remaining_years * 365
weeks = remaining_years * 52
months = remaining_years * 12
print(f"You are remaining with {days}, {weeks} and {months} left")