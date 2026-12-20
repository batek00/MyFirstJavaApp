import java.util.Scanner;

public class lr3
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите запланированный бюджет: ");
        double budgetPlanned = in.nextDouble();

        System.out.println("Введите запланированный срок выполнения проекта (в месяцах): ");
        double deadlinePlanned = in.nextDouble();

        System.out.println("Введите время проверки с начала проекта (в месяцах): ");
        double checkTime = in.nextDouble();

        System.out.println("Введите степень готовности проекта на момент проверки (в % от 0 до 100, не включая 0): ");
        double readiness = in.nextDouble();

        if ((readiness <= 0) || (readiness > 100)) {
            System.out.println("Готовность должна быть больше 0 и не больше 100");
            return;
        }

        System.out.println("Введите расходы на момент проверки: ");
        double budgetSpent = in.nextDouble();

        double deadlineReal = checkTime * 100 / readiness;
        double budgetReal = budgetSpent * 100 / readiness;

        if (deadlineReal > deadlinePlanned) {
            System.out.printf("Задержка сроков: %.2f мес.\n", deadlineReal - deadlinePlanned);
        } else {
            System.out.println("Задержки сроков нет");
        }

        if (budgetReal > budgetPlanned) {
            System.out.printf("Перерасход бюджета: %.2f у.е.\n", budgetReal - budgetPlanned);
        } else {
            System.out.println("Перерасхода бюджета нет");
        }
    }
}
