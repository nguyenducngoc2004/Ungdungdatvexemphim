<h2 align="center">
    <a href="https://dainam.edu.vn/vi/khoa-cong-nghe-thong-tin">
    🎓 Faculty of Information Technology (DaiNam University)
    </a>
</h2>
<h2 align="center">
   XÂY DỰNG ỨNG DỤNG ĐẶT VÉ XEM PHIM 
</h2>
<div align="center">
    <p align="center">
        <img src="image/aiotlab_logo.png" alt="AIoTLab Logo" width="180" style="margin: 0 15px;"/>
        <img src="image/fitdnu_logo.png" alt="FITDNU Logo" width="180" style="margin: 0 15px;"/>
        <img src="image/dnu_logo.png" alt="DaiNam University Logo" width="180" style="margin: 0 15px;"/>
    </p>

[![AIoTLab](https://img.shields.io/badge/AIoTLab-green?style=for-the-badge)](https://www.facebook.com/DNUAIoTLab)
[![Faculty of Information Technology](https://img.shields.io/badge/Faculty%20of%20Information%20Technology-blue?style=for-the-badge)](https://dainam.edu.vn/vi/khoa-cong-nghe-thong-tin)
[![DaiNam University](https://img.shields.io/badge/DaiNam%20University-orange?style=for-the-badge)](https://dainam.edu.vn)
</div>

## 1. Giới thiệu hệ thống
Movie Ticket Booking System là một ứng dụng đặt vé xem phim hiện đại, cung cấp giải pháp toàn diện cho cả người dùng thường và quản trị viên. Hệ thống được thiết kế với giao diện thân thiện, dễ sử dụng và bảo mật cao.
🎯 Tính năng chính
👤 Cho người dùng:

Đăng ký và đăng nhập tài khoản

Xem danh sách phim với đầy đủ thông tin

Đặt vé trực tuyến với số lượng mong muốn

Theo dõi lịch sử đặt vé

Giao diện responsive và thân thiện

🛠️ Cho quản trị viên:

Quản lý toàn bộ phim (thêm, sửa, xóa)

Theo dõi tất cả đơn đặt vé

Thống kê doanh thu và số lượng vé

Xuất báo cáo chi tiết

Quản lý tài khoản người dùng

## 2. Công nghệ sử dụng
🎨 Frontend
Java Swing - Framework cho giao diện desktop

AWT Graphics2D - Vẽ component tùy chỉnh với hiệu ứng gradient

Custom Rendering - Button và border bo tròn

Responsive Design - Layout thích ứng với nhiều kích thước màn hình

🔧 Backend
Java Socket Programming - Giao tiếp client-server

Object Serialization - Lưu trữ và truyền dữ liệu

Multi-threading - Xử lý nhiều client đồng thời

File-based Database - Lưu trữ dữ liệu cục bộ

🗄️ Kiến trúc hệ thống
Client Layer (GUI) ↔ Network Layer (Socket) ↔ Server Layer ↔ Database Layer (File)


📦 Thư viện Java sử dụng
javax.swing.* - Components giao diện

java.awt.* - Đồ họa và layout

java.net.* - Kết nối mạng

java.io.* - Input/Output operations


## 3. Hình ảnh các chức năng

🎪 Màn hình đăng nhập

   <p align="center">
   <img src="Image/dangnhap.png" alt="Ảnh 1" width="800"/>
   </p>



🏠 Màn hình người dùng

   <p align="center">
   <img src="image/client.png" alt="Ảnh 2" width="800"/>
   </p>



🎫 Đặt vé

   <p align="center">
   <img src="image/datve.png" alt="Ảnh 3" width="800"/>
   </p>



⚙️ Admin 

   <p align="center">
   <img src="image/admin.png" alt="Ảnh 4" width="800"/>
   </p>


📊 Quản lý phim

   <p align="center">
   <img src="image/quanlyphim.png" alt="Ảnh 5" width="800"/>
   </p>

## 4. Các bước cài đặt

📋 Yêu cầu hệ thống
Java JDK 8+

RAM: Tối thiểu 2GB

Ổ cứng: 100MB trống

Hệ điều hành: Windows, macOS, Linux

🔧 Cài đặt chi tiết
1. Clone/Tải source code

git clone <repository-url>
 hoặc tải file zip và giải nén

 2. Compile toàn bộ project

 javac -d bin src/**/*.java

 3. Tạo thư mục dữ liệu

 mkdir data

 4. Khởi chạy Server

 cd bin
java server.ServerApp

5. Khởi chạy Client (Terminal mới)

cd bin
java client.ClientApp

🎮 Tài khoản mặc định
Quản trị viên:

Username: admin

Password: admin123

Người dùng thường:

Username: user

Password: user123

🛠️ Cấu trúc thư mục

MovieTicketBooking/
├── src/
│   ├── client/          # Giao diện người dùng
│   ├── server/          # Logic server và database
│   └── shared/          # Class dùng chung
├── data/               # File dữ liệu
│   ├── users.dat
│   ├── movies.dat
│   └── bookings.dat
└── bin/               # File compiled


## 5. Thông tin liên hệ
   
   
   👨‍💻 Tác giả


   NGUYEN DUC NGOC


   🎓 Student of [DNU University]


   📧 Email: ducngocnguyen004.email@example.com


   🔗 GitHub: ducngocnguyen004


   📞 Hỗ trợ kỹ thuật


   Nếu bạn gặp bất kỳ vấn đề nào với hệ thống, vui lòng:


   Kiểm tra lại các bước cài đặt


   Đảm bảo port 12345 không bị block


   Liên hệ qua email hoặc tạo issue trên GitHub
