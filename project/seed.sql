-- Demo seed data for the english_platform schema.
-- Run after schema.sql (which creates course id=1) against a fresh schema: mariadb -u root -p english_platform < seed.sql
-- Demo accounts share password DemoPass123!; replace this test data before real use.
USE english_platform;
START TRANSACTION;

INSERT INTO member (id, login_id, password, name, email, role) VALUES
(1,'student01','$2y$10$4IKXgVAFMNtWjYyH0cF0ouDo.m6YtAw7MKrQcDnQVsxQWQIFSTHjO','김민준','student01@example.com','STUDENT'),
(2,'student02','$2y$10$4IKXgVAFMNtWjYyH0cF0ouDo.m6YtAw7MKrQcDnQVsxQWQIFSTHjO','이서연','student02@example.com','STUDENT'),
(3,'student03','$2y$10$4IKXgVAFMNtWjYyH0cF0ouDo.m6YtAw7MKrQcDnQVsxQWQIFSTHjO','박지호','student03@example.com','STUDENT'),
(4,'student04','$2y$10$4IKXgVAFMNtWjYyH0cF0ouDo.m6YtAw7MKrQcDnQVsxQWQIFSTHjO','최하은','student04@example.com','STUDENT'),
(5,'student05','$2y$10$4IKXgVAFMNtWjYyH0cF0ouDo.m6YtAw7MKrQcDnQVsxQWQIFSTHjO','정도윤','student05@example.com','STUDENT'),
(6,'student06','$2y$10$4IKXgVAFMNtWjYyH0cF0ouDo.m6YtAw7MKrQcDnQVsxQWQIFSTHjO','한유진','student06@example.com','STUDENT'),
(7,'student07','$2y$10$4IKXgVAFMNtWjYyH0cF0ouDo.m6YtAw7MKrQcDnQVsxQWQIFSTHjO','윤서준','student07@example.com','STUDENT'),
(8,'student08','$2y$10$4IKXgVAFMNtWjYyH0cF0ouDo.m6YtAw7MKrQcDnQVsxQWQIFSTHjO','강지안','student08@example.com','STUDENT'),
(9,'student09','$2y$10$4IKXgVAFMNtWjYyH0cF0ouDo.m6YtAw7MKrQcDnQVsxQWQIFSTHjO','조현우','student09@example.com','STUDENT'),
(10,'admin01','$2y$10$4IKXgVAFMNtWjYyH0cF0ouDo.m6YtAw7MKrQcDnQVsxQWQIFSTHjO','관리자','admin01@example.com','ADMIN');

INSERT INTO course (id,title,description) VALUES
(2,'수능 영어 구문 중급','긴 문장의 구조를 분석하는 중급 과정'),
(3,'수능 어휘 필수 1','기출 빈출 어휘와 예문 학습'),
(4,'수능 어휘 필수 2','주제별 핵심 어휘 확장'),
(5,'독해 전략 기초','글의 중심 내용과 세부 정보를 찾는 연습'),
(6,'빈칸 추론 완성','논리 흐름을 활용한 빈칸 문제 풀이'),
(7,'문장 삽입과 순서','연결 표현과 지시어를 이용한 글의 흐름 분석'),
(8,'어법 핵심 정리','수능 필수 문법 개념과 적용'),
(9,'실전 모의고사 해설','실전 문제 풀이와 오답 분석'),
(10,'고난도 독해 특강','복합 주제와 추상적 지문 독해');

