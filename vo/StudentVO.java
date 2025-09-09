package vo;

/**
 * {@code StudentVO} 클래스는 학생 데이터를 저장하기 위한 모델 클래스입니다.
 * 학생의 동등성을 비교합니다.
 **/

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.util.Objects;

@Data
@AllArgsConstructor
@ToString
public class StudentVO implements Comparable<StudentVO> {
    private String sno; // 학번
    private String name; // 이름

    private int korean;
    private int english;
    private int math;
    private int science;

    private int total;
    private double average;
    private String grade;

    public StudentVO() {

    }

    /**
     * 학생의 동등성을 비교한다.
     * @param object 비교할 객체
     * @return 동일한 학번을 가진경우 {@code true} 그렇지 않으면 {@code false}
     * 학생의 학번을 기준으로 정렬
     **/
    @Override
    public boolean equals(Object obj) {
        StudentVO that = (StudentVO) obj;
        return Objects.equals(sno, that.sno);
    }

    /**
     * @param object 비교할 객체 {@code StudentVo} 객체
     * @return 학번의 문자열 비교 결과
     **/
    @Override
    public int compareTo(StudentVO o) {
        return this.sno.compareTo(o.sno);
    }

    /**
     * 학생 정보를 문자열로 변환합니다.
     * @return 포맷팅된 학생정보
     **/
    public String getFormattedString() {
        String str = "\t%-12s%-11s%-11d%-11d%-11d%-11d%-11d%-12.1f%-8s";
        return String.format(str, sno, name, korean, english, math, science, total, average, grade);
    }
}
