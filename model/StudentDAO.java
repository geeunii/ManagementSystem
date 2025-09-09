package model;

import util.DBUtil;
import view.MainMenu;
import vo.PersonVO;
import vo.StudentVO;

import java.sql.*;
import java.util.ArrayList;


/**
 * {@code StudentDAO} 클래스는 학생 데이터를 관리하기 위한 데이터 접근 객체(DAO)입니다.
 * 데이터베이스에 연결되어 학생 데이터를 추가, 삭제, 수정, 검색, 정렬하는 기능을 제공합니다.
 * <p>
 * 이 클래스는 다음과 같은 주요 기능을 포함합니다:
 * - 데이터베이스 연결 및 쿼리 실행
 * - 학생 데이터 추가, 변경, 삭제 및 정렬
 * - 합계, 평균, 등급 계산
 */
public class StudentDAO implements Student {
    /**
     * 싱글톤(Singleton)으로 구현된 DAO 인스턴스
     */
    private static StudentDAO dao;

    /**
     * 생성자를 private 로 설정하여, 외부에서의 객체 생성을 제한합니다.
     */
    private StudentDAO() {
    }

    /**
     * DAO 인스턴스를 반환하는 싱글톤(Singleton) 메서드
     *
     * @return {@code StudentDAO} 인스턴스
     */
    public static StudentDAO getInstance() {
        if (dao == null) dao = new StudentDAO();

        return dao;
    }

    /**
     * 학생 데이터 관리 리스트
     */
    private ArrayList<StudentVO> studentlist = new ArrayList<>();
    /**
     * 데이터베이스 연결 객체
     */
    private Connection conn;
    /**
     * SQL 문 실행을 위한 PreparedStatement 객체
     */
    private PreparedStatement pstmt;
    /**
     * SQL 문 실행을 위한 Statement 객체
     */
    private Statement stmt;
    /**
     * SQL 쿼리 결과를 저장하는 ResultSet 객체
     */
    private ResultSet rs;

    /**
     * 데이터베이스 연결 종료 메서드
     * 사용한 ResultSet, Statement, PreparedStatement, Connection 객체를 닫습니다.
     */
    private void disConnect() {
        if (rs != null) try {
            rs.close();
        } catch (SQLException e) {
        }
        if (stmt != null) try {
            stmt.close();
        } catch (SQLException e) {
        }
        if (pstmt != null) try {
            pstmt.close();
        } catch (SQLException e) {
        }
        if (conn != null) try {
            conn.close();
        } catch (SQLException e) {
        }
    }

    /**
     * 데이터베이스 연결 및 학생 데이터 읽어오기
     * DB 에서 `Student` 테이블의 데이터를 읽어와 `studentlist` 리스트에 저장합니다.
     */
    private void connect() {
        try {
            conn = DBUtil.getConnection();
            String sql = " select * from student ";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                StudentVO studentVO = new StudentVO();

                studentVO.setSno(rs.getString("sno"));
                studentVO.setName(rs.getString("name"));
                studentVO.setKorean(rs.getInt("korean"));
                studentVO.setEnglish(rs.getInt("english"));
                studentVO.setMath(rs.getInt("math"));
                studentVO.setScience(rs.getInt("science"));

                if (studentVO.getKorean() < 0) studentVO.setKorean(0);
                else if (studentVO.getKorean() > 100) studentVO.setKorean(100);
                if (studentVO.getEnglish() < 0) studentVO.setEnglish(0);
                else if (studentVO.getEnglish() > 100) studentVO.setEnglish(100);
                if (studentVO.getMath() < 0) studentVO.setMath(0);
                else if (studentVO.getMath() > 100) studentVO.setMath(100);
                if (studentVO.getScience() < 0) studentVO.setScience(0);
                else if (studentVO.getScience() > 100) studentVO.setScience(100);

                // 합계, 평균, 등급 계산
                this.total(studentVO);
                this.average(studentVO);
                this.grade(studentVO);

                // 리스트에 추가
                studentlist.add(studentVO);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            disConnect();
        }
    }

