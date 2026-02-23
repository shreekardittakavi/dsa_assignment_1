# DSA Assignment 1 — Browser Navigation

Name: Shreekar Dittakavi   
NetID: SXD230177    
Section: CE 3345.005    


Console browser navigation using custom **stack**, **queue**, **linked list**, and **array list**. Supports back/forward, history, and saving/restoring a session.

---

## Implementation

- **BrowserStack** — Built on `BrowserLinkedList`. Top of stack = end of list. Push adds at end, pop removes from end.
- **BrowserQueue** — Circular buffer on `BrowserArrayList` with `front` and `count`. No shifting on dequeue; when full, one extra slot is added.
- **BrowserArrayList** — Dynamic array, max size 20, grows by 2×+1. Add/remove at index shift elements.
- **BrowserLinkedList** — Doubly linked list with head/tail sentinels. `get(i)` walks from the closer end (head or tail) so cost is O(min(i, n−i)).
- **BrowserNavigation** — History = queue (all visits in order). Back stack = pages we can go back to. Forward stack = pages we can go forward to (cleared on new visit). Visit = push current to back, set new URL, enqueue in history, clear forward. Back = push current to forward, pop from back. Forward = push current to back, pop from forward. Session = write/read current + back + forward + history to/from `session_data.txt`.
- **StackIterator** — Wraps the stack’s iterator and disables `remove()` (read-only).

---

## Test Cases

No automated tests. Run `Main` and try:

- **Visit & history** — `visit` two URLs, then `history` → both appear in order.
- **Back / forward** — After two visits, `back` → first URL; then `forward` → second URL.
- **Forward cleared** — Visit A, B, back, then visit C → `forward` should throw (stack empty).
- **Clear** — `clear` then `history` → empty.
- **Session** — Do some visits and back/forward, `close` → file written. Run again, `restore` → state restored.
- **Empty** — `back` or `forward` with no history → exception.

---

## Time Complexity O(·)

| Structure | Operation | Complexity |
|-----------|-----------|------------|
| **ArrayList** | get, set | O(1) |
| | add at end | O(1) amortized |
| | add/remove at index i | O(n) |
| **LinkedList** | get, set at i | O(n) |
| | add at end, remove last | O(1) |
| | add/remove at index i | O(n) |
| **Stack** | push, pop, peek | O(1) |
| **Queue** | enqueue | O(1) amortized |
| | dequeue | O(1) |
| **Navigation** | visit, goBack, goForward | O(1) amortized |
| | showHistory | O(m) |
| | closeBrowser, restoreLastSession | O(N) |

*n = structure size, m = history size, N = total saved entries.*

---

## Optional: Performance

- **LinkedList**: Traversing from the closer end (head or tail) makes `get(i)` O(min(i, n−i)) and makes the last element (stack top) O(1) via the tail sentinel.
- **Queue**: Circular buffer with no shift on dequeue keeps enqueue/dequeue O(1) amortized.
- **Session**: Single pass write and single pass read keep save/restore O(N).

---

## Run

```bash
javac Main.java BrowserNavigation.java BrowserStack.java BrowserQueue.java BrowserArrayList.java BrowserLinkedList.java StackIterator.java
java Main
```

Commands: `visit`, `back`, `forward`, `history`, `clear`, `close`, `restore`.
