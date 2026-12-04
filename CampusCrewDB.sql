USE master;
GO

IF EXISTS (SELECT name FROM sys.databases WHERE name = N'CampusCrewDB')
BEGIN
    ALTER DATABASE CampusCrewDB SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE CampusCrewDB;
END
GO

CREATE DATABASE CampusCrewDB;
GO

USE CampusCrewDB;
GO

-- 1. Bang Cau lac bo (ho tro xoa mem qua status: Hoạt động / Tạm ngưng / Ngừng hoạt động)
CREATE TABLE tblClubs (
    clubID INT IDENTITY(1,1) PRIMARY KEY,
    clubName NVARCHAR(100) NOT NULL,
    clubType NVARCHAR(50) NOT NULL,
    eventsCount INT NOT NULL DEFAULT 0,
    membersCount INT NOT NULL DEFAULT 0,
    score INT NOT NULL DEFAULT 80,
    color VARCHAR(20) NOT NULL DEFAULT '#ff765d',
    status NVARCHAR(30) NOT NULL DEFAULT N'Hoạt động'
);

-- 2. Bang nguoi dung (CTSV khong thuoc CLB nao, PRESIDENT gan voi 1 clubID)
CREATE TABLE tblUsers (
    userID VARCHAR(50) PRIMARY KEY,
    fullName NVARCHAR(100) NOT NULL,
    roleID VARCHAR(20) NOT NULL CHECK (roleID IN ('CTSV', 'PRESIDENT')),
    password VARCHAR(100) NOT NULL,
    avatarText VARCHAR(5) NOT NULL DEFAULT 'TL',
    clubID INT NULL FOREIGN KEY REFERENCES tblClubs(clubID)
);

-- 3. Bang Phong trong cua truong (CTSV quan ly & xep phong cho hoat dong)
CREATE TABLE tblRooms (
    roomID INT IDENTITY(1,1) PRIMARY KEY,
    roomName NVARCHAR(100) NOT NULL,
    building NVARCHAR(50) NOT NULL,
    capacity INT NOT NULL,
    status NVARCHAR(30) NOT NULL DEFAULT N'Trống'
);

-- 4. Bang Thanh vien CLB (co ngay gia nhap)
CREATE TABLE tblMembers (
    memberID INT IDENTITY(1,1) PRIMARY KEY,
    studentCode VARCHAR(20) NOT NULL,
    fullName NVARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    clubID INT NOT NULL FOREIGN KEY REFERENCES tblClubs(clubID),
    roleName NVARCHAR(50) NOT NULL,
    joinDate DATE NOT NULL DEFAULT GETDATE(),
    joinTerm VARCHAR(30) NOT NULL,
    status NVARCHAR(30) NOT NULL DEFAULT N'Đang hoạt động'
);

-- 5. Bang Hoat dong / Su kien (CLB tao & up link minh chung; CTSV duyet, xep phong & danh gia)
CREATE TABLE tblActivities (
    activityID INT IDENTITY(1,1) PRIMARY KEY,
    title NVARCHAR(200) NOT NULL,
    eventDate DATE NOT NULL,
    timeRange VARCHAR(50) NOT NULL,
    location NVARCHAR(150) NOT NULL,
    clubID INT NOT NULL FOREIGN KEY REFERENCES tblClubs(clubID),
    roomID INT NULL FOREIGN KEY REFERENCES tblRooms(roomID),
    status NVARCHAR(40) NOT NULL DEFAULT N'Đang duyệt',
    tone VARCHAR(20) NOT NULL DEFAULT 'violet',
    evidenceLink NVARCHAR(500) NULL,
    ctsvRating INT NOT NULL DEFAULT 0,
    ctsvFeedback NVARCHAR(255) NULL,
    term VARCHAR(30) NOT NULL DEFAULT 'Summer 2025'
);

-- 6. Bang Diem danh tham gia hoat dong (tinh diem ren luyen / phong trao)
CREATE TABLE tblActivityParticipants (
    participantID INT IDENTITY(1,1) PRIMARY KEY,
    activityID INT NOT NULL FOREIGN KEY REFERENCES tblActivities(activityID) ON DELETE CASCADE,
    studentCode VARCHAR(20) NOT NULL,
    fullName NVARCHAR(100) NOT NULL,
    pointsAwarded INT NOT NULL DEFAULT 5,
    attended BIT NOT NULL DEFAULT 1
);

-- 7. Bang Nhiem vu doi ngu (CLB quan ly)
CREATE TABLE tblTasks (
    taskID INT IDENTITY(1,1) PRIMARY KEY,
    clubID INT NOT NULL FOREIGN KEY REFERENCES tblClubs(clubID),
    title NVARCHAR(200) NOT NULL,
    ownerName NVARCHAR(100) NOT NULL,
    dueDateLabel NVARCHAR(30) NOT NULL,
    isUrgent BIT NOT NULL DEFAULT 0,
    isDone BIT NOT NULL DEFAULT 0
);

