import threading
class Foo:
    def __init__(self):
        self.event_a_done = threading.Event()
        self.event_b_done = threading.Event()
        pass


    def first(self, printFirst: 'Callable[[], None]') -> None:
        
        # printFirst() outputs "first". Do not change or remove this line.
        printFirst()
        self.event_a_done.set()



    def second(self, printSecond: 'Callable[[], None]') -> None:
        self.event_a_done.wait()
        # printSecond() outputs "second". Do not change or remove this line.
        printSecond()
        self.event_b_done.set()


    def third(self, printThird: 'Callable[[], None]') -> None:
        self.event_b_done.wait()
        # printThird() outputs "third". Do not change or remove this line.
        printThird()