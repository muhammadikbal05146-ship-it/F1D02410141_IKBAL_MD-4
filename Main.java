public class Main {
    public static void main(String[] args) {
        HeroBST tree = new HeroBST();

        // Data dari gambar ------------------------------------
        tree.insert("Drive Knight", 8400);
        tree.insert("Flashy Flash", 7600);
        tree.insert("Metal Bat", 7200);
        tree.insert("Tanktop Master", 7000);
        tree.insert("Puri-Puri Prisoner", 6800);
        tree.insert("Genos", 7400);
        tree.insert("Superalloy Darkshine", 8000);
        tree.insert("Watchdog Man", 7800);
        tree.insert("Pig God", 8200);
        tree.insert("Child Emperor", 9200);

        tree.insert("King", 8800);
        tree.insert("Zombieman", 8600);
        tree.insert("Metal Knight", 9000);
        tree.insert("Silver Fang", 9600);
        tree.insert("Atomic Samurai", 9400);
        tree.insert("Tatsumaki", 9800);
        tree.insert("Blast", 10000);
        //--------------------------------------------------------

        System.out.println("=== HIERARKI HERO BST (PREORDER) ===\n");
        tree.preorder(tree.root);
    }
}