INSERT INTO lecture (id,course_id,title,description,lecture_order,video_url) VALUES
(1,1,'문장의 5형식','주어와 동사의 관계를 중심으로 문장 구조를 봅니다.',1,'https://example.com/videos/lecture-01'),
(2,2,'수식어구 끊어 읽기','수식어구의 경계를 표시하며 긴 문장을 분석합니다.',1,'https://example.com/videos/lecture-02'),
(3,3,'빈출 동사 어휘','기출에 자주 등장하는 동사와 쓰임을 정리합니다.',1,'https://example.com/videos/lecture-03'),
(4,4,'주제별 어휘: 과학','과학 지문에 자주 등장하는 어휘를 학습합니다.',1,'https://example.com/videos/lecture-04'),
(5,5,'주제문 찾기','문단의 중심 생각을 빠르게 파악합니다.',1,'https://example.com/videos/lecture-05'),
(6,6,'빈칸 앞뒤 단서','빈칸 주변의 논리적 단서를 활용합니다.',1,'https://example.com/videos/lecture-06'),
(7,7,'문장 삽입 단서','연결어와 대명사로 문장 위치를 결정합니다.',1,'https://example.com/videos/lecture-07'),
(8,8,'관계사 핵심','관계대명사와 관계부사 구문을 익힙니다.',1,'https://example.com/videos/lecture-08'),
(9,9,'실전 독해 세트 1','실전 지문을 풀고 선택지 근거를 확인합니다.',1,'https://example.com/videos/lecture-09'),
(10,10,'추상적 지문 읽기','핵심 개념과 글의 전개를 함께 추적합니다.',1,'https://example.com/videos/lecture-10');

INSERT INTO lecture_progress (id,member_id,lecture_id,completed_at) VALUES
(1,1,1,'2026-12-01 10:00:00'),(2,2,1,'2026-12-02 11:15:00'),(3,3,2,NULL),
(4,4,3,'2026-12-03 09:30:00'),(5,5,4,NULL),(6,6,5,'2026-12-04 14:20:00'),
(7,7,6,NULL),(8,8,7,'2026-12-05 16:45:00'),(9,9,8,NULL),(10,1,9,'2026-12-06 13:00:00');

INSERT INTO homework_question (id,lecture_id,question_order,sentence,answer,explanation) VALUES
(1,1,1,'She ___ to school every day.','goes','주어가 3인칭 단수이고 현재의 습관이므로 동사에 -s를 붙입니다.'),
(2,2,1,'The book that I bought ___ interesting.','is','주어의 핵심은 단수인 The book입니다.'),
(3,3,1,'The evidence ___ the theory.','supports','evidence는 단수 취급하는 불가산 명사입니다.'),
(4,4,1,'Plants ___ sunlight to grow.','need','일반적인 사실을 현재 시제로 표현합니다.'),
(5,5,1,'Although it was raining, we ___ the game.','continued','양보절 뒤에서 주절의 동사 continued가 필요합니다.'),
(6,6,1,'The more you practice, the more confident you ___.','become','the 비교급, the 비교급 구문입니다.'),
(7,7,1,'This is the place ___ we first met.','where','장소를 나타내는 선행사를 수식하는 관계부사입니다.'),
(8,8,1,'The student ___ essay won the prize was delighted.','whose','소유 관계를 나타내는 관계대명사 whose를 씁니다.'),
(9,9,1,'Neither answer ___ correct.','is','neither of/ neither answer는 단수 동사와 호응합니다.'),
(10,10,1,'It is essential that every member ___ on time.','be','essential 뒤 that절에는 동사원형을 쓰는 가정법 현재가 올 수 있습니다.');

INSERT INTO homework_submission (id,member_id,lecture_id,score,submitted_at) VALUES
(1,1,1,90,'2026-12-01 10:20:00'),(2,2,1,80,'2026-12-02 11:35:00'),(3,3,2,70,'2026-12-02 12:10:00'),
(4,4,3,100,'2026-12-03 09:50:00'),(5,5,4,60,'2026-12-03 15:00:00'),(6,6,5,90,'2026-12-04 14:40:00'),
(7,7,6,80,'2026-12-05 10:00:00'),(8,8,7,100,'2026-12-05 17:00:00'),(9,9,8,70,'2026-12-06 09:15:00'),
(10,1,9,90,'2026-12-06 13:20:00');

