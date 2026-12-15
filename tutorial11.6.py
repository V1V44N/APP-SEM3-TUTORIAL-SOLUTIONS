from automata.fa.nfa import NFA

nfa = NFA(
    states={'q0', 'q1', 'q2'},
    input_symbols={'a', 'b'},
    transitions={
        'q0': {'a': {'q0', 'q1'}, 'b': {'q0'}},
        'q1': {'b': {'q2'}},
        'q2': {'a': {'q2'}, 'b': {'q2'}},
    },
    initial_state='q0',
    final_states={'q2'}
)

print("NFA: accepts strings over {a, b} containing 'ab'")
print("Type 'exit' to stop.\n")

while True:
    s = input("Enter string: ").strip()
    if s.lower() == "exit":
        break
    if any(ch not in "ab" for ch in s):
        print("  Invalid input: use only a and b.\n")
        continue
    print(f"  {s or 'ε'} -> {'Accepted' if nfa.accepts_input(s) else 'Rejected'}\n")