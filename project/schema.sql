-- =====================================================
-- 수능 영어 교육 플랫폼 DB 스키마 (MariaDB 10.x)
-- 실행: mariadb -u root -p < schema.sql
-- =====================================================

CREATE DATABASE IF NOT EXISTS english_platform
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE english_platform;

-- 재실행 가능하도록 (자식 테이블 → 부모 테이블 순서로 삭제)
SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS `comment`;
DROP TABLE IF EXISTS post;
DROP TABLE IF EXISTS homework_submission;
DROP TABLE IF EXISTS homework_question;
DROP TABLE IF EXISTS lecture_progress;
DROP TABLE IF EXISTS lecture;
DROP TABLE IF EXISTS course;
DROP TABLE IF EXISTS word;
DROP TABLE IF EXISTS member;
SET FOREIGN_KEY_CHECKS = 1;

-- 1. 회원
CREATE TABLE member (
  id          BIGINT       NOT NULL AUTO_INCREMENT,
  login_id    VARCHAR(30)  NOT NULL,
  password    VARCHAR(255) NOT NULL,              -- BCrypt 해시 저장
  name        VARCHAR(30)  NOT NULL,
  email       VARCHAR(100) NOT NULL,
  role        VARCHAR(20)  NOT NULL DEFAULT 'STUDENT',
  created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  CONSTRAINT uk_member_login_id UNIQUE (login_id),
  CONSTRAINT uk_member_email    UNIQUE (email),
  CONSTRAINT ck_member_role     CHECK (role IN ('STUDENT', 'ADMIN'))
) ENGINE=InnoDB;

-- 2. 강좌
CREATE TABLE course (
  id          BIGINT       NOT NULL AUTO_INCREMENT,
  title       VARCHAR(100) NOT NULL,
  description VARCHAR(500),
  PRIMARY KEY (id)
) ENGINE=InnoDB;

-- 3. 강의 영상
CREATE TABLE lecture (
  id            BIGINT       NOT NULL AUTO_INCREMENT,
  course_id     BIGINT       NOT NULL,
  title         VARCHAR(100) NOT NULL,
  description   TEXT,
  lecture_order INT          NOT NULL,
  video_url     VARCHAR(500) NOT NULL,
  created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  CONSTRAINT fk_lecture_course FOREIGN KEY (course_id)
    REFERENCES course (id) ON DELETE RESTRICT,
  CONSTRAINT uk_lecture_order UNIQUE (course_id, lecture_order)
) ENGINE=InnoDB;

-- 4. 수강 진도
CREATE TABLE lecture_progress (
  id           BIGINT   NOT NULL AUTO_INCREMENT,
  member_id    BIGINT   NOT NULL,
  lecture_id   BIGINT   NOT NULL,
  completed_at DATETIME NULL,                     -- NULL이면 미완료
  PRIMARY KEY (id),
  CONSTRAINT fk_progress_member  FOREIGN KEY (member_id)
    REFERENCES member (id)  ON DELETE RESTRICT,
  CONSTRAINT fk_progress_lecture FOREIGN KEY (lecture_id)
    REFERENCES lecture (id) ON DELETE RESTRICT,
  CONSTRAINT uk_progress UNIQUE (member_id, lecture_id)
) ENGINE=InnoDB;

-- 5. 숙제 문제 (빈칸 1개 = 1행)
CREATE TABLE homework_question (
  id             BIGINT       NOT NULL AUTO_INCREMENT,
  lecture_id     BIGINT       NOT NULL,
  question_order INT          NOT NULL,
  sentence       VARCHAR(500) NOT NULL,           -- 예: She ___ to school every day.
  answer         VARCHAR(100) NOT NULL,
  explanation    TEXT,
  PRIMARY KEY (id),
  CONSTRAINT fk_question_lecture FOREIGN KEY (lecture_id)
    REFERENCES lecture (id) ON DELETE RESTRICT,
  CONSTRAINT uk_question_order UNIQUE (lecture_id, question_order)
) ENGINE=InnoDB;

-- 6. 숙제 제출 기록 (재제출 허용 → UNIQUE 없음)
CREATE TABLE homework_submission (
  id           BIGINT   NOT NULL AUTO_INCREMENT,
  member_id    BIGINT   NOT NULL,
  lecture_id   BIGINT   NOT NULL,
  score        INT      NOT NULL,
  submitted_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  CONSTRAINT fk_submission_member  FOREIGN KEY (member_id)
    REFERENCES member (id)  ON DELETE RESTRICT,
  CONSTRAINT fk_submission_lecture FOREIGN KEY (lecture_id)
    REFERENCES lecture (id) ON DELETE RESTRICT
) ENGINE=InnoDB;

-- 7. 단어
CREATE TABLE word (
  id               BIGINT       NOT NULL AUTO_INCREMENT,
  day              INT          NOT NULL,
  english          VARCHAR(50)  NOT NULL,
  meaning          VARCHAR(100) NOT NULL,
  part_of_speech   VARCHAR(20),
  example_sentence VARCHAR(255),
  PRIMARY KEY (id)
) ENGINE=InnoDB;

-- 8. 게시글 (자유게시판 / 문의게시판)
CREATE TABLE post (
  id         BIGINT       NOT NULL AUTO_INCREMENT,
  member_id  BIGINT       NOT NULL,
  type       VARCHAR(20)  NOT NULL,
  title      VARCHAR(100) NOT NULL,
  content    TEXT         NOT NULL,
  view_count INT          NOT NULL DEFAULT 0,
  created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME     NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  CONSTRAINT fk_post_member FOREIGN KEY (member_id)
    REFERENCES member (id) ON DELETE RESTRICT,
  CONSTRAINT ck_post_type CHECK (type IN ('FREE', 'INQUIRY','NOTICE'))
) ENGINE=InnoDB;

-- 9. 댓글 (문의 답변 포함)
CREATE TABLE `comment` (
  id         BIGINT   NOT NULL AUTO_INCREMENT,
  post_id    BIGINT   NOT NULL,
  member_id  BIGINT   NOT NULL,
  content    TEXT     NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  CONSTRAINT fk_comment_post   FOREIGN KEY (post_id)
    REFERENCES post (id)   ON DELETE CASCADE,
  CONSTRAINT fk_comment_member FOREIGN KEY (member_id)
    REFERENCES member (id) ON DELETE RESTRICT
) ENGINE=InnoDB;

-- 조회 성능용 인덱스 (FK 컬럼은 자동 생성되므로 나머지만)
CREATE INDEX idx_post_type_created ON post (type, created_at);
CREATE INDEX idx_word_day ON word (day);

-- 초기 데이터: 강좌 1개
INSERT INTO course (title, description)
VALUES ('Syntax Intermediate', '수능 영어 구문 중급 강의');
