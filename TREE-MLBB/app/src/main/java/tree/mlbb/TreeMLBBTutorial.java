package tree.mlbb;

import java.util.ArrayList;
import java.util.List;

public class TreeMLBBTutorial {

    static class ItemNode {
        String name;
        String note;
        List<ItemNode> children;

        ItemNode(String name, String note) {
            this.name = name;
            this.note = note;
            this.children = new ArrayList<>();
        }
        void addChild(ItemNode child) {
            children.add(child);
        }
    }

    static void printTree(ItemNode node, int level) {
        if (node == null) return;
        String indent = " ".repeat(level);
        System.out.println(indent + "- " + node.name + " -> " + node.note);
        for (ItemNode child : node.children) {
            printTree(child, level + 1);
        }
    }

    static void printAllBuildPaths(ItemNode node, List<String> path) {
        if (node == null) return;
        path.add(node.name);
        if (node.children.isEmpty()) {
            System.out.println(String.join(" -> ", path));
        } else {
            for (ItemNode child : node.children) {
                printAllBuildPaths(child, path);
            }
        }
        path.remove(path.size() - 1);
    }

    static int countNodes(ItemNode node) {
        if (node == null) return 0;
        int total = 1;
        for (ItemNode child : node.children) {
            total += countNodes(child);
        }
        return total;
    }

    static int countLeaves(ItemNode node) {
        if (node == null) return 0;
        if (node.children.isEmpty()) return 1;
        int total = 0;
        for (ItemNode child : node.children) {
            total += countLeaves(child);
        }
        return total;
    }

    static int height(ItemNode node) {
        if (node == null) return 0;
        if (node.children.isEmpty()) return 1;
        int maxChildHeight = 0;
        for (ItemNode child : node.children) {
            maxChildHeight = Math.max(maxChildHeight, height(child));
        }
        return 1 + maxChildHeight;
    }

    static boolean findPath(ItemNode node, String target, List<String> path) {
        if (node == null) return false;
        path.add(node.name);
        if (node.name.equalsIgnoreCase(target)) {
            return true;
        }
        for (ItemNode child : node.children) {
            if (findPath(child, target, path)) {
                return true;
            }
        }
        path.remove(path.size() - 1);
        return false;
    }

    public static void main(String[] args) {
        ItemNode root = new ItemNode("Start Build", "Choose your first major purchase path");
        ItemNode windtalker = new ItemNode("Windtalker", "Fast farming / tempo path");
        root.addChild(windtalker);
        ItemNode berserkersFury = new ItemNode("Berserker's Fury", "Higher burst follow-up");
        windtalker.addChild(berserkersFury);
        ItemNode maleficRoar = new ItemNode("Malefic Roar", "Break tougher enemies later");
        berserkersFury.addChild(maleficRoar);
        ItemNode bladeOfDespair = new ItemNode("Blade of Despair", "Maximize late game damage");
        maleficRoar.addChild(bladeOfDespair);
        ItemNode windOfNature = new ItemNode("Wind of Nature", "Defensive option versus physical danger");
        berserkersFury.addChild(windOfNature);
        ItemNode immortality = new ItemNode("Immortality", "Final safety item with resurrection");
        windOfNature.addChild(immortality);
        ItemNode haasClaws = new ItemNode("Haas' Claws", "Sustain / lifesteal option");
        windtalker.addChild(haasClaws);
        ItemNode demonHunterSword = new ItemNode("Demon Hunter Sword", "Tank buster / DPS path");
        root.addChild(demonHunterSword);
        ItemNode goldenStaff = new ItemNode("Golden Staff", "Amplifies attack speed effects");
        demonHunterSword.addChild(goldenStaff);
        ItemNode corrosionScythe = new ItemNode("Corrosion Scythe", "Slows enemies on basic attack");
        goldenStaff.addChild(corrosionScythe);
        ItemNode secondWindtalker = new ItemNode("Windtalker", "Alternative early clear after DHS");
        demonHunterSword.addChild(secondWindtalker);
        System.out.println("=== TREE STRUCTURE ===");
        printTree(root, 0);
        System.out.println("\n=== ALL BUILD PATHS (root to leaf) ===");
        printAllBuildPaths(root, new ArrayList<>());

        System.out.println("\n=== STATISTICS ===");
        System.out.println("Total nodes: " + countNodes(root));
        System.out.println("Leaf nodes (complete builds): " + countLeaves(root));
        System.out.println("Tree height (max items in a build): " + height(root));

        System.out.println("\n=== SEARCH FOR ITEM: Corrosion Scythe ===");
        List<String> pathToItem = new ArrayList<>();
        if (findPath(root, "Corrosion Scythe", pathToItem)) {
            System.out.println("Path: " + String.join(" -> ", pathToItem));
        } else {
            System.out.println("Item not found in tree.");
        }
    }
}