INSERT INTO word (id,day,english,meaning,part_of_speech,example_sentence) VALUES
(1,1,'analyze','분석하다','verb','We need to analyze the results carefully.'),
(2,1,'benefit','이익, 혜택','noun','Regular reading has many benefits.'),
(3,1,'contribute','기여하다','verb','Many factors contribute to success.'),
(4,1,'decline','감소하다, 거절하다','verb','The number of errors began to decline.'),
(5,1,'evidence','증거','noun','The evidence supports her explanation.'),
(6,2,'factor','요인','noun','Cost is an important factor.'),
(7,2,'generate','발생시키다','verb','The process can generate new ideas.'),
(8,2,'approach','접근법, 접근하다','noun','We tried a different approach.'),
(9,2,'significant','중요한, 상당한','adjective','The study found a significant difference.'),
(10,2,'maintain','유지하다','verb','It is difficult to maintain focus for hours.');

INSERT INTO post (id,member_id,type,title,content,view_count,created_at) VALUES
(1,1,'FREE','영어 공부 루틴 공유','매일 아침 단어를 복습하고 저녁에는 독해 한 지문을 풀고 있어요.',12,'2026-12-01 08:00:00'),
(2,2,'FREE','구문 강의 추천','긴 문장을 끊어 읽는 연습에 도움이 된 강의를 추천해 주세요.',8,'2026-12-01 09:30:00'),
(3,3,'INQUIRY','강의 진도 반영 문의','강의를 끝까지 봤는데 진도에 완료 표시가 되지 않습니다.',3,'2026-12-02 10:00:00'),
(4,4,'FREE','단어 암기 방법','예문과 함께 외우니 기억에 오래 남는 것 같아요.',21,'2026-12-02 12:10:00'),
(5,5,'NOTICE','12월 학습 안내','이번 달에는 독해 전략과 빈칸 추론 강의가 추가됩니다.',55,'2026-12-03 09:00:00'),
(6,6,'INQUIRY','비밀번호 변경 방법','계정 비밀번호를 변경하는 메뉴를 찾고 있습니다.',5,'2026-12-03 11:45:00'),
(7,7,'FREE','모의고사 오답 정리','틀린 문제는 근거 문장을 표시해 두고 다시 풀어보고 있습니다.',14,'2026-12-04 13:00:00'),
(8,8,'FREE','관계사 구분 질문','관계대명사와 관계부사를 구분하는 팁이 있을까요?',9,'2026-12-05 15:20:00'),
(9,9,'NOTICE','사이트 점검 안내','안정적인 서비스 제공을 위해 주말 새벽 점검이 예정되어 있습니다.',34,'2026-12-06 10:00:00'),
(10,10,'INQUIRY','학습 자료 다운로드','강의 자료를 내려받을 수 있는지 문의드립니다.',2,'2026-12-06 16:00:00');

INSERT INTO `comment` (id,post_id,member_id,content,created_at) VALUES
(1,1,2,'꾸준한 루틴이 중요하죠. 저도 참고할게요.','2026-12-01 08:30:00'),
(2,2,1,'수식어구 끊어 읽기 강의가 도움이 됐어요.','2026-12-01 10:00:00'),
(3,3,10,'브라우저를 새로고침한 뒤에도 동일하면 다시 문의해 주세요.','2026-12-02 10:30:00'),
(4,4,3,'저도 예문을 소리 내어 읽으니 기억하기 좋았습니다.','2026-12-02 13:00:00'),
(5,5,1,'학습 계획에 반영하겠습니다. 감사합니다.','2026-12-03 09:20:00'),
(6,6,10,'계정 메뉴의 프로필 설정에서 변경할 수 있습니다.','2026-12-03 12:00:00'),
(7,7,4,'근거 문장 표시 방법을 실천해 볼게요.','2026-12-04 14:00:00'),
(8,8,10,'장소나 시간을 나타내는 선행사인지 먼저 확인해 보세요.','2026-12-05 16:00:00'),
(9,9,5,'점검 일정 확인했습니다.','2026-12-06 10:30:00'),
(10,10,10,'해당 강의 페이지에서 자료 링크를 확인해 주세요.','2026-12-06 16:30:00');

COMMIT;
