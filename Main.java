//자바프로그래밍
//week10 Lab06_GUI 만들기
//2022136080 윤해인
package org.example;
import javax.swing.*;
import java.awt.*; // 메뉴를 많이(10개 이상)만들어서 어ㄸ/ㅓㄴ 일이 생기는지 확인

public class Main {
    public static void main(String[] args) {
        // 1. 프레임 생성
        JFrame frame = new JFrame("Step 1 - Kiosk Layout");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 닫기 버튼
        frame.setLocationRelativeTo(null); //?
        frame.setSize(900, 500); // a. 사이즈 (900x500) 지정
        frame.setLayout(new BorderLayout()); // b. BorderLayout 사용

        // 2. 상단 패널 (텍스트)
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.LIGHT_GRAY); // 배경 색상 설정

        JLabel label = new JLabel("Cafe Kiosk");
        // d. JLabel 추가+폰트 설정
        Font font = new Font("Serif", Font.BOLD, 30);
        label.setFont(font);
        topPanel.add(label);

        // 3. 왼쪽 패널
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(Color.GRAY);
        leftPanel.add(new JLabel("메뉴 영역"));

        // 3. 중앙
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(new JLabel("장바구니 영역"));

        // 4. 하단
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(new Color(240, 240, 255));
        bottomPanel.add(new JLabel("합계 / 버튼 영역"));

        // 5. 패널을 프레임에 배치
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(leftPanel, BorderLayout.WEST);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // 6. 표시
        frame.setVisible(true);
    }
}
