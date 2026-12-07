package task3;

// 1. Интерфейсы (правила)
interface ILineStep {
    String buildProductPart(); // Метод, который создает деталь
}

interface IProduct {
    void setPart1(String part); // Установить первую деталь
    void setPart2(String part); // Установить вторую деталь
    void setPart3(String part); // Установить третью деталь
}

interface ILine {
    IProduct assembleProduct(IProduct product); // Собрать весь продукт
}

// 2. Наш продукт (Ноутбук)
class Laptop implements IProduct {
    private String part1, part2, part3;

    @Override
    public void setPart1(String part) { this.part1 = part; }

    @Override
    public void setPart2(String part) { this.part2 = part; }

    @Override
    public void setPart3(String part) { this.part3 = part; }

    @Override
    public String toString() {
        return "Ноутбук готов: [Детали: " + part1 + ", " + part2 + ", " + part3 + "]";
    }
}

// 3. Классы для сборки отдельных деталей
class CaseStep implements ILineStep {
    @Override
    public String buildProductPart() {
        System.out.println("Сборка: Устанавливаем корпус.");
        return "Алюминиевый корпус";
    }
}

class MotherboardStep implements ILineStep {
    @Override
    public String buildProductPart() {
        System.out.println("Сборка: Устанавливаем материнскую плату.");
        return "Материнская плата Intel";
    }
}

class MonitorStep implements ILineStep {
    @Override
    public String buildProductPart() {
        System.out.println("Сборка: Устанавливаем монитор.");
        return "Экран Full HD";
    }
}

// 4. Сама сборочная линия
class AssemblyLine implements ILine {
    private ILineStep step1, step2, step3;

    public AssemblyLine(ILineStep s1, ILineStep s2, ILineStep s3) {
        this.step1 = s1;
        this.step2 = s2;
        this.step3 = s3;
    }

    @Override
    public IProduct assembleProduct(IProduct product) {
        System.out.println("Начало работы сборочной линии...");
        product.setPart1(step1.buildProductPart());
        product.setPart2(step2.buildProductPart());
        product.setPart3(step3.buildProductPart());
        System.out.println("Все детали установлены.");
        return product;
    }
}

// 5. Главный класс для проверки
public class Task3_3 {
    public static void main(String[] args) {
        // Создаем шаги
        ILineStep step1 = new CaseStep();
        ILineStep step2 = new MotherboardStep();
        ILineStep step3 = new MonitorStep();

        // Создаем линию
        AssemblyLine line = new AssemblyLine(step1, step2, step3);

        // Собираем новый ноутбук
        IProduct myLaptop = line.assembleProduct(new Laptop());

        // Вывод результата
        System.out.println(myLaptop);
    }
}