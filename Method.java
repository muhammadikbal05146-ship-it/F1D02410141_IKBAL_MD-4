class HeroBST {
    HeroNode root;

    // Insert node ke BST berdasarkan power
    public void insert(String name, int power) {
        root = insertRec(root, name, power);
    }

    private HeroNode insertRec(HeroNode current, String name, int power) {
        if (current == null) {
            return new HeroNode(name, power);
        }

        if (power < current.power) {
            current.left = insertRec(current.left, name, power);
        } else if (power > current.power) {
            current.right = insertRec(current.right, name, power);
        }

        return current;
    }

    // Preorder untuk melihat hierarki tertinggi → terendah
    public void preorder(HeroNode node) {
        if (node != null) {
            System.out.println("Hero : " + node.name);
            System.out.println("Power : " + node.power);
            System.out.println("-------------------");
            preorder(node.left);
            preorder(node.right);
        }
    }
}