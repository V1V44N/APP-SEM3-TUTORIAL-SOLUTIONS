from sympy import symbols, sympify, expand, factor, simplify, Eq, solve

x = symbols('x')   # production quantity

print("Use 'x' for production quantity. Example: (x+2)*(x+3) + x*(x+1)")
expr_text = input("Enter cost expression: ").strip() or "(x+2)*(x+3) + x*(x+1)"
budget = sympify(input("Enter total cost to solve for (e.g. 114): ").strip() or "114")

cost = sympify(expr_text, locals={'x': x})

expanded   = expand(cost)
factored   = factor(expanded)
simplified = simplify(cost)

print("\nOriginal   :", cost)
print("Expanded   :", expanded)
print("Factorized :", factored)
print("Simplified :", simplified)

equation = Eq(expanded, budget)
solutions = solve(equation, x)
print("\nEquation   :", equation)
print("Solutions  :", solutions)

valid = [s for s in solutions if s.is_real and s > 0]
if valid:
    print("Production quantity (x) =", valid[0] if len(valid) == 1 else valid)
else:
    print("No positive real production quantity satisfies the equation.")