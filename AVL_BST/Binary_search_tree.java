public class Binary_search_tree {
    protected int node_value;
    protected Binary_search_tree lefttree;
    protected Binary_search_tree righttree;
    public static long counter = 0;
    public Binary_search_tree(int value) {
        node_value = value;
        lefttree = null;
        righttree = null;
    }

    public Binary_search_tree left() {
        return lefttree;
    }

    public Binary_search_tree right() {
        return righttree;
    }

    public int Value() {
        return node_value;
    }

    private void set_left(Binary_search_tree node) {
        lefttree = node;
    }

    private void set_right(Binary_search_tree node) {
        righttree = node;
    }

    public boolean insert(int val) {
        counter++;
        if (val < Value()) {
            counter ++;
            if (left() == null) {
                counter++;
                counter++;
                set_left(new Binary_search_tree(val));
                return true;
            }
            counter++;
            return left().insert(val);

        } else {
            counter++;
            if (val > Value()) {
                counter ++;
                if (right() == null) {
                    counter++;
                    counter++;
                    set_right(new Binary_search_tree(val));
                    return true;
                }
                counter++;
                return right().insert(val);
            } else {
                return false;
            }
        }
    }
}


