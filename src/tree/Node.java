package src.tree;


class Node<T>{
    private T data;
    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }

    public src.tree.Node<T> getLeft() {
        return left;
    }
    public void setLeft(src.tree.Node<T> left) {
        this.left = left;
    }

    public src.tree.Node<T> getRight() {
        return right;
    }
    public void setPrev(src.tree.Node<T> right) {
        this.right = right;
    }

    private src.tree.Node<T> left, right;

    public Node(T data, src.tree.Node<T> left, src.tree.Node<T> right){
        this.data = data;
        this.left = left;
        this.right = right;
    }

    @Override
    public String toString(){
        return data.toString();
    }
}

