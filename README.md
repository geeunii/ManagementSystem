# ManagementSystem

> Java와 MySQL을 활용한 CLI 기반 학생 및 직원 정보 관리 시스템

## 📋 프로젝트 소개

ManagementSystem은 학생과 직원(정규직/시간제)의 정보를 효율적으로 관리할 수 있는 데이터베이스 기반 관리 시스템입니다. 
명령줄 인터페이스(CLI)를 통해 직관적인 사용자 경험을 제공하며, JDBC를 활용한 데이터베이스 연동과 DAO 패턴을 적용하여 구조적으로 설계되었습니다.

### 주요 특징

- **MVC 패턴 기반 아키텍처**: Controller, Model(DAO), View의 명확한 역할 분리
- **DAO 패턴 적용**: 데이터베이스 로직과 비즈니스 로직의 완전한 분리
- **Singleton 패턴**: 효율적인 리소스 관리를 위한 싱글톤 구현
- **JDBC 기반 DB 연동**: MySQL 데이터베이스와의 안정적인 연결
- **실시간 데이터 처리**: 입력 시 자동으로 총점, 평균, 등급 계산

---

## 🚀 주요 기능

### 학생 관리
- ✅ 학생 정보 등록 (학번, 이름, 과목별 점수)
- ✅ 학생 정보 수정 및 삭제
- ✅ 전체 학생 조회 (이름순/학번순/성적순 정렬)
- ✅ 특정 학생 검색
- ✅ 자동 성적 계산 (총점, 평균, 학점)

### 직원 관리 (예정)
- 정규직 직원의 성과 평가 및 급여 관리
- 시간제 직원의 시급 기반 급여 자동 계산

---

## 🛠 기술 스택

- **Language**: Java 17 (Amazon Corretto)
- **Database**: MySQL 8.0.x
- **JDBC Driver**: MySQL Connector/J 8.0.22
- **Library**: Lombok 1.18.34
- **IDE**: IntelliJ IDEA

---

## 📦 설치 및 실행

### 1. 요구 사항

- Java JDK 17 이상
- MySQL 8.0.x 이상
- MySQL Connector/J 8.0.22

### 2. 프로젝트 클론

```bash
git clone https://github.com/geeunii/ManagementSystem.git
cd ManagementSystem
```

### 3. 데이터베이스 설정

#### MySQL 데이터베이스 및 사용자 생성

```sql
-- 데이터베이스 생성
CREATE DATABASE ManagementSystem;

-- 사용자 생성 및 권한 부여
CREATE USER 'MSAdmin'@'localhost' IDENTIFIED BY 'MSAdmin';
GRANT ALL PRIVILEGES ON ManagementSystem.* TO 'MSAdmin'@'localhost';
FLUSH PRIVILEGES;
```

#### 테이블 생성

```sql
USE ManagementSystem;

-- 학생 테이블
CREATE TABLE Student (
    sno VARCHAR(20) PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    korean INT CHECK(korean >= 0 AND korean <= 100),
    english INT CHECK(english >= 0 AND english <= 100),
    math INT CHECK(math >= 0 AND math <= 100),
    science INT CHECK(science >= 0 AND science <= 100)
);

-- 정규직 직원 테이블 (향후 구현 예정)
CREATE TABLE Fulltime (
    empno VARCHAR(20) PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    result INT,
    basicsalary INT
);

-- 시간제 직원 테이블 (향후 구현 예정)
CREATE TABLE Parttime (
    empno VARCHAR(20) PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    hourwage INT,
    workhour INT
);
```

### 4. 데이터베이스 연결 설정

`util/dbinfo.properties` 파일이 이미 설정되어 있습니다:

```properties
driver = com.mysql.cj.jdbc.Driver
url = jdbc:mysql://localhost:3306/ManagementSystem?serverTimezone=Asia/Seoul
username = MSAdmin
password = MSAdmin
```

> 다른 설정을 사용하려면 이 파일을 수정하세요.

### 5. 프로젝트 컴파일 및 실행

```bash
# 컴파일
javac -encoding UTF-8 -d out/production/ManagementSystem \
  -cp ".:lib/mysql-connector-java-8.0.22.jar:lib/lombok-1.18.34.jar" \
  $(find . -name "*.java")

# 실행
java -cp "out/production/ManagementSystem:lib/mysql-connector-java-8.0.22.jar" \
  view.MainMenu
```

---

## 📂 프로젝트 구조

```
ManagementSystem/
├── controller/              # 컨트롤러 계층 (비즈니스 로직 처리)
│   ├── Controller.java      # 컨트롤러 인터페이스
│   └── ControllerImpl.java  # 컨트롤러 구현체 (Singleton)
│
├── model/                   # 모델 계층 (데이터 접근)
│   ├── DBCommon.java        # 공통 DAO 인터페이스
│   ├── Student.java         # 학생 관련 인터페이스
│   └── StudentDAO.java      # 학생 DAO 구현체 (Singleton)
│
├── vo/                      # Value Object (데이터 전송 객체)
│   ├── PersonVO.java        # 추상 부모 클래스
│   └── StudentVO.java       # 학생 데이터 객체
│
├── view/                    # 뷰 계층 (사용자 인터페이스)
│   └── MainMenu.java        # CLI 메뉴 시스템
│
├── util/                    # 유틸리티
│   ├── DBUtil.java          # 데이터베이스 연결 유틸리티
│   └── dbinfo.properties    # DB 설정 파일
│
├── LICENSE                  # MIT 라이선스
└── README.md               # 프로젝트 문서
```

