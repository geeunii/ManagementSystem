package model;

import util.DBUtil;
import vo.StudentVO;

import java.sql.*;
import java.util.ArrayList;

/**
 * 학생 데이터를 관리하기 위한 데이터 접근 객체임. (DAO)
 * 데이터베이스에 연결되어 학생 데이터를 추가, 삭제, 수정, 검색, 정렬하는 기능을 제공.
 * <p>
 * 주요 기능
 * - 데이터베이스 연결 및 쿼리 실행
 * - 학생 데이터 추가, 변경, 삭제, 정렬
 * - 합계, 평균, 등급 계산
 **/
public class StudentDAO implements Student {

    /**
     * 싱글톤(singleton)으로 구현된 DAO 인스턴스
     **/
    private static StudentDAO dao;

    /**
     * 생성자를 private 로 설정하여, 외부에서의 객체 생성을 제한함.
     **/
    private StudentDAO() {

    }

    /**
     * DAO 인스턴스를 반환하는 public 싱글톤 메서드.
     *
     * @return {@code StudentDAO} 인스턴스
     **/
    public static StudentDAO getInstance() {
        if (dao == null)
            dao = new StudentDAO();
        return dao;
    }

    /**
     * 학생 데이터 관리 리스트
     **/
    private ArrayList<StudentVO> studentList = new ArrayList<>();

    /**
     * 데이터베이스 연결과 수행 객체
     */
    private Connection connection;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;
    private Statement statement;

    /**
     * 데이터베이스 연결 종료 메서드
     * ResultSet, Statement, PreparedStatement, Connection 객체를 닫는다.
     */
    private void disconnect() {
        if (resultSet != null)
            try {
                resultSet.close();
            } catch (SQLException e) {

            }
        if (statement != null)
            try {
                resultSet.close();
            } catch (SQLException e) {

            }
        if (preparedStatement != null)
            try {
                resultSet.close();
            } catch (SQLException e) {

            }
        if (connection != null)
            try {
                resultSet.close();
            } catch (SQLException e) {

            }
    }

    /**
     * 데이터베이스 연결 메서드
     * DB 에서 'Student' 테이블의 데이터를 읽어와서 studentList 에 저장한다.
     */
    private void connect() {
        try {
            connection = DBUtil.getConnection();
            String sql = " select * from Student ";
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                StudentVO studentVO = new StudentVO();

                studentVO.setSno(resultSet.getString("sno"));

                studentVO.setName(resultSet.getString("name"));

                studentVO.setKorean(resultSet.getInt("korean"));
                studentVO.setEnglish(resultSet.getInt("english"));
                studentVO.getMath(resultSet.getInt("math"));
                studentVO.getScience(resultSet.getInt("science"));

                // 합계 평균 등급 계산
                this.total(studentVO);
                this.average(studentVO);
                this.grade(studentVO);

                // 학생 정보 보관 리스트에 추가
                studentList.add(studentVO);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            disconnect();
        }
    }

    @Override
    public void total(StudentVO vo) {

    }

    @Override
    public void average(StudentVO vo) {

    }

    @Override
    public void grade(StudentVO vo) {

    }

    @Override
    public void input(StudentVO student) {

    }

    @Override
    public void delete(StudentVO student) {

    }

    @Override
    public void update(StudentVO student) {

    }

    @Override
    public void totalSearch(int sortNum) {

    }

    @Override
    public void search(String searchNum) {

    }

    @Override
    public void sort(int sortNum) {

    }
}
