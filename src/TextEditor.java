// TextEditor.java
import java.util.Scanner;
import java.util.Stack;

public class TextEditor {
    private StringBuilder current;
    private final Stack<String> undoStack;
    private final Stack<String> redoStack;

    public TextEditor() {
        current = new StringBuilder();
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    // show: menampilkan isi editor saat ini
    public String show() {
        return current.toString();
    }

    // write: menambahkan teks ke akhir; mencatat state sebelumnya untuk undo
    public void write(String text) {
        // simpan snapshot sebelum melakukan perubahan
        undoStack.push(current.toString());
        // menulis (append)
        current.append(text);
        // setelah menulis, redo tidak lagi valid
        redoStack.clear();
    }

    // undo: kembali ke state sebelumnya jika ada
    public boolean undo() {
        if (undoStack.isEmpty()) return false;
        // simpan state sekarang ke redo
        redoStack.push(current.toString());
        // pulihkan state sebelumnya
        current = new StringBuilder(undoStack.pop());
        return true;
    }

    // redo: kembalikan perubahan yang di-undo
    public boolean redo() {
        if (redoStack.isEmpty()) return false;
        // simpan state sekarang ke undo (agar bisa di-undo lagi)
        undoStack.push(current.toString());
        current = new StringBuilder(redoStack.pop());
        return true;
    }

    // clear: bersihkan semua dan reset history
    public void clear() {
        undoStack.push(current.toString());
        current = new StringBuilder();
        redoStack.clear();
    }

    // --- Program interaktif sederhana ---
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Simple Text Editor ===");
        System.out.println("Commands: show | write <text> | undo | redo | clear | help | exit");

        while (true) {
            System.out.print("> ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+", 2);
            String cmd = parts[0].toLowerCase();

            switch (cmd) {
                case "show":
                    System.out.println("=== CONTENT START ===");
                    System.out.println(editor.show());
                    System.out.println("==== CONTENT END ====");
                    break;

                case "write":
                    if (parts.length < 2) {
                        System.out.println("Usage: write <text>");
                    } else {
                        editor.write(parts[1]);
                        System.out.println("Text written.");
                    }
                    break;

                case "undo":
                    if (editor.undo()) {
                        System.out.println("Undo successful.");
                    } else {
                        System.out.println("Nothing to undo.");
                    }
                    break;

                case "redo":
                    if (editor.redo()) {
                        System.out.println("Redo successful.");
                    } else {
                        System.out.println("Nothing to redo.");
                    }
                    break;

                case "clear":
                    editor.clear();
                    System.out.println("Cleared content (and pushed previous state to undo).");
                    break;

                case "help":
                    System.out.println("Commands:");
                    System.out.println(" show                - tampilkan isi editor");
                    System.out.println(" write <text>        - tambahkan <text> ke akhir");
                    System.out.println(" undo                - kembalikan perubahan terakhir");
                    System.out.println(" redo                - kembalikan undo terakhir");
                    System.out.println(" clear               - kosongkan isi editor");
                    System.out.println(" exit                - keluar program");
                    break;

                case "exit":
                    System.out.println("Exit. Bye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Unknown command. ketik 'help' untuk bantuan.");
            }
        }
    }
}
