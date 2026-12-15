from functools import reduce
l=[]
n=int(input("enter no of salaries: "))
for i in range(n):
    l.append(int(input("enter salary: ")))


y= lambda x: x*1.1 if x<40000 else x
m= list(map(y,l))
print("list of employees with bonus 10% if salary< 40k\n",m)


x= lambda x: x<40000
n= list(filter(x,l))
print("list of employees eligible for 10% salary bonus\n",n)
