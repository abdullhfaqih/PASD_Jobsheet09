public class StackSurat01 {
  Surat01[] stack;
  int size;
  int top;

  public StackSurat01(int size) {
    this.size = size;
    stack = new Surat01[size];
    top = -1;
  }

  public boolean isFull() {
    return top == size - 1;
  }

  public boolean isEmpty() {
    return top == -1;
  }

  public void push(Surat01 surat) {
    if (!isFull()) {
      top++;
      stack[top] = surat;
    } else {
      System.out.println("Stack penuh! Tidak bisa menerima surat lagi.");
    }
  }

  public Surat01 pop() {
    if (!isEmpty()) {
      Surat01 s = stack[top];
      top--;
      return s;
    } else {
      System.out.println("Stack kosong! Tidak ada surat untuk diproses.");
      return null;
    }
  }

  public Surat01 peek() {
    if (!isEmpty()) {
      return stack[top];
    } else {
      System.out.println("Stack kosong! Tidak ada surat.");
      return null;
    }
  }

  public boolean cariSurat(String nama) {
    for (int i = 0; i <= top; i++) {
      if (stack[i].namaMahasiswa.equalsIgnoreCase(nama)) {
        return true;
      }
    }
    return false;
  }
}