from sympy import symbols, sympify, diff, integrate, solve

t = symbols('t')

print("Use 't' as the variable. Example: t**3 - 6*t**2 + 9*t + 5")
s_text = input("Enter displacement function s(t): ").strip() or "t**3 - 6*t**2 + 9*t + 5"
t1 = sympify(input("Enter start time t1: ").strip() or "0")
t2 = sympify(input("Enter end time t2: ").strip() or "4")

s = sympify(s_text, locals={'t': t})

v = diff(s, t)
a = diff(v, t)
print("\nDisplacement s(t) =", s)
print("Velocity v(t)     =", v)
print("Acceleration a(t) =", a)

rest_times = [r for r in solve(v, t) if r.is_real]
print("Momentarily at rest at t =", rest_times)

displacement = integrate(v, (t, t1, t2))
print("Displacement from t=",t1,"to t=", t2 ,"=", displacement)
print("Check s(t2) - s(t1)             =", s.subs(t, t2) - s.subs(t, t1))