package controller;

import service.MenuService;
import vo.Menu;

import java.util.List;
import java.util.Scanner;

public class MenuController {

    private MenuService service = new MenuService();
    private Scanner sc = new Scanner(System.in);

    public void start() {

        service.loadFromCSV();

        while (true) {

            System.out.println("\n1.추가 2.조회 3.삭제 4.종료");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addMenu(); break;
                case 2: showMenu(); break;
                case 3: deleteMenu(); break;
                case 4:
                    service.saveToCSV();
                    System.out.println("종료");
                    return;
            }
        }
    }

    private void addMenu() {
        System.out.print("번호: ");
        int id = sc.nextInt();

        System.out.print("이름: ");
        String name = sc.next();

        System.out.print("가격: ");
        int price = sc.nextInt();

        System.out.print("카테고리: ");
        String category = sc.next();

        System.out.print("판매여부(true/false): ");
        boolean sale = sc.nextBoolean();

        service.addMenu(new Menu(id, name, price, category, sale));
    }

    private void showMenu() {
        List<Menu> list = service.getMenuList();
        for (Menu m : list) {
            System.out.println(m);
        }
    }

    private void deleteMenu() {
        System.out.print("삭제할 번호: ");
        int id = sc.nextInt();
        service.deleteMenu(id);
    }
}