-- 8. Bang Yeu cau cho CTSV phe duyet
CREATE TABLE tblApprovals (
    approvalID INT IDENTITY(1,1) PRIMARY KEY,
    clubID INT NOT NULL FOREIGN KEY REFERENCES tblClubs(clubID),
    clubCode VARCHAR(10) NOT NULL,
    requestType NVARCHAR(150) NOT NULL,
    submittedAgo NVARCHAR(50) NOT NULL,
    status NVARCHAR(30) NOT NULL DEFAULT N'Chờ duyệt'
);

-- 9. Bang Tai chinh (Thu / Chi)
CREATE TABLE tblFinance (
    financeID INT IDENTITY(1,1) PRIMARY KEY,
    clubID INT NOT NULL FOREIGN KEY REFERENCES tblClubs(clubID),
    title NVARCHAR(200) NOT NULL,
    category NVARCHAR(80) NOT NULL,
    amount BIGINT NOT NULL,
    txType VARCHAR(10) NOT NULL CHECK (txType IN ('THU', 'CHI')),
    txDate DATE NOT NULL,
    status NVARCHAR(30) NOT NULL DEFAULT N'Đã duyệt'
);

-- 10. Bang Bao cao & Top 5 CLB xuat sac
CREATE TABLE tblReports (
    reportID INT IDENTITY(1,1) PRIMARY KEY,
    clubID INT NOT NULL FOREIGN KEY REFERENCES tblClubs(clubID),
    term VARCHAR(30) NOT NULL,
    activitiesDone INT NOT NULL,
    reportsApproved INT NOT NULL,
    trainingPoints INT NOT NULL,
    kpiStatus NVARCHAR(30) NOT NULL
);
GO

-- Du lieu mau
INSERT INTO tblClubs (clubName, clubType, eventsCount, membersCount, score, color, status) VALUES
(N'F-Code', N'Học thuật', 12, 146, 96, '#ff765d', N'Hoạt động'),
(N'FPTU Melody', N'Nghệ thuật', 10, 98, 93, '#7857e8', N'Hoạt động'),
(N'Business Club', N'Kinh doanh', 9, 112, 89, '#16b89a', N'Hoạt động'),
(N'F-Volunteer', N'Cộng đồng', 8, 134, 86, '#e8a936', N'Hoạt động'),
(N'F-Photography', N'Sáng tạo', 7, 64, 84, '#3b82f6', N'Hoạt động'),
(N'F-Chess', N'Thể thao', 4, 42, 72, '#94a3b8', N'Tạm ngưng');

INSERT INTO tblUsers (userID, fullName, roleID, password, avatarText, clubID) VALUES
('sro-hcm', N'Phòng CTSV - SRO_HCM', 'CTSV', 'admin123', 'SR', NULL),
('fcode', N'CLB FCode', 'PRESIDENT', '12345', 'FC', 1),
('melody', N'CLB FPTU Melody', 'PRESIDENT', '12345', 'FM', 2);

INSERT INTO tblRooms (roomName, building, capacity, status) VALUES
(N'Hội trường B', N'Tòa Alpha', 250, N'Trống'),
(N'Sảnh Alpha', N'Tòa Alpha', 400, N'Trống'),
(N'Phòng 204', N'Tòa Beta', 60, N'Trống'),
(N'Sân trường chính', N'Khuôn viên', 800, N'Trống');

INSERT INTO tblMembers (studentCode, fullName, email, clubID, roleName, joinDate, joinTerm, status) VALUES
('SE180123', N'Nguyễn Minh Anh', 'anhnmse180123@fpt.edu.vn', 1, N'Chủ nhiệm', '2024-01-15', 'Spring 2024', N'Đang hoạt động'),
('SE180456', N'Trần Quốc Bảo', 'baotqse180456@fpt.edu.vn', 1, N'Phó chủ nhiệm', '2024-02-02', 'Spring 2024', N'Đang hoạt động'),
('SS180789', N'Lê Hà My', 'mylhss180789@fpt.edu.vn', 2, N'Chủ nhiệm', '2024-09-10', 'Fall 2024', N'Đang hoạt động'),
('SE190234', N'Phạm Gia Huy', 'huypgse190234@fpt.edu.vn', 3, N'Thủ quỹ', '2025-05-04', 'Summer 2025', N'Đang hoạt động');

