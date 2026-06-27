# InternshipManagement - Completed Full Project

Project đã được hoàn thiện theo file đặc tả Quản lý thực tập.

## Đã hoàn thiện

Tổng cộng: **44 API**

- Auth: 2 API
- Users: 7 API
- Students: 4 API
- Mentors: 4 API
- Internship Phases: 5 API
- Evaluation Criteria: 5 API
- Assessment Rounds: 5 API
- Round Criteria: 5 API
- Internship Assignments: 4 API
- Assessment Results: 3 API

## Tài khoản admin mặc định

Khi database rỗng, app tự tạo:

```text
username: admin
password: 123456
```

## Chạy project

Kiểm tra PostgreSQL đã có database:

```sql
CREATE DATABASE internship_management;
```

Cấu hình database trong:

```text
src/main/resources/application.properties
```

Mặc định:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/internship_management
spring.datasource.username=postgres
spring.datasource.password=25082006
```

Chạy app:

```bash
./gradlew bootRun
```

## Test Postman

- Hướng dẫn test: `docs/HUONG_DAN_TEST_TOAN_PROJECT.md`
- Collection: `postman/InternshipManagement_Full_Project.postman_collection.json`

## Lưu ý

- `studentId = userId` của user role STUDENT.
- `mentorId = userId` của user role MENTOR.
- `POST /api/users` hiện yêu cầu ADMIN token, đúng theo đặc tả.
- Nếu database đã có dữ liệu cũ, admin mặc định chỉ được seed khi bảng `users` đang rỗng.
