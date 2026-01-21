import java.util.ArrayList;
import java.util.List;

public class TreeNode<E> {
    // Данные узла
    private E data;
    // Список дочерних узлов
    private List<TreeNode<E>> children;

    // Конструктор узла
    public TreeNode(E data) {
        this.data = data;
        this.children = new ArrayList<>();
    }

    // Добавляет дочерний узел
    public void addChild(TreeNode<E> child) {
        children.add(child);
    }

    // Получить список дочерних узлов
    public List<TreeNode<E>> getChildren() {
        return children;
    }

    // Вернуть данные узла
    public E getData() {
        return data;
    }

    // Перегрузка метода toString()
    @Override
    public String toString() {
        return data.toString();
    }

    // Тестовый метод для примера использования
    public static void main(String[] args) {
        // Создаем дерево
        TreeNode<String> root = new TreeNode<>("Корень");
        TreeNode<String> child1 = new TreeNode<>("Ребенок 1");
        TreeNode<String> child2 = new TreeNode<>("Ребенок 2");
        TreeNode<String> grandchild1 = new TreeNode<>("Внук 1");
        TreeNode<String> grandchild2 = new TreeNode<>("Внук 2");

        // Формируем связи родитель-дочерний
        root.addChild(child1);
        root.addChild(child2);
        child1.addChild(grandchild1);
        child2.addChild(grandchild2);

        // Выводим данные
        System.out.println("Родительские узлы:");
        System.out.println(root); // Вывод: Корень
        System.out.println("Дочерние узлы Корня:");
        for (TreeNode<String> child : root.getChildren()) {
            System.out.println(child); // Вывод: Ребенок 1, Ребенок 2
        }
        System.out.println("Дочерние узлы Ребенка 1:");
        for (TreeNode<String> grandchild : child1.getChildren()) {
            System.out.println(grandchild); // Вывод: Внук 1
        }
    }
}