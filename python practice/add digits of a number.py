#Write a program that adds the digits in a 2 digit number.
#e.g if the input ws 35, then the output should be 3+5 = 8

two_digit_no = input("Insert a two digit number")
first_digit= two_digit_no[0]
last_dgit=two_digit_no[1]
result = int(first_digit)+int(last_dgit)
print(first_digit+last_dgit+"="+result)