NUMBER=8
chance=5
while(chance<=5 and chance>0):
    number=int(input("Enter the Number to guess:"))
    if(number>NUMBER):
       chance-=1
       print(f"Number is too high!! and Remaining Chance {chance}")
    elif(number<NUMBER):
        chance-=1
        print(f"Number is too Low!! and Remaining Chance {chance}")
    elif(number==NUMBER):
        print(f"Number is Correct")
        break
if(chance==0):
    print("Game Over!!")
    

         