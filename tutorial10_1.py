from functools import reduce

l=[]
n=int(input("enter no of marks: "))
for i in range(n):
    l.append(int(input("enter mark: ")))
y=lambda x: x>50
f= list(filter(y,l))
print("marks greater than 50\n",f)

y=lambda x: x+5 
m= list(map(y,l))
y=lambda x: 100 if x>100 else x
l=list(map(y,m))
print("list of studetns with +5 grace marks and marks not exceeding 100\n",l)

y= lambda x,y: x+y

m= reduce(y,l)

print("total marks: ", m)

