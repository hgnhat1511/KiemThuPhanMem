# Kiểm thử phần mềm

Repository lưu bài thực hành môn **Kiểm thử phần mềm**. Mỗi bài lab được đặt trong một thư mục riêng ở cấp gốc; README này giới thiệu chung cấu trúc repo và liên kết đến các bài hiện có.

## Thông tin môn học

- **Giảng viên:** ThS. Phạm Trọng Huynh
- **Sinh viên:** Nguyễn Văn Hoàng Nhật — 1250080125
- **Lớp:** 12_DH_CNPM2

## Danh sách bài lab

| Lab | Nội dung | Thư mục |
| --- | --- | --- |
| 01 | Kiểm thử đơn vị với JUnit | [LAB01](LAB01/) |

Các bài tiếp theo sẽ được bổ sung thành `LAB02/`, `LAB03/`… khi đến nội dung tương ứng trong học kỳ.

## Cấu trúc repository

```text
.
├── LAB01/                 Bài lab tuần 1
│   ├── Anh/               Ảnh minh chứng kết quả chạy test
│   ├── Lab01_JUnit/       Project Maven: JUnit, App và MathUtils
│   ├── Lab01_ThucHanh/    Project Maven: máy tính và xử lý chuỗi
│   └── *.docx             Báo cáo Lab 01
├── .gitignore             Các file và thư mục không đưa lên Git
└── README.md              Giới thiệu repository và các bài lab
```

Mỗi thư mục `LABxx/` chứa tài liệu, mã nguồn, bài thực hành và báo cáo của lab tương ứng. Các file đề bài và hướng dẫn riêng được giữ ở máy cá nhân, không đưa lên repository.

## LAB01 — Kiểm thử đơn vị với JUnit

Bài đầu tiên thực hành kiểm thử đơn vị Java bằng JUnit Jupiter: kiểm tra số chẵn, phép tính, chuỗi, số nguyên tố và số lớn nhất. Bài dùng `@Test`, `@ParameterizedTest`, `@ValueSource`, `@CsvSource` cùng các assertion phù hợp. Ảnh kết quả theo từng phần nằm trong [LAB01/Anh](LAB01/Anh/), báo cáo nằm trong thư mục `LAB01/`.

### Môi trường dùng cho LAB01

| Công cụ | Phiên bản |
| --- | --- |
| JDK | 21 |
| Apache NetBeans IDE | 25 |
| Apache Maven | 3.9.11 |
| JUnit Jupiter | 6.1.1 |
| Maven Surefire Plugin | 3.5.4 |

### Chạy test

Mở từng thư mục project Maven (`LAB01/Lab01_JUnit` hoặc `LAB01/Lab01_ThucHanh`) bằng NetBeans, sau đó chọn **Run > Test Project**.

Có thể chạy bằng Maven từ thư mục project tương ứng:

```powershell
cd LAB01/Lab01_JUnit
mvn test
```

```powershell
cd LAB01/Lab01_ThucHanh
mvn test
```

Lần chạy đầu cần kết nối mạng để Maven tải các thư viện phụ thuộc.
