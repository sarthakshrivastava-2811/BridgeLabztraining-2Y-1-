/** 7. Singly Linked List: Social Media Friend Connections. Each user holds a nested linked list of friend IDs. */
public class FriendConnections {

    static class FriendNode {
        int id; FriendNode next;
        FriendNode(int id) { this.id = id; }
    }

    static class User {
        int id; String name; int age;
        FriendNode friends; int friendCount;
        User next;
        User(int id, String name, int age) { this.id = id; this.name = name; this.age = age; }
        @Override public String toString() { return String.format("User %d: %s (age %d)", id, name, age); }

        boolean hasFriend(int fid) {
            for (FriendNode f = friends; f != null; f = f.next) if (f.id == fid) return true;
            return false;
        }
        void addFriend(int fid) {
            FriendNode n = new FriendNode(fid);
            n.next = friends; friends = n; friendCount++;
        }
        boolean removeFriend(int fid) {
            if (friends == null) return false;
            if (friends.id == fid) { friends = friends.next; friendCount--; return true; }
            FriendNode prev = friends;
            while (prev.next != null && prev.next.id != fid) prev = prev.next;
            if (prev.next == null) return false;
            prev.next = prev.next.next; friendCount--;
            return true;
        }
    }

    private User head;

    public void addUser(int id, String name, int age) {
        if (searchById(id) != null) { System.out.println("User ID " + id + " already exists."); return; }
        User u = new User(id, name, age);
        u.next = head; head = u;
    }

    public User searchById(int id) {
        for (User u = head; u != null; u = u.next) if (u.id == id) return u;
        return null;
    }

    public User searchByName(String name) {
        for (User u = head; u != null; u = u.next) if (u.name.equalsIgnoreCase(name)) return u;
        return null;
    }

    /** Friendship is mutual: both users get each other in their friend lists. */
    public boolean addConnection(int a, int b) {
        User ua = searchById(a), ub = searchById(b);
        if (ua == null || ub == null || a == b || ua.hasFriend(b)) return false;
        ua.addFriend(b); ub.addFriend(a);
        return true;
    }

    public boolean removeConnection(int a, int b) {
        User ua = searchById(a), ub = searchById(b);
        if (ua == null || ub == null) return false;
        boolean r1 = ua.removeFriend(b), r2 = ub.removeFriend(a);
        return r1 && r2;
    }

    public void mutualFriends(int a, int b) {
        User ua = searchById(a), ub = searchById(b);
        if (ua == null || ub == null) { System.out.println("User not found."); return; }
        StringBuilder sb = new StringBuilder();
        for (FriendNode f = ua.friends; f != null; f = f.next)
            if (ub.hasFriend(f.id)) sb.append(searchById(f.id).name).append(" ");
        System.out.println("Mutual friends of " + ua.name + " and " + ub.name + ": "
                + (sb.length() == 0 ? "none" : sb.toString().trim()));
    }

    public void displayFriends(int id) {
        User u = searchById(id);
        if (u == null) { System.out.println("User not found."); return; }
        StringBuilder sb = new StringBuilder();
        for (FriendNode f = u.friends; f != null; f = f.next) sb.append(searchById(f.id).name).append(", ");
        System.out.println(u.name + "'s friends: " + (sb.length() == 0 ? "none" : sb.substring(0, sb.length() - 2)));
    }

    public void countFriends() {
        for (User u = head; u != null; u = u.next)
            System.out.println(u.name + " -> " + u.friendCount + " friend(s)");
    }

    public static void main(String[] args) {
        FriendConnections net = new FriendConnections();
        net.addUser(1, "Aman", 20);
        net.addUser(2, "Riya", 19);
        net.addUser(3, "Karan", 21);
        net.addUser(4, "Neha", 20);

        net.addConnection(1, 2);
        net.addConnection(1, 3);
        net.addConnection(2, 3);
        net.addConnection(2, 4);

        net.displayFriends(1);
        net.displayFriends(2);
        net.mutualFriends(1, 2);                      // Karan
        net.mutualFriends(1, 4);                      // Riya
        System.out.println("\nSearch by name 'neha': " + net.searchByName("neha"));
        System.out.println("Search by ID 3: " + net.searchById(3));

        System.out.println("\nFriend counts:"); net.countFriends();

        net.removeConnection(1, 3);
        System.out.println("\nAfter removing Aman-Karan:");
        net.displayFriends(1);
        net.displayFriends(3);
        net.countFriends();
    }
}
