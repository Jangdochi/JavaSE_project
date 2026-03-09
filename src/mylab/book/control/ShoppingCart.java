package mylab.book.control;

import mylab.book.entity.*;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private List<Publication> items;

    public ShoppingCart() {
        items = new ArrayList<>();
    }

    public void addItem(Publication item) {
        items.add(item);
        System.out.println(item.getTitle() + "이(가) 장바구니에 추가되었습니다.");
    }

    public boolean removeItem(String title) {

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).getTitle().equals(title)) {

                Publication removed = items.remove(i);

                System.out.println(removed.getTitle() + "이(가) 장바구니에서 제거되었습니다.");
                return true;
            }
        }

        System.out.println("해당 제목의 출판물을 찾을 수 없습니다.");
        return false;
    }
}