def add(a,b):
    return a+b
def sub(a,b):
    return a-b
def mul(a,b):
    return a*b
def divide(a,b):
    if(b==0):
        return "Cannot divide by zero"
    return a/b
num1=int(input("Enter the first number:"))
num2=int(input("Enter the Second number:"))
print("1.Addition\n2.Subraction\n3.Multiply\n4.Division")
operation=int(input("Enter the Operation:"))
if(operation==1):
    print(add(num1,num2))
elif(operation==2):
    print(sub(num1,num2))
elif(operation==3):
    print(mul(num1,num2))
elif(operation==4):
    print(divide(num1,num2))
else:
    print("Invalid choice")
