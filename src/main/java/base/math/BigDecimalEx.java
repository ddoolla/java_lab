package base.math;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 정확한 소수 계산을 위해 사용하는 클래스
 */
public class BigDecimalEx {
    public static void main(String[] args) {
        double dbVal = 0.1;
        BigDecimal bd1 = new BigDecimal(dbVal);
        BigDecimal bd2 = BigDecimal.valueOf(dbVal);
        BigDecimal bd3 = new BigDecimal("0.1");

        System.out.println("bd1 = " + bd1); // 0.1000000000000000055511151231257827021181583404541015625 [오차 발생]
        System.out.println("bd2 = " + bd2); // 0.1
        System.out.println("bd3 = " + bd3); // 0.1
        System.out.println("------------------------------");

        // ∴ 문자열을 사용하거나 valueOf 메서드를 사용하여 생성해야 안전하다.

        // ---------------------------------------------------------

        BigDecimal a = new BigDecimal("10.25");
        BigDecimal b = new BigDecimal("3.5");
        BigDecimal c = new BigDecimal("2");

        // 덧셈
        BigDecimal sum1 = a.add(b);
        BigDecimal sum2 = a.add(c);
        BigDecimal sum3 = b.add(c);

        System.out.println("sum1 = " + sum1); // 13.75
        System.out.println("sum2 = " + sum2); // 12.25
        System.out.println("sum3 = " + sum3); // 5.5
        System.out.println("------------------------------");

        // 뺄셈
        BigDecimal diff1 = a.subtract(b);
        BigDecimal diff2 = a.subtract(c);
        BigDecimal diff3 = b.subtract(c);

        System.out.println("diff1 = " + diff1); // 6.75
        System.out.println("diff2 = " + diff2); // 8.25
        System.out.println("diff3 = " + diff3); // 1.5
        System.out.println("------------------------------");

        // 곱샘
        BigDecimal mul1 = a.multiply(b);
        BigDecimal mul2 = a.multiply(c);
        BigDecimal mul3 = b.multiply(c);

        System.out.println("mul1 = " + mul1); // 35.875
        System.out.println("mul2 = " + mul2); // 20.50
        System.out.println("mul3 = " + mul3); // 7.0
        System.out.println("------------------------------");

        // 나눗샘
        a = new BigDecimal("10");
        b = new BigDecimal("2");
        c = new BigDecimal("3");

        // 결과가 정확히 끝나는 경우는 그냥 divide 가능.
        BigDecimal div1 = a.divide(b);

        // 아닌 경우 소수 자릿수와 반올림 방식을 지정해야 함.
        BigDecimal div2 = a.divide(c, 1, RoundingMode.CEILING);
        BigDecimal div3 = a.divide(c, 2 , RoundingMode.HALF_UP);
        BigDecimal div4 = a.divide(c, 3 , RoundingMode.FLOOR);

        System.out.println("div1 = " + div1); // 5
        System.out.println("div2 = " + div2); // 3.4
        System.out.println("div3 = " + div3); // 3.33
        System.out.println("div4 = " + div4); // 3.333
        System.out.println("------------------------------");

        // 반올림
        a = new BigDecimal("2.5");
        b = new BigDecimal("-2.5");

        // UP - 0에서 멀어지는 방향으로 올림
        BigDecimal positiveRounded0 = a.setScale(0, RoundingMode.UP);
        BigDecimal negativeRounded0 = b.setScale(0, RoundingMode.UP);

        System.out.println("positive rounded0 = " + positiveRounded0); // 3
        System.out.println("negative rounded0 = " + negativeRounded0); // -3

        // CEILING - 양수 방향으로 올림
        BigDecimal positiveRounded1 = a.setScale(0, RoundingMode.CEILING);
        BigDecimal negativeRounded1 = b.setScale(0, RoundingMode.CEILING);

        System.out.println("positive rounded1 = " + positiveRounded1); // 3
        System.out.println("negative rounded1 = " + negativeRounded1); // -2

        // HALF_UP 반올림 (절댓값 0.5 이상 UP, 미만 DOWN)
        BigDecimal positiveRounded2 = a.setScale(0, RoundingMode.HALF_UP);
        BigDecimal negativeRounded2 = b.setScale(0, RoundingMode.HALF_UP);

        System.out.println("positive rounded2 = " + positiveRounded2); // 3
        System.out.println("negative rounded2 = " + negativeRounded2); // -3

        // HALF_DOWN 반올림 (절댓값 0.5 초과 UP, 이하 DOWN)
        BigDecimal positiveRounded3 = a.setScale(0, RoundingMode.HALF_DOWN);
        BigDecimal negativeRounded3 = b.setScale(0, RoundingMode.HALF_DOWN);

        System.out.println("positive rounded3 = " + positiveRounded3); // 2
        System.out.println("negative rounded3 = " + negativeRounded3); // -2

        // FLOOR 내림 (음수 방향으로 내림)
        BigDecimal positiveRounded4 = a.setScale(0, RoundingMode.FLOOR);
        BigDecimal negativeRounded4 = b.setScale(0, RoundingMode.FLOOR);

        System.out.println("positive rounded4 = " + positiveRounded4); // 2
        System.out.println("negative rounded4 = " + negativeRounded4); // -3

        // DOWN 버림 (0으로 내림)
        BigDecimal positiveRounded5 = a.setScale(0, RoundingMode.DOWN);
        BigDecimal negativeRounded5 = b.setScale(0, RoundingMode.DOWN);

        System.out.println("positive rounded5 = " + positiveRounded5); // 2
        System.out.println("negative rounded5 = " + negativeRounded5); // -2
        System.out.println("------------------------------");

        // 비교
        a = new BigDecimal("2");
        b = new BigDecimal("1");
        System.out.println("[a > b] a.compareTo(b) = " + a.compareTo(b)); // 1 = a > b

        a = new BigDecimal("1");
        b = new BigDecimal("2");
        System.out.println("[a < b] a.compareTo(b) = " + a.compareTo(b)); // -1 = a < b

        a = new BigDecimal("1");
        b = new BigDecimal("1");
        System.out.println("[a = b] a.compareTo(b) = " + a.compareTo(b)); // 0 = a = b
        System.out.println("------------------------------");

        // 문자열 변환
        String strVal = a.toPlainString();
        System.out.println("strVal = " + strVal);
        System.out.println("------------------------------");
    }
}
