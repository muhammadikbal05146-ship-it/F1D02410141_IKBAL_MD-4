class HeroNode {
    String name;
    int power;
    HeroNode left, right;

    HeroNode(String name, int power) {
        this.name = name;
        this.power = power;
        left = right = null;
    }
}