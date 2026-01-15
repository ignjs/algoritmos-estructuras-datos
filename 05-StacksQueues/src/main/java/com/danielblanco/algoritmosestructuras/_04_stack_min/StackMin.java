package com.danielblanco.algoritmosestructuras._04_stack_min;

import java.util.ArrayDeque;
import java.util.Deque;

/*
 * ¿Cómo diseñarías un Stack que además de las operaciones de push y pop también
 * contase con una operación para obtener el mínimo?
 */
public class StackMin {

  /*
   * la idea es mantener dos pilas, una con los elementos normales y otra
   * con los mínimos. Cada vez que se añade un elemento a la pila principal,
   * se comprueba si es menor o igual que el mínimo actual (la cima de la
   * pila de mínimos) y si es así, se añade también a la pila de mínimos.
   * Al eliminar un elemento de la pila principal, si es igual al mínimo
   * actual, también se elimina de la pila de mínimos.
   */
  Deque<Integer> mainStack = new ArrayDeque<>();
  Deque<Integer> minStack = new ArrayDeque<>();

  public void push(Integer data) {
    mainStack.push(data);
    updateMinStack(data);
  }

  private void updateMinStack(Integer data) {
    if (minStack.isEmpty() || data <= minStack.peek()) {
      minStack.push(data);
    }
  }

  public int pop() {
    if (mainStack.isEmpty()) {
      throw new RuntimeException("Stack is empty");
    }
    int popped = mainStack.pop();
    if (popped == minStack.peek()) {
      minStack.pop();
    }
    return popped;
  }

  public int min() {
    if (minStack.isEmpty()) {
      throw new RuntimeException("Stack is empty");
    }
    return minStack.peek();
  }
}
