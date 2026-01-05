import threading


after_E = threading.Semaphore(0)    
after_L2 = threading.Semaphore(0)   

output = []

def print_H_E():
    print("H", end="", flush=True)
    output.append("H")
    print("E", end="", flush=True)  
    output.append("E")
    after_E.release()  

def print_L():
    after_E.acquire()  
    print("L", end="", flush=True)
    output.append("L")
    print("L", end="", flush=True)
    output.append("L")
    after_L2.release()

def print_O():
    after_L2.acquire()
    print("O", end="", flush=True)
    output.append("O")
    print()  

# Main
if __name__ == "__main__":
    t1 = threading.Thread(target=print_H_E)
    t2 = threading.Thread(target=print_L)
    t3 = threading.Thread(target=print_O)

    # Start in any order
    t1.start()
    t2.start()
    t3.start()

    t1.join()
    t2.join()
    t3.join()

    result = ''.join(output)
    print(f"Output: '{result}'")
    assert result == "HELLO", f"Expected 'HELLO', got '{result}'"
    print("Correct! Printed 'HELLO' exactly once in order.")