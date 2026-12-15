from functools import reduce
l=[]
n=int(input("enter no of elements: "))
for i in range(n):
    l.append(int(input("enter price: ")))

y=lambda x: x*0.8 if x>1000 else x

m= list(map(y,l))
print("discounted prices:\n",m)

print("eligible for discount",list(filter(lambda x: x>1000,l)))