---

## 💡 사용 예시

### 메인 메뉴

```
------------------------------
-       매니지먼트 시스템       -
------------------------------
1. 학생관리		2. 직원관리
3. 알바관리		4. 시스템 종료
------------------------------
입력: 1
```

### 학생 관리 메뉴

```
------------------------------
-       학생 관리 시스템       -
------------------------------
1. 학생 입력		2. 학생 삭제
3. 학생 수정		4. 학생 명단보기
5. 학생 검색		6. 종료
------------------------------
입력: 1
```

### 학생 정보 입력

```
------------------------------
학번: 2024001
이름: 홍길동
국어 점수: 85
영어 점수: 90
수학 점수: 88
과학 점수: 92
------------------------------
```

### 학생 명단 조회 (성적순)

```
학번        이름        국어        영어        수학        과학        합계        평균        등급
------------------------------------------------------------------------------------------------
2024001    홍길동       85         90         88         92         355        88.8       B
```

---

## 🔍 핵심 설계 패턴

### 1. DAO (Data Access Object) 패턴

데이터베이스 접근 로직을 별도의 객체로 분리하여 관심사를 명확히 구분했습니다.

```java
// StudentDAO - 데이터베이스 접근만 담당
public class StudentDAO implements Student {
    private static StudentDAO dao;
    
    public static StudentDAO getInstance() {
        if (dao == null) dao = new StudentDAO();
        return dao;
    }
    
    @Override
    public void input(PersonVO personVO) {
        // DB INSERT 로직
    }
}
```

**장점**:
- 관심사의 분리 (Separation of Concerns)
- 유지보수 용이성 (DB 변경 시 DAO만 수정)
- 재사용성 증가 (여러 컨트롤러에서 동일한 DAO 호출 가능)

### 2. Singleton 패턴

리소스를 효율적으로 관리하기 위해 DAO와 Controller에 싱글톤 패턴을 적용했습니다.

```java
private static ControllerImpl service;

public static ControllerImpl getInstance() {
    if (service == null) service = new ControllerImpl();
    return service;
}
```

### 3. Template Method 패턴

공통 데이터베이스 작업을 `DBCommon` 인터페이스로 정의하여 일관성을 유지했습니다.

---

## 🎯 학습 포인트

이 프로젝트를 통해 다음을 학습했습니다:

1. **JDBC 프로그래밍**: `Connection`, `PreparedStatement`, `ResultSet` 활용
2. **데이터베이스 설계**: 정규화, 제약조건, 테이블 관계 설정
3. **디자인 패턴**: DAO, Singleton, Template Method 패턴 적용
4. **예외 처리**: `try-catch-finally`를 통한 안전한 리소스 관리
5. **코드 구조화**: 패키지 분리와 계층형 아키텍처 설계
6. **Lombok 활용**: 보일러플레이트 코드 최소화

---

## 🔧 향후 개선 방향

### 단기 목표
- [ ] `delete()` 메서드 구현 완료
- [ ] `totalSearch()` 정렬 기능 완성
- [ ] 정규직/시간제 직원 관리 기능 구현
- [ ] 입력 유효성 검증 강화

### 중장기 목표
- [ ] Connection Pool 도입 (HikariCP)
- [ ] Prepared Statement 재사용 최적화
- [ ] 트랜잭션 처리 추가
- [ ] 로깅 시스템 도입 (Log4j2)
- [ ] GUI 버전 개발 (JavaFX)
- [ ] RESTful API 서버로 확장 (Spring Boot)

---

## 🤝 기여 방법

1. 이 저장소를 Fork 합니다
2. 새로운 브랜치를 생성합니다 (`git checkout -b feature/AmazingFeature`)
3. 변경사항을 커밋합니다 (`git commit -m 'Add some AmazingFeature'`)
4. 브랜치에 푸시합니다 (`git push origin feature/AmazingFeature`)
5. Pull Request를 생성합니다

---

## 📝 라이선스

이 프로젝트는 MIT 라이선스를 따릅니다. 자세한 내용은 [LICENSE](LICENSE) 파일을 참고하세요.

---

## 📚 참고 자료

- [MySQL 공식 문서](https://dev.mysql.com/doc/)
- [Java JDBC 튜토리얼](https://docs.oracle.com/javase/tutorial/jdbc/)
- [Effective Java 3/E](https://www.oreilly.com/library/view/effective-java/9780134686097/)
- [디자인 패턴 (GoF)](https://www.yes24.com/Product/Goods/17525598)

---

## ⚠️ 알려진 이슈

- `StudentDAO.delete()` 메서드가 아직 구현되지 않았습니다
- `StudentDAO.totalSearch()` 정렬 로직이 완성되지 않았습니다
- 점수 입력 시 범위 검증이 입력 후에만 이루어집니다

---

<div align="center">

**⭐ 이 프로젝트가 도움이 되셨다면 Star를 눌러주세요! ⭐**

</div>
