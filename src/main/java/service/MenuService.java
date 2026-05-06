package service;

import vo.Menu;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MenuService {

    private List<Menu> menuList = new ArrayList<>();
    private final String FILE_NAME = "menu.csv";

    // ── CSV 로드 ─────────────────────
    public void loadFromCSV() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                Menu menu = new Menu(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        data[3],
                        Boolean.parseBoolean(data[4])
                );

                menuList.add(menu);
            }

        } catch (Exception e) {
            System.out.println("파일 없음 (최초 실행)");
        }
    }

    // ── CSV 저장 ─────────────────────
    public void saveToCSV() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Menu m : menuList) {
                bw.write(m.getId() + "," + m.getName() + "," + m.getPrice()
                        + "," + m.getCategory() + "," + m.isSale());
                bw.newLine();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ── CRUD ─────────────────────

    public void addMenu(Menu menu) {
        menuList.add(menu);
    }

    public List<Menu> getMenuList() {
        return menuList;
    }

    public Menu findById(int id) {
        for (Menu m : menuList) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public void deleteMenu(int id) {
        menuList.removeIf(m -> m.getId() == id);
    }
}