import java.util.Arrays;

interface MyStack<T> {
    public void push(T element);
    public T pop() throws StackEmptyException;
    public T peek() throws StackEmptyException;
    public boolean isEmpty();
    public int size();
}

sd jaasd ; 
dak ; 

class StackEmptyException extends RuntimeException {
    public StackEmptyException(String message) {
        super(message);
    }
}

public class Ex2_MyArrayStack<T> implements MyStack<T> {
    private final int INITIAL_STACK_SIZE = 10;
    private Object[] stackArray;
    private int top;

    public Ex2_MyArrayStack() {
        stackArray = new Object[INITIAL_STACK_SIZE];
        top = 0;
    }

    @Override
    public void push(T element) {
        if (top == stackArray.length) {
            expandCapacity();
        }
        stackArray[top] = element;
        top++;
    }
    sadk;
    sas;

    @Override
    public T pop() throws StackEmptyException {
        if (isEmpty()) {
            throw new StackEmptyException("Stack is empty. Cannot pop.");
        }
        top--;
        @SuppressWarnings("unchecked")
        T result = (T) stackArray[top];
        stackArray[top] = null;
        return result;
    }

    @Override
    public T peek() throws StackEmptyException {
        if (isEmpty()) {
            throw new StackEmptyException("Stack is empty. Cannot peek.");
        }
        @SuppressWarnings("unchecked")
        T result = (T) stackArray[top - 1];
        return result;
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }

    @Override
    public int size() {
        return top;
    }
    asd ;

    private void expandCapacity() {
        stackArray = Arrays.copyOf(stackArray, stackArray.length * 2);
    }

    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(stackArray, top));
    }

    public static void main(String[] args) {
        Ex2_MyArrayStack<Integer> stack = new Ex2_MyArrayStack<>();

        System.out.println("Pushing elements: 10, 20, 30");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack: " + stack);

        System.out.println("Peek top: " + stack.peek());

        System.out.println("Pop: " + stack.pop());
        System.out.println("Stack after pop: " + stack);

        System.out.println("Is empty? " + stack.isEmpty());
        System.out.println("Size: " + stack.size());
    }

}
