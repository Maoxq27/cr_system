/*
 Navicat Premium Dump SQL

 Source Server         : connection
 Source Server Type    : MySQL
 Source Server Version : 80402 (8.4.2)
 Source Host           : localhost:3306
 Source Schema         : work

 Target Server Type    : MySQL
 Target Server Version : 80402 (8.4.2)
 File Encoding         : 65001

 Date: 01/09/2025 22:38:24
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for competition
-- ----------------------------
DROP TABLE IF EXISTS `competition`;
CREATE TABLE `competition`  (
  `comp_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `organizer` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `max_teams` int NULL DEFAULT NULL,
  `start_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `end_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `registration_start` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `registration_deadline` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `is_deleted` int NOT NULL DEFAULT 0,
  PRIMARY KEY (`comp_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of competition
-- ----------------------------
INSERT INTO `competition` VALUES ('20250827KWMF', '蓝桥杯全国软件和信息技术专业人才大赛', '中华人民共和国工业和信息化部人才交流中心', '各校机房', '具有正式全日制学籍且符合相关科目报名要求的研究生、本科生及高职高专学生（以报名时状态为准），可报名参加除青少年创意编程赛外的其他各类比赛。', 30, '2025-09-15 08:30', '2025-10-20 12:30', '2025-09-01 09:00', '2025-09-10 23:59', 'PASS', 0);
INSERT INTO `competition` VALUES ('20250915INDS', '​​全国工业互联网安全技术技能大赛​', '中国信息安全测评中心', '成都世纪城新国际会展中心', '针对电力、交通等关键基础设施的攻防演练，考察工控系统漏洞挖掘与防御能力。', 120, '2024-09-05 08:00', '2024-09-16 20:00', '2024-08-20 09:00', '2025-08-25 23:59', 'PASS', 0);
INSERT INTO `competition` VALUES ('20251008BLKC', '中国区块链开发竞赛', '中国电子学会', '深圳福田会展中心', '聚焦区块链技术在供应链金融、数字身份等领域的创新应用，需提交可落地的DApp原型', 150, '2025-09-10 08:00', '2025-09-15 17:00', '2025-08-25 09:00', '2025-09-05 23:59', 'PASS', 0);
INSERT INTO `competition` VALUES ('20251025EMBD', ' 嵌入式系统设计邀请赛', '中国电子教育学会', '南京东南大学九龙湖校区', '使用指定开发板（如STM32/RISC-V）完成物联网终端设备开发，需提交硬件原型。', 150, '2025-10-23 09:00', '2025-10-27 18:00', '2025-09-20 09:00', '2025-09-30 23:59', 'WAIT', 0);
INSERT INTO `competition` VALUES ('20251108NOIP', 'NOIP 2025省级选拔赛', '中国计算机学会（CCF）', '各省考点', '中学生算法编程竞赛，C++语言解题，选拔省队参加全国决赛。', 120, '2025-11-03 09:05', '2025-11-08 13:30', '2025-10-05 09:00', '2025-10-15 23:59', 'WAIT', 0);
INSERT INTO `competition` VALUES ('20251110SUPR', ' 超级计算创新应用大赛', '国家超级计算广州中心', '广州中山大学东校区', '基于“天河”超算平台，解决气候模拟、基因测序等领域的计算密集型问题', 80, '2025-09-15 08:30', '2025-09-25 16:00', '2025-08-30 09:00', '2025-09-10 23:59', 'PASS', 0);
INSERT INTO `competition` VALUES ('20251122IOTX', '智慧物联创新大赛', '华为技术有限公司+教育部', ' 东莞松山湖科技园区', '基于华为云IoT平台开发智能硬件解决方案，主题涵盖智慧农业、工业物联网等。', 250, '2025-11-17 08:00', '2025-11-24 16:00', '2025-11-05 09:00', '2025-11-10 23:59', 'PASS', 0);
INSERT INTO `competition` VALUES ('20251205AICC', 'C4-AI创新赛', '全国高等学校计算机教育研究会', '杭州浙江大学玉泉校区', '面向高校生的AI算法与应用开发竞赛，需实现具备社会价值的AI解决方案。', 200, '2025-12-01 09:00', '2025-12-07 18:00', '2025-11-25 09:00', '2025-12-01 23:59', 'PASS', 0);
INSERT INTO `competition` VALUES ('20251212KUNP', '鲲鹏应用创新大赛2025', '华为 + 开放原子开源基金会', ' 北京国家会议中心', ' 基于鲲鹏处理器+OpenHarmonyOS开发国产化替代解决方案，重点考察性能优化能力。', 180, '2025-12-07 10:00', '2025-12-14 17:00', '2025-11-10 09:00', '2025-11-20 23:59', 'PASS', 0);

-- ----------------------------
-- Table structure for registration
-- ----------------------------
DROP TABLE IF EXISTS `registration`;
CREATE TABLE `registration`  (
  `enroll_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `team_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `comp_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `enroll_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `is_deleted` int NULL DEFAULT 0,
  PRIMARY KEY (`enroll_id`) USING BTREE,
  INDEX `registration_ibfk_2`(`comp_id` ASC) USING BTREE,
  INDEX `team_id`(`team_id` ASC) USING BTREE,
  CONSTRAINT `registration_ibfk_2` FOREIGN KEY (`comp_id`) REFERENCES `competition` (`comp_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `registration_ibfk_3` FOREIGN KEY (`team_id`) REFERENCES `team` (`team_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of registration
-- ----------------------------
INSERT INTO `registration` VALUES ('ENR0002', 'TEAM0002', '20251122IOTX', '2025-09-20 09:00', 'WAIT', 0);
INSERT INTO `registration` VALUES ('ENR0003', 'TEAM0003', '20251205AICC', '2025-10-15 15:01', 'WAIT', 0);
INSERT INTO `registration` VALUES ('ENR0006', 'TEAM0004', '20251008BLKC', '2025-09-01 15:55', 'WAIT', 0);
INSERT INTO `registration` VALUES ('ENR0007', 'TEAM0007', '20250827KWMF', '2025-09-01 19:40', 'WAIT', 0);
INSERT INTO `registration` VALUES ('ENR0008', 'TEAM0007', '20251110SUPR', '2025-09-01 19:41', 'WAIT', 0);
INSERT INTO `registration` VALUES ('ENR0009', 'TEAM0004', '20251110SUPR', '2025-09-01 22:36', 'REFUSE', 0);
INSERT INTO `registration` VALUES ('ENR0010', 'TEAM0001', '20250827KWMF', '2025-09-01 22:36', 'PASS', 0);

-- ----------------------------
-- Table structure for student
-- ----------------------------
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student`  (
  `user_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `stu_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `phone` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `grade` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `major` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE,
  CONSTRAINT `student_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of student
-- ----------------------------
INSERT INTO `student` VALUES ('1429', '林天宇', '202313540432', '13920433647', '大三', '网络安全');
INSERT INTO `student` VALUES ('1632', '马浩', '202316570330', '13827382543', '大三', '信息安全');
INSERT INTO `student` VALUES ('1811', '张泽', '202307219201', '13655556789', '大三', '数据科学');
INSERT INTO `student` VALUES ('1874', '王梓豪', '202309500215', '13789101234', '大三', '计算机科学与技术');
INSERT INTO `student` VALUES ('2041', '王鸣', '202348965121', '18419447693', '大三', '人工智能');
INSERT INTO `student` VALUES ('2222', '张泽', '202307219201', '13655556789', '大三', '数据科学');
INSERT INTO `student` VALUES ('2746', '梁佳琪', '202410510111', '13599990001', '大二', '软件工程');
INSERT INTO `student` VALUES ('2981', '周语', '202312530103', '15912345678', '大三', '数据科学与大数据技术');
INSERT INTO `student` VALUES ('3361', '林天', '202401283643', '12345678901', '大二', '人工智能');
INSERT INTO `student` VALUES ('3528', '张浩然', '202309500101', '15887654321', '大三', '计算机科学与技术');
INSERT INTO `student` VALUES ('3564', '高统', '202416570207', '15724681357', '大二', '信息安全');
INSERT INTO `student` VALUES ('4178', '沈佳宁', '202315560601', '18836902581', '大三', '数字媒体技术');
INSERT INTO `student` VALUES ('4367', '赵晨', '202311520608', '18774105296', '大三', '人工智能');
INSERT INTO `student` VALUES ('5093', '刘欣怡', '202410510518', '13012349876', '大二', '软件工程');
INSERT INTO `student` VALUES ('5321', '宋一凡', '202311520223', '13156781234', '大三', '人工智能');
INSERT INTO `student` VALUES ('5803', '徐子轩', '202314550105', '13288884567', '大三', '物联网工程');
INSERT INTO `student` VALUES ('6542', '吴佳琪', '202312530229', '15543216789', '大三', '数据科学与大数据技术');
INSERT INTO `student` VALUES ('6931', '陈思睿', '202409500326', '15610102020', '大二', '计算机科学与技术');
INSERT INTO `student` VALUES ('7091', '朱俊', '202415560719', '18630304040', '大二', '数字媒体技术');
INSERT INTO `student` VALUES ('7615', '孙博文', '202311520724', '13309876543', '大三', '人工智能');
INSERT INTO `student` VALUES ('8240', '李宇航', '202310510412', '15377771234', '大三', '软件工程');
INSERT INTO `student` VALUES ('8256', '何沐阳', '202314550246', '18034567890', '大三', '物联网工程');
INSERT INTO `student` VALUES ('9480', '黄诗涵', '202409500826', '18922223333', '大二', '计算机科学与技术');
INSERT INTO `student` VALUES ('9730', '郑雅雯', '202313540317', '19912345678', '大三', '网络安全');

-- ----------------------------
-- Table structure for teacher
-- ----------------------------
DROP TABLE IF EXISTS `teacher`;
CREATE TABLE `teacher`  (
  `user_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `th_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `phone` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `department` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE,
  CONSTRAINT `teacher_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of teacher
-- ----------------------------
INSERT INTO `teacher` VALUES ('0000', '张利', '2023CS010013', '13870763874', '电子信息学院');
INSERT INTO `teacher` VALUES ('0218', '张五', '2023CS010056', '138703784596', '电子信息学院');
INSERT INTO `teacher` VALUES ('1111', '王二', '2022CS010015', '13951648872', '计算机技术与科学学院');
INSERT INTO `teacher` VALUES ('4599', '张三', '2023CS010024', '13870760596', '电子信息学院');
INSERT INTO `teacher` VALUES ('5824', '李敏', '2021AI020337', '15823409813', '人工智能学院');
INSERT INTO `teacher` VALUES ('7461', '王杰', '2020SE030789', '18607514254', '软件工程学院');

-- ----------------------------
-- Table structure for team
-- ----------------------------
DROP TABLE IF EXISTS `team`;
CREATE TABLE `team`  (
  `team_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `th_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `created_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `is_deleted` int NULL DEFAULT 0,
  PRIMARY KEY (`team_id`) USING BTREE,
  INDEX `th_id`(`th_id` ASC) USING BTREE,
  CONSTRAINT `team_ibfk_1` FOREIGN KEY (`th_id`) REFERENCES `teacher` (`user_id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of team
-- ----------------------------
INSERT INTO `team` VALUES ('TEAM0001', '第一队', '1111', '2025-08-04 09:00', 0);
INSERT INTO `team` VALUES ('TEAM0002', '第二队', '7461', '2025-08-15 08:00', 0);
INSERT INTO `team` VALUES ('TEAM0003', '第三队', '5824', '2025-08-04 09:00', 0);
INSERT INTO `team` VALUES ('TEAM0004', '第四队', '1111', '2025-08-04 09:00', 0);
INSERT INTO `team` VALUES ('TEAM0005', '第五队', '1111', '2025-09-04 09:00', 0);
INSERT INTO `team` VALUES ('TEAM0006', '第六队', '1111', '2025-08-04 09:00', 0);
INSERT INTO `team` VALUES ('TEAM0007', '第七队', '0218', '2025-09-01 19:40', 0);

-- ----------------------------
-- Table structure for team_member
-- ----------------------------
DROP TABLE IF EXISTS `team_member`;
CREATE TABLE `team_member`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `tm_role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `team_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `join_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `is_deleted` int NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `team_member_ibfk_2`(`team_id` ASC) USING BTREE,
  INDEX `user_id`(`user_id` ASC) USING BTREE,
  CONSTRAINT `team_member_ibfk_2` FOREIGN KEY (`team_id`) REFERENCES `team` (`team_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `team_member_ibfk_3` FOREIGN KEY (`user_id`) REFERENCES `student` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 92 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of team_member
-- ----------------------------
INSERT INTO `team_member` VALUES (3, '2746', 'MEMBER1', 'TEAM0002', '2025-08-22 09:00', 0);
INSERT INTO `team_member` VALUES (4, '4367', 'CAPTAIN', 'TEAM0003', '2025-08-22 09:00', 0);
INSERT INTO `team_member` VALUES (6, '5321', 'MEMBER1', 'TEAM0003', '2025-08-22 09:00', 0);
INSERT INTO `team_member` VALUES (7, '5803', 'CAPTAIN', 'TEAM0002', '2025-08-22 09:00', 0);
INSERT INTO `team_member` VALUES (8, '6542', 'MEMBER2', 'TEAM0003', '2025-08-22 09:58', 0);
INSERT INTO `team_member` VALUES (9, '6931', 'MEMBER2', 'TEAM0002', '2025-08-22 09:00', 0);
INSERT INTO `team_member` VALUES (10, '7615', 'MEMBER3', 'TEAM0003', '2025-08-22 09:00', 0);
INSERT INTO `team_member` VALUES (12, '7091', 'MEMBER3', 'TEAM0002', '2025-08-22 09:00', 0);
INSERT INTO `team_member` VALUES (13, '1632', 'CAPTAIN', 'TEAM0004', '2025-08-23 10:00', 0);
INSERT INTO `team_member` VALUES (30, '4367', 'MEMBER1', 'TEAM0004', '2025-08-23 10:00', 0);
INSERT INTO `team_member` VALUES (32, '4178', 'MEMBER2', 'TEAM0004', '2025-08-23 10:00', 0);
INSERT INTO `team_member` VALUES (33, '8256', 'MEMBER3', 'TEAM0004', '2025-08-23 10:00', 0);
INSERT INTO `team_member` VALUES (69, '1429', 'CAPTAIN', 'TEAM0005', '2025-09-01 19:26', 0);
INSERT INTO `team_member` VALUES (70, '1632', 'MEMBER1', 'TEAM0005', '2025-09-01 19:26', 0);
INSERT INTO `team_member` VALUES (71, '1811', 'MEMBER2', 'TEAM0005', '2025-09-01 19:26', 0);
INSERT INTO `team_member` VALUES (72, '1874', 'MEMBER3', 'TEAM0005', '2025-09-01 19:26', 0);
INSERT INTO `team_member` VALUES (73, '2981', 'CAPTAIN', 'TEAM0007', '2025-09-01 19:40', 0);
INSERT INTO `team_member` VALUES (74, '3564', 'MEMBER1', 'TEAM0007', '2025-09-01 19:40', 0);
INSERT INTO `team_member` VALUES (75, '4367', 'MEMBER2', 'TEAM0007', '2025-09-01 19:40', 0);
INSERT INTO `team_member` VALUES (76, '5321', 'MEMBER3', 'TEAM0007', '2025-09-01 19:40', 0);
INSERT INTO `team_member` VALUES (88, '3564', 'CAPTAIN', 'TEAM0001', '2025-09-01 21:45', 0);
INSERT INTO `team_member` VALUES (89, '2222', 'MEMBER1', 'TEAM0001', '2025-09-01 21:45', 0);
INSERT INTO `team_member` VALUES (90, '2746', 'MEMBER2', 'TEAM0001', '2025-09-01 21:45', 0);
INSERT INTO `team_member` VALUES (91, '2981', 'MEMBER3', 'TEAM0001', '2025-09-01 21:45', 0);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `user_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `register_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `is_deleted` int NULL DEFAULT 0,
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES ('0000', '$2a$10$En4HRAajYerXQRuPAzCS..qwoPn0r1f8.caMtl7QD7XR316bZ6sHu', '0000@admin.com', 'ADMIN', '2025-08-01 00:00', 0);
INSERT INTO `user` VALUES ('0218', '$2a$10$0v74j38QwhSAuNmscEgeLu6dlNm8u7MzIK/SYjcm.IcVGvdulH/9a', '0218@teacher.com', 'TEACHER', '2025-08-31 16:26', 0);
INSERT INTO `user` VALUES ('1111', '$2a$10$ZZvlfhNYeiGXneEy/NQBoODdFj/eVJVmmHguPqZecalsC8Ja2nEdC', '1111@teacher.com', 'TEACHER', '2025-08-02 17:21', 0);
INSERT INTO `user` VALUES ('1429', '$2a$10$aTqjSlrXQvsX/.sxDWiY8ujAzYrG.j7OyidIlTE7GG5WnUHQQKz9K', '1429@student.com', 'STUDENT', '2025-08-08 17:00', 0);
INSERT INTO `user` VALUES ('1632', '$2a$10$V7xY8IVJfVRGieobBE5bduIuCnVpjJBzEGN3znrGKIhbHLs5cVACy', '1632@student.com', 'STUDENT', '2025-08-16 17:01', 0);
INSERT INTO `user` VALUES ('1811', '$2a$10$kiU.5D06PkhIo7qUPqeHXuOYSUum5os0AqppdrDLqWPeHbhPNnNG2', '1811@student.com', 'STUDENT', '2025-08-31 18:13', 0);
INSERT INTO `user` VALUES ('1874', '$2a$10$SAgaTJubaAx9Jdh.7TfHrOKwhjGQoA5MSEfKkSQX4orEo/oErPy0q', '1874@student.com', 'STUDENT', '2025-08-15 16:51', 0);
INSERT INTO `user` VALUES ('2041', '$2a$10$qVqNhmeDIXug5bzD1W3V1udi.WCNhoBv4hTpMIMns/M7kFUfmobNi', '2041@student.com', 'STUDENT', '2025-08-29 15:11', 0);
INSERT INTO `user` VALUES ('2222', '$2a$10$BBUd8dqbf4WtNAKkN4/dheglkJRSCXj/Rv7hkEtLwmTWorcBzbReq', '2222@student.com', 'STUDENT', '2025-08-04 17:22', 0);
INSERT INTO `user` VALUES ('2746', '$2a$10$HhwXTsMs8i0t6a1zgHecsuqzpnIWlacCOXI4NOkpVaUivFzBal3Hm', '2746@student.com', 'STUDENT', '2025-08-08 17:00', 0);
INSERT INTO `user` VALUES ('2981', '$2a$10$pGlEMBn9wy8QXVEF5udLjuiph2WWc7rNfAjWEiyzJUU6l59u0Z3jS', '2981@student.com', 'STUDENT', '2025-08-19 17:00', 0);
INSERT INTO `user` VALUES ('3361', '$2a$10$cIUJk1VcuvH7moI3LMShm.a.eW4V63u14I9jFe1m/cI5pDqOlALLS', '3361@student.com', 'STUDENT', '2025-08-28 21:19', 0);
INSERT INTO `user` VALUES ('3528', '$2a$10$CZ4V1kvRsdre.sPHECZFHeTuZPdoUHIu3ZsTtg.J/GTx4tGSpagI.', '3828@student.com', 'STUDENT', '2025-08-06 16:31', 0);
INSERT INTO `user` VALUES ('3564', '$2a$10$zCLdfssWy.lRahzFjUoaoueu58NBVsLK2JNIqW/zODT9I2dYxMJ4q', '3564@student.com', 'STUDENT', '2025-08-14 17:01', 0);
INSERT INTO `user` VALUES ('4178', '$2a$10$e96CUEuyVXcWn5CpuzD2Luh.WnLnVW2glHGLR08vPrTmSpw88Pqi2', '4178@student.com', 'STUDENT', '2025-08-06 17:01', 0);
INSERT INTO `user` VALUES ('4367', '$2a$10$GSzL6zJa45w9JvQIexzbyeAHjuaesbPGfm42f.pP7CkMHp4UF4/Ta', '4367@student.com', 'STUDENT', '2025-08-10 17:00', 0);
INSERT INTO `user` VALUES ('4599', '$2a$10$nTlekeV2MEP9un9n0F5EMOY3i0wCAQC/K9Ov6OlATDJnKGKnlnF7y', '4599@teacher.com', 'TEACHER', '2025-08-28T21:23', 0);
INSERT INTO `user` VALUES ('4631', '$2a$10$81wi3R6jq.e9b64HoTfHhO5WrFC/xiM219H1ZqSCMxeyjJcvfrsua', '4631@teacher.com', 'TEACHER', '2025-08-31 16:22', 0);
INSERT INTO `user` VALUES ('5093', '$2a$10$olyCGXXLU/wbM6S801/VrOvHGLBCWMKrzeBbm9C8ZH/.a6QdfezzW', '5093@student.com', 'STUDENT', '2025-08-14 17:00', 0);
INSERT INTO `user` VALUES ('5321', '$2a$10$u61VIahqj8o.I.rGl7D6/enY881YUkdw.fNXV27T3KfHuYP/GrMB6', '5321@student.com', 'STUDENT', '2025-08-13 17:00', 0);
INSERT INTO `user` VALUES ('5803', '$2a$10$Sv3WRNEfJIWjZGSV3KCgWebvEoKVfsfIV0M42F7XeKmD3IzRLbO9O', '5803@student.com', 'STUDENT', '2025-08-11 17:00', 0);
INSERT INTO `user` VALUES ('5824', '$2a$10$ThjIrVZKxHpHBzE6pqzJIuiFzespMzHiIzj9kbl0XQoze11AkOofW', '5824@teacher.com', 'TEACHER', '2025-08-02 18:08', 0);
INSERT INTO `user` VALUES ('6542', '$2a$10$fX31iM.deUlws8PD4Cl9h.2Uhtlw9TlUkqVV2K.kN4aNLxqdxAgUq', '6542@student.com', 'STUDENT', '2025-08-13 17:00', 0);
INSERT INTO `user` VALUES ('6931', '$2a$10$0rvhXt6/sb1GfXiLLWMTMOxaeXqhmG/qbp2GPYcqi.nMlVRJkSHky', '6931@student.com', 'STUDENT', '2025-08-07 16:52', 0);
INSERT INTO `user` VALUES ('7091', '$2a$10$Kauz1h4W7/qe6x/l9251BOfIZGuCH6apZd5X0Eck0XB2sIIRBOHTS', '7091@student.com', 'STUDENT', '2025-08-14 17:01', 0);
INSERT INTO `user` VALUES ('7461', '$2a$10$trfoY2wtrDDPZhyULkcIM.WXTDNwTRkSInQiVn/Ps/pJY9A9QL6uS', '7461@teacher.com', 'TEACHER', '2025-08-02 18:08', 0);
INSERT INTO `user` VALUES ('7615', '$2a$10$NjyY59ilBRebd6IoZc.6ou2IvcPMrKDUFb3QsAM/WNzt//0e28sca', '7615@student.com', 'STUDENT', '2025-08-11 17:00', 0);
INSERT INTO `user` VALUES ('8240', '$2a$10$8ZB4O58mEXe5Cvml.c2HYu.KVxbH/uE8aG6RYaEXrRqBGedVtF322', '8240@student.com', 'STUDENT', '2025-08-16 16:53', 0);
INSERT INTO `user` VALUES ('8256', '$2a$10$yl0OdFxycbLA3GSkey1ETeklcPgrgo9iBwPP4jRBeqEPa4NvX8m4C', '8256@student.com', 'STUDENT', '2025-08-05 17:01', 0);
INSERT INTO `user` VALUES ('9480', '$2a$10$r3qBL/QDq46RpNde2kWivO5vysr3PPpWzFDdDK1bq1HqIJb7HWDSS', '9480@student.com', 'STUDENT', '2025-08-07 17:00', 0);
INSERT INTO `user` VALUES ('9730', '$2a$10$ZLmSl6wPI22t2T83b7Hf9u.3H96HbTUmJtRM8/p1MXBJbxzJQn/Tq', '9730@student.com', 'STUDENT', '2025-08-06 17:00', 0);

SET FOREIGN_KEY_CHECKS = 1;
