from functools import reduce
l=[]
n=int(input("enter no of elements: "))
for i in range(n):
    l.append(int(input("enter units used: ")))

print("days where consumption is more than 10 units:",list(filter(lambda x: x>10, l)))

print("consumption cost:", list(map(lambda x: x*6,l)))

print("total electricity consumption:",reduce(lambda x,y: x+y, l))