# pip install automata-lib
from automata.fa.dfa import DFA

dfa = DFA(
    states={'q0', 'q1', 'q2'},
    input_symbols={'0', '1'},
    transitions={
        'q0': {'0': 'q1', '1': 'q0'},
        'q1': {'0': 'q1', '1': 'q2'},
        'q2': {'0': 'q1', '1': 'q0'},
    },
    initial_state='q0',
    final_states={'q2'}
)

print("DFA: accepts binary strings ending with '01'")
print("Type 'exit' to stop.\n")

while True:
    s = input("Enter binary string: ").strip()
    if s.lower() == "exit":
        break
    if any(ch not in "01" for ch in s):
        print("  Invalid input: use only 0 and 1.\n")
        continue
    print(f"  {s or 'ε'} -> {'Accepted' if dfa.accepts_input(s) else 'Rejected'}\n")