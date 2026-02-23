


import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

class TNode {
    String word;
    int count;
    TNode right, left;

    TNode(String w){
        this.word = w;
        this.count = 1;
        this.left = null;
        this.right = null;
    }
}

class TreeMap {
    TNode root;

    void put(String key){
        if (root == null) {
            root = new TNode(key);
            return;
        }
        TNode cn = root;
        TNode parent = null;
        while (cn != null){
            int compare = key.compareTo(cn.word);
            parent = cn;
            if (compare == 0){
                cn.count++;
                return;
            } else if(compare < 0){
                cn = cn.left;
            } else{
                cn = cn.right;
            }
        }
        TNode nn = new TNode(key);
        if (key.compareTo(parent.word) < 0)
            parent.left = nn;
        else
            parent.right = nn;
    }

    int get(String key){
    TNode cn = root; 
    while (cn != null){
        int compare = key.compareTo(cn.word);
        if (compare == 0){
            return cn.count; 
        } else if (compare < 0){
            cn = cn.left;
        } else{
            cn = cn.right;
        }
    }  
    return 0;
}

    int getCount(String wb, String we) {
        return helperRange(root, wb, we);
    }
    private int helperRange(TNode cn, String wb, String we) {
        if (cn == null) 
            return 0;
        int sum = 0;
        if (cn.word.compareTo(wb) >= 0 && cn.word.compareTo(we) <= 0) 
            sum += cn.count;
        return sum + helperRange(cn.left, wb, we) + helperRange(cn.right, wb, we);
    }

    int getCountLE(String w){
        return helperLE(root, w);
    }
    private int helperLE(TNode cn, String w){
        if (cn == null) return 0;
        int sum = 0;
        if (cn.word.compareTo(w) <= 0) 
            sum += cn.count;
        return sum + helperLE(cn.left, w) + helperLE(cn.right, w);
    }

    int getCountGE(String w){
        return helperGE(root, w);
    }
    private int helperGE(TNode cn, String w) {
        if (cn == null) return 0;
        int sum = 0;
        if (cn.word.compareTo(w) >= 0) 
            sum += cn.count;
        return sum + helperGE(cn.left, w) + helperGE(cn.right, w);
    }

    void remove(String key) {
        root = deleteRecursive(root, key);
    }
    private TNode deleteRecursive(TNode root, String key) {
        if (root == null) 
            return null;
        int compare = key.compareTo(root.word);
        
        if (compare < 0) 
            root.left = deleteRecursive(root.left, key);
        else if (compare > 0) 
            root.right = deleteRecursive(root.right, key);
        else{
            if (root.left == null) 
                return root.right;
            else if (root.right == null) 
                return root.left;
            root.word = minValue(root.right);
            root.right = deleteRecursive(root.right, root.word);
        }
        return root;
    }
    private String minValue(TNode root) {
        String minv = root.word;
        while (root.left != null) {
            minv = root.left.word;
            root = root.left;
        }
        return minv;
    }
}

public class SuhedaHancer_project4 {
    public static void main(String[] args) {
        TreeMap tm = new TreeMap();

        try {
            File file = new File("hashvstreemap.txt");
            Scanner sc = new Scanner(file);
            
            while (sc.hasNext()) {
                String raw = sc.next();
                String clean = raw.toLowerCase().replaceAll("[^a-z]", "");
                if (!clean.isEmpty()){
                    tm.put(clean);
                }
            }
            sc.close();

            System.out.println("-- Results --");
            System.out.println("Count for 'hashmap': " + tm.get("hashmap"));
            System.out.println("Count for 'same': " + tm.get("same"));
            System.out.println("Words between 'a' and 'm': " + tm.getCount("a", "m"));
            System.out.println("Words >= 'p': " + tm.getCountGE("p"));
            System.out.println("Words <= 'c': " + tm.getCountLE("c"));
            
        } catch (FileNotFoundException e){
            System.out.println("File is not found. Check your file");
        }
    }
}

/*  OUTPUT
-- Results --
Count for 'hashmap': 7
Count for 'same': 4
Words between 'a' and 'm': 197
Words >= 'p': 128
Words <= 'c': 76
 */