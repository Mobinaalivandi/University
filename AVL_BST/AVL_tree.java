public class AVL_tree {
    int node_value;
    AVL_tree lefttree;
    AVL_tree righttree;
    int tree_height;
    public static long counter = 0;
    public AVL_tree(int value) {
        node_value = value;
        lefttree = null;
        righttree = null;
        tree_height = 1;
    }

    public AVL_tree left() {
        return lefttree;
    }

    public AVL_tree right() {
        return righttree;
    }

    public int height() {
        return tree_height;
    }

    public int value() {
        return node_value;
    }
    public  AVL_tree rightr() {
        AVL_tree a = lefttree;
        counter++;
        AVL_tree b = a.righttree;
        counter++;
        a.righttree = this;
        counter++;
        lefttree = b;
        counter++;
        int lefth = 0;
        int righth= 0 ;
        if(left() != null) {
            lefth = left().height();
        }
        if(right() != null) {
            righth = right().height();
        }
        counter++;
        tree_height = 1 + Math.max(lefth , righth);
        counter++;
        lefth =0;
        righth = 0;
        if(a.left() != null) {
            lefth = a.left().height();
        }
        if(a.right() != null) {
            righth = a.right().height();
        }
        a.tree_height = 1 + Math.max(lefth , righth);
        counter++;
        return a;
    }
    public  AVL_tree leftr() {
        AVL_tree a = righttree;
        counter++;
        AVL_tree b = a.lefttree;
        counter++;
        a.lefttree = this;
        counter++;
        righttree = b;
        counter++;
        int lefth = 0;
        int righth= 0 ;
        if(left() != null) {
            lefth = left().height();
        }
        if(right() != null) {
            righth = right().height();
        }
        tree_height = 1 + Math.max(lefth , righth);
        counter++;
        lefth =0;
        righth = 0;
        if(a.left() != null) {
            lefth = a.left().height();
        }
        if(a.right() != null) {
            righth = a.right().height();
        }
        a.tree_height = 1 + Math.max(lefth , righth);
        counter++;
        return a;
    }
    public AVL_tree insert(int val) {
        counter ++;
        if (val < value()) {
            counter++;
            if (left() == null) {
                counter++;
                lefttree = new AVL_tree(val);
                counter++;
            } else {
                lefttree = left().insert(val);
                counter++;
            }
        } else {
            counter++;
            if (val > value()) {
                counter++;
                if (right() == null) {
                    counter++;
                    righttree = new AVL_tree(val);
                    counter++;
                } else {
                    righttree = right().insert(val);
                    counter++;
                }
            } else {
                return this;
            }
        }
        int left_height = 0;
        int right_height = 0;
        if (left() != null) {
            left_height = left().height();
        }
        if (right() != null) {
            right_height = right().height();
        }
        tree_height = 1 + Math.max(left_height, right_height);
        counter++;
        int b = left_height - right_height;
        counter++;
        if (b > 1 && val < left().node_value) {
            counter++;
            return rightr();
        }
        counter++;
        if (b < -1 && val > right().node_value) {
            counter++;
            return leftr();
        }
        counter++;
        if (b > 1 && val > left().node_value) {
            lefttree = left().leftr();
            counter++;
            return rightr();
        }
        counter++;
        if (b < -1 && val < right().node_value) {
            righttree = right().rightr();
            counter++;
            return leftr();
        }
        return this;
    }
}