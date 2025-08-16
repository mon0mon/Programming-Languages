package part05.ch65

interface AI
class A : AI

class B(val a: A) : AI by a