    /**
     * 학생 데이터를 추가합니다.
     * <p>
     * 데이터베이스와 리스트에 해당 학생 정보를 추가합니다.
     * 추가된 데이터에 따라 합계, 평균, 등급 을 계산합니다.
     *
     * @param personVO 추가할 학생 데이터
     */
    @Override
    public void input(PersonVO personVO) {
        StudentVO newStudent = (StudentVO) personVO;

        // studentlist 가 비어있으면 DB 에서 데이터 읽어오기
        if (studentlist.size() == 0) {
            this.connect();
        }

        try {
            conn = DBUtil.getConnection();

            // INSERT SQL 직접 작성
            String sql = "INSERT INTO STUDENT (SNO, NAME, KOREAN, ENGLISH, MATH, SCIENCE) VALUES (?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, newStudent.getSno());
            pstmt.setString(2, newStudent.getName());
            pstmt.setInt(3, newStudent.getKorean());
            pstmt.setInt(4, newStudent.getEnglish());
            pstmt.setInt(5, newStudent.getMath());
            pstmt.setInt(6, newStudent.getScience());

            int result = pstmt.executeUpdate(); // 실행

            if (result == 0) {
                System.out.println("DB INSERT Failed!");
            } else {
                // 점수 유효성 체크 (0~100 사이 값으로 보정)
                if (newStudent.getKorean() < 0) newStudent.setKorean(0);
                else if (newStudent.getKorean() > 100) newStudent.setKorean(100);

                if (newStudent.getEnglish() < 0) newStudent.setEnglish(0);
                else if (newStudent.getEnglish() > 100) newStudent.setEnglish(100);

                if (newStudent.getMath() < 0) newStudent.setMath(0);
                else if (newStudent.getMath() > 100) newStudent.setMath(100);

                if (newStudent.getScience() < 0) newStudent.setScience(0);
                else if (newStudent.getScience() > 100) newStudent.setScience(100);

                // 합계, 평균, 등급 계산
                this.total(newStudent);
                this.average(newStudent);
                this.grade(newStudent);

                // 리스트에 추가
                studentlist.add(newStudent);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            disConnect();
        }
    }


    /**
     * 학생 데이터를 수정합니다.
     * <p>
     * 데이터베이스와 리스트에서 해당 학생 정보를 갱신합니다.
     * 수정된 데이터에 따라 합계, 평균, 등급 등을 갱신하며 `studentlist` 내에서도 업데이트가 이루어집니다.
     *
     * @param personVO 수정할 학생 데이터 객체
     */
    @Override
    public void update(PersonVO personVO) {
        StudentVO updateStudent = (StudentVO) personVO; // personVO 객체를 할당받는 StudentVO 의 updateStudent 객체 생성.

        try {
            // conn 변수에 DB 객체 연결
            conn = DBUtil.getConnection();
            // UPDATE ~ SET ~ WHERE 을 사용하여 테이블(Student) 내용 수정
            String sql = "UPDATE Student SET name = ?, korean = ?, english = ?, math = ?, science = ? WHERE sno = ?";
            // 매개변수화 된 sql 문을 데이터베이스로 전송하기 위해 사용
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, updateStudent.getName());
            pstmt.setInt(2, updateStudent.getKorean());
            pstmt.setInt(3, updateStudent.getEnglish());
            pstmt.setInt(4, updateStudent.getMath());
            pstmt.setInt(5, updateStudent.getScience());
            pstmt.setString(6, updateStudent.getSno());

            int result = pstmt.executeUpdate(); // 실행

            if (result > 0) {
                System.out.println("\t" + updateStudent.getSno() + " 학생 정보가 성공적으로 수정되었습니다.");

                // studentlist 에서 동일한 학번을 가진 학생을 찾습니다.
                for (int i = 0; i < studentlist.size(); i++) {
                    if (studentlist.get(i).getSno().equals(updateStudent.getSno())) {

                        if (updateStudent.getKorean() < 0) updateStudent.setKorean(0);
                        else if (updateStudent.getKorean() > 100) updateStudent.setKorean(100);
                        if (updateStudent.getEnglish() < 0) updateStudent.setEnglish(0);
                        else if (updateStudent.getEnglish() > 100) updateStudent.setEnglish(100);
                        if (updateStudent.getMath() < 0) updateStudent.setMath(0);
                        else if (updateStudent.getMath() > 100) updateStudent.setMath(100);
                        if (updateStudent.getScience() < 0) updateStudent.setScience(0);
                        else if (updateStudent.getScience() > 100) updateStudent.setScience(100);

                        // 합계, 평균, 등급을 재계산합니다.
                        this.total(updateStudent);
                        this.average(updateStudent);
                        this.grade(updateStudent);

                        // 기존 데이터를 새로운 데이터로 교체(set)합니다.
                        studentlist.set(i, updateStudent);
                        break; // 교체가 끝났으므로 루프를 종료합니다.
                    }
                }
            } else {
                System.out.println("\t수정할 학생 정보를 찾지 못했습니다. 학번을 확인해주세요.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            disConnect();
        }
    }


    /**
     * 학생 데이터를 삭제합니다.
     * <p>
     * 데이터베이스와 `studentlist`에서 특정 ID에 해당하는 학생 데이터를 삭제합니다.
     * 삭제 실패 시 오류 메시지를 출력합니다.
     *
     * @param deleteNum 삭제할 학생의 ID
     */
    @Override
    public void delete(String deleteNum) {
        conn = DBUtil.getConnection();
    }


    /**
     * 전체 학생 데이터를 특정 조건에 따라 정렬하여 출력합니다.
     * <p>
     * `sortNum`에 따라 이름순(1), 학번순(2), 성적순(3) 등의 정렬을 수행하며,
     * 정렬된 데이터는 단순 출력 목적으로 사용됩니다.
     *
     * @param sortNum 정렬 조건을 나타내는 번호
     */
    public void totalSearch(int sortNum) {
    }


    /**
     * 특정 학생 데이터를 검색하여 출력합니다.
     * <p>
     * `studentlist`에 저장된 특정 ID를 가진 학생 데이터를 찾아 출력합니다.
     * 학생 데이터가 없으면 특별한 동작 없이 진행됩니다.
     *
     * @param searchNum 검색할 학생의 ID
     */
    @Override
    public void search(String searchNum) {
        // studentlist 가 비어있으면 DB 에서 데이터를 가져옵니다.
        if (studentlist.isEmpty()) {
            connect();
        }

        boolean flag = false; // 학생을 찾았는지 확인하기 위한 플래그

        for (StudentVO studentVO : studentlist) {
            // 입력받은 학번과 일치하는 학생 찾기.
            if (studentVO.getSno().equals(searchNum)) {
                String str = "\t%-10s%-10s%-10s%-10s%-10s%-10s%-10s%-10s%-5s\n";
                System.out.printf(str, "학번", "이름", "국어", "영어", "수학", "과학", "합계", "평균", "등급");
                System.out.println("\t--------------------------------------------------------------------");

                // 학생 정보 출력
                System.out.println(studentVO.toString());
                flag = true;
                break;
            }
        }

        if (!flag) {
            System.out.println("\t" + searchNum + "학생 정보를 찾지 못함.");
        }
    }


    /**
     * 학생 데이터를 정렬합니다.
     * <p>
     * `sortNum` 변수에 따라 학생 데이터를 다양한 기준으로 정렬합니다:
     * - 1: 이름순
     * - 2: 학번순
     * - 3: 성적순 (내림차순) 등
     *
     * @param sortNum 정렬 조건을 나타내는 번호
     */
    @Override
    public void sort(int sortNum) {
    }


    /**
     * 학생의 총점을 계산합니다.
     * <p>
     * 국어, 영어, 수학, 과학 점수를 합산하여 총점을 계산합니다.
     *
     * @param studentVO 총점을 계산할 학생 객체
     */
    public void total(StudentVO studentVO) {
        int total = studentVO.getKorean() + studentVO.getEnglish() + studentVO.getMath() + studentVO.getScience();
        studentVO.setTotal(total);
    }

    /**
     * 학생의 평균 점수를 계산합니다.
     * <p>
     * 총점을 과목 수로 나누어 평균값을 계산합니다.
     *
     * @param studentVO 평균 점수를 계산할 학생 객체
     */
    @Override
    public void average(StudentVO studentVO) {
        double average = studentVO.getTotal() / 4.0;
        studentVO.setAverage(average);
    }

    /**
     * 학생의 등급을 결정합니다.
     * <p>
     * 평균 점수에 따라 등급을 다음과 같이 지정합니다:
     * - 90점 이상: A
     * - 80점 이상: B
     * - 70점 이상: C
     * - 60점 이상: D
     * - 60점 미만: F
     *
     * @param studentVO 등급을 계산할 학생 객체
     */
    @Override
    public void grade(StudentVO studentVO) {
        String grade;
        if (studentVO.getAverage() >= 90) {
            grade = "A";
        } else if (studentVO.getAverage() >= 80) {
            grade = "B";
        } else if (studentVO.getAverage() >= 70) {
            grade = "C";
        } else if (studentVO.getAverage() >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }
        studentVO.setGrade(grade);
    }
}