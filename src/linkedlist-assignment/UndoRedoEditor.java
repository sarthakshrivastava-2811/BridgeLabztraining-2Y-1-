/**
 * 8. Doubly Linked List: Undo/Redo for a text editor.
 * Each node is a full snapshot of the text. prev = undo history, next = redo history.
 * History is capped at MAX_STATES snapshots (oldest dropped first).
 */
public class UndoRedoEditor {

    static class State {
        String text; State prev, next;
        State(String text) { this.text = text; }
    }

    private static final int MAX_STATES = 10;
    private State head, current;

    public UndoRedoEditor() {
        head = current = new State("");            // initial empty document
    }

    /** Typing creates a new state at the end of the history and discards any redo states. */
    public void type(String word) {
        State s = new State(current.text.isEmpty() ? word : current.text + " " + word);
        current.next = s;                           // old redo branch is dropped here
        s.prev = current;
        current = s;
        while (countStates() > MAX_STATES) {        // enforce history limit
            head = head.next;
            head.prev = null;
        }
    }

    public boolean undo() {
        if (current.prev == null) { System.out.println("Nothing to undo."); return false; }
        current = current.prev;
        return true;
    }

    public boolean redo() {
        if (current.next == null) { System.out.println("Nothing to redo."); return false; }
        current = current.next;
        return true;
    }

    public void showCurrent() { System.out.println("Text: \"" + current.text + "\""); }

    private int countStates() {
        int n = 0;
        for (State s = head; s != null; s = s.next) n++;
        return n;
    }

    public static void main(String[] args) {
        UndoRedoEditor ed = new UndoRedoEditor();
        ed.type("Hello"); ed.type("linked"); ed.type("list");
        ed.showCurrent();                           // Hello linked list

        ed.undo(); ed.showCurrent();                // Hello linked
        ed.undo(); ed.showCurrent();                // Hello
        ed.redo(); ed.showCurrent();                // Hello linked

        System.out.println("\nTyping after undo clears the redo history:");
        ed.type("world"); ed.showCurrent();         // Hello linked world
        ed.redo();                                  // Nothing to redo

        System.out.println("\nHistory limit test (typing 15 words, limit " + MAX_STATES + " states):");
        for (int i = 1; i <= 15; i++) ed.type("w" + i);
        int undos = 0;
        while (ed.undo()) undos++;
        System.out.println("Undo steps available: " + undos);   // MAX_STATES - 1 = 9
        ed.showCurrent();
    }
}
