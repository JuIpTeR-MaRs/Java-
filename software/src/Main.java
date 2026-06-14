// 图形接口
interface Shape {
    double getArea();      // 获得面积
    double getPerimeter(); // 获得周长
    String getName();      // 该图形的名字
}

// 圆形类
class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String getName() {
        return "圆形";
    }
}

// 长方形类（兼容正方形）
class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String getName() {
        return "长方形";
    }
}

// 三角形类（使用海伦公式）
class Triangle implements Shape {
    private double a, b, c;

    public Triangle(double a, double b, double c) {
        // 检查是否能构成三角形
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("三边不能构成三角形！");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double getArea() {
        double s = getPerimeter() / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double getPerimeter() {
        return a + b + c;
    }

    @Override
    public String getName() {
        return "三角形";
    }
}

// 主类
public class Main {
    public static void main(String[] args) {
        // 声明两个图形的变量，调用下方两个函数
        Circle circle = new Circle(2);
        Rectangle rectangle = new Rectangle(4, 3);
        isBigger(circle, rectangle);
        isLonger(circle, rectangle);

        // 可选：测试三角形
        System.out.println("-----测试三角形-----");
        Triangle triangle = new Triangle(3, 4, 5);
        isBigger(rectangle, triangle);
        isLonger(rectangle, triangle);
    }

    public static void isBigger(Shape A, Shape B) {
        if (A.getArea() > B.getArea()) {
            System.out.println(A.getName() + "A比" + B.getName() + "B面积更大");
        } else if (A.getArea() < B.getArea()) {
            System.out.println(A.getName() + "A比" + B.getName() + "B面积更小");
        } else {
            System.out.println("两者面积一样");
        }
    }

    public static void isLonger(Shape A, Shape B) {
        if (A.getPerimeter() > B.getPerimeter()) {
            System.out.println(A.getName() + "A比" + B.getName() + "B周长更长");
        } else if (A.getPerimeter() < B.getPerimeter()) {
            System.out.println(A.getName() + "A比" + B.getName() + "B周长更短");
        } else {
            System.out.println("两者周长一样");
        }
    }
}