INSERT INTO tblActivities (title, eventDate, timeRange, location, clubID, roomID, status, tone, evidenceLink, ctsvRating, ctsvFeedback, term) VALUES
(N'Workshop: Build Your Personal Brand', '2025-06-18', '18:00 - 20:30', N'Hội trường B, FU', 3, 1, N'Đã xác nhận', 'mint', 'https://drive.google.com/drive/folders/demo-brand', 92, N'Tổ chức chuyên nghiệp, minh chứng đầy đủ', 'Summer 2025'),
(N'F-Code Summer Recruitment', '2025-06-22', '08:30 - 17:00', N'Sảnh Alpha', 1, NULL, N'Đang duyệt', 'violet', NULL, 0, NULL, 'Summer 2025'),
(N'Green Campus Day 2025', '2025-06-28', '07:00 - 11:30', N'Sân trường chính', 4, 4, N'Đã xác nhận', 'mint', 'https://drive.google.com/drive/folders/demo-green', 88, N'Đông sinh viên tham gia', 'Summer 2025'),
(N'Code Battle Arena 2025', '2025-07-05', '13:30 - 17:30', N'Phòng 204', 1, 3, N'Đã xác nhận', 'mint', 'https://drive.google.com/drive/folders/demo-codebattle', 95, N'Xuất sắc, đúng quy trình SRO', 'Summer 2025'),
(N'F-Code Spring Hackathon', '2025-03-15', '08:00 - 17:00', N'Hội trường B', 1, 1, N'Đã xác nhận', 'mint', 'https://drive.google.com/drive/folders/demo-spring', 94, N'Hoàn thành xuất sắc', 'Spring 2025'),
(N'Melody Acoustic Spring', '2025-03-22', '19:00 - 21:30', N'Sân trường chính', 2, 4, N'Đã xác nhận', 'mint', 'https://drive.google.com/drive/folders/demo-melody', 91, N'Thu hút đông sinh viên', 'Spring 2025'),
(N'Business Case Fall 2024', '2024-11-10', '13:30 - 17:00', N'Phòng 204', 3, 3, N'Đã xác nhận', 'mint', 'https://drive.google.com/drive/folders/demo-fall', 90, N'Đạt chuẩn', 'Fall 2024');

INSERT INTO tblActivityParticipants (activityID, studentCode, fullName, pointsAwarded, attended) VALUES
(1, 'SE180123', N'Nguyễn Minh Anh', 5, 1),
(1, 'SE190234', N'Phạm Gia Huy', 5, 1),
(4, 'SE180123', N'Nguyễn Minh Anh', 10, 1),
(4, 'SE180456', N'Trần Quốc Bảo', 10, 1);

INSERT INTO tblTasks (clubID, title, ownerName, dueDateLabel, isUrgent, isDone) VALUES
(1, N'Hoàn thiện proposal Summer Recruitment', N'Minh Anh', N'Hôm nay', 1, 0),
(1, N'Tổng hợp danh sách điểm danh Code Battle', N'Quốc Bảo', N'19/06', 0, 1),
(1, N'Upload ảnh minh chứng lên hệ thống SRO', N'Minh Anh', N'20/06', 0, 0),
(2, N'Duyệt nội dung truyền thông Acoustic Night', N'Hà My', N'22/06', 0, 0);

INSERT INTO tblApprovals (clubID, clubCode, requestType, submittedAgo, status) VALUES
(1, '</>', N'Minh chứng hoạt động', N'12 phút trước', N'Chờ duyệt'),
(2, 'M', N'Báo cáo chi phí sự kiện', N'35 phút trước', N'Chờ duyệt'),
(3, 'B', N'Đề xuất hoạt động mới', N'1 giờ trước', N'Chờ duyệt');

INSERT INTO tblFinance (clubID, title, category, amount, txType, txDate, status) VALUES
(1, N'Ngân sách hỗ trợ Summer Recruitment', N'Tài trợ nhà trường', 5000000, 'THU', '2025-06-01', N'Đã duyệt'),
(1, N'In ấn standee và backdrop', N'Truyền thông', 1250000, 'CHI', '2025-06-05', N'Đã duyệt'),
(2, N'Thuê thiết bị âm thanh Acoustic', N'Sự kiện', 3200000, 'CHI', '2025-06-08', N'Chờ duyệt'),
(3, N'Tài trợ doanh nghiệp Workshop Brand', N'Tài trợ ngoài', 8000000, 'THU', '2025-06-10', N'Đã duyệt');

INSERT INTO tblReports (clubID, term, activitiesDone, reportsApproved, trainingPoints, kpiStatus) VALUES
(1, 'Summer 2025', 12, 11, 96, N'Đạt KPI'),
(2, 'Summer 2025', 10, 9, 93, N'Đạt KPI'),
(3, 'Summer 2025', 9, 8, 89, N'Đạt KPI'),
(4, 'Summer 2025', 8, 7, 86, N'Đạt KPI'),
(5, 'Summer 2025', 7, 6, 84, N'Đạt KPI'),
(1, 'Spring 2025', 11, 11, 94, N'Đạt KPI');
GO
