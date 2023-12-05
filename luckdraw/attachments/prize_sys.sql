/*
SQLyog Trial v13.1.8 (64 bit)
MySQL - 8.0.35 : Database - prize_sys
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`prize_sys` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `prize_sys`;

/*Table structure for table `luck_draw_prize` */

DROP TABLE IF EXISTS `luck_draw_prize`;

CREATE TABLE `luck_draw_prize` (
  `prize_id` bigint NOT NULL AUTO_INCREMENT,
  `prize_name` varchar(50) DEFAULT NULL COMMENT '奖品名称',
  `prize_url` varchar(50) DEFAULT NULL COMMENT '图片地址',
  `prize_type` smallint DEFAULT NULL COMMENT '类型1:红包2:积分3:体验金4:谢谢惠顾5:自定义',
  `prize_status` tinyint(1) DEFAULT NULL COMMENT '状态',
  `position` int DEFAULT NULL COMMENT '位置',
  `prize_phase_all` int DEFAULT NULL COMMENT '期数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`prize_id`)
) ENGINE=InnoDB AUTO_INCREMENT=198 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='奖品表';

/*Data for the table `luck_draw_prize` */

insert  into `luck_draw_prize`(`prize_id`,`prize_name`,`prize_url`,`prize_type`,`prize_status`,`position`,`prize_phase_all`,`create_time`,`update_time`) values 
(169,'车前','1a7d75e8-8f5b-4948-99bb-0df1a5400768.jpg',1,1,NULL,1222,NULL,NULL),
(170,'奖品11','edd43ecf-5054-4312-805f-ff0fb6b4c581.jpg',1,1,NULL,1000,NULL,NULL),
(171,'白芨','c2cd7a7e-336f-420d-a5bc-540262235cfe.jpg',1,1,NULL,1222,NULL,NULL),
(172,'白药子','e1310767-3fa0-4df2-af5a-deaf1e388971.jpg',1,1,NULL,1222,NULL,NULL),
(173,'薄荷','31e3396d-968a-40b2-bfb8-cef578de910f.jpg',1,1,NULL,1222,NULL,NULL),
(174,'贝母','c2b9a203-4d85-42dc-9302-edc29de6e3b8.jpg',1,1,NULL,1222,NULL,NULL),
(175,'板蓝根','555ee20a-7e9c-475c-9d16-8229d9d2c2e3.jpg',1,1,NULL,1222,NULL,NULL),
(176,'北玄参','c4bc652f-7fbf-479a-949a-396deac87b2e.jpg',1,1,NULL,1222,NULL,NULL),
(187,'包','3fdf39e8-44af-4aaf-8207-d17201b00836.jpg',1,1,NULL,1222,NULL,NULL),
(188,'抽纸盒','c50a976c-4a96-472d-a710-ce1ed47dc42b.jpg',1,1,NULL,1222,NULL,NULL),
(189,'项链','ea0c7b10-0a2a-4a76-a723-6f2d8e1a88a1.jpg',1,1,NULL,1222,NULL,NULL),
(190,'墨镜','1f44d90e-142f-4b06-acae-7468096b0315.jpg',1,1,NULL,1222,NULL,NULL),
(191,'鞋','c4dae700-3805-4e2e-847e-33b38042a589.jpg',1,1,NULL,1222,NULL,NULL),
(192,'汉堡','f30e3303-74b8-4a7e-873e-fedff7432e35.jpg',1,1,NULL,1222,NULL,NULL),
(193,'蜘蛛侠','3cd372f1-7e50-463b-903d-66e413750fca.jpg',1,1,NULL,1222,NULL,NULL),
(194,'杯套','522700ff-3d40-4c7d-9cb5-f4626b146caf.jpg',1,1,NULL,1222,NULL,NULL),
(195,'椅子','98cc89e3-6238-40a2-a833-21be8553d4b0.jpg',1,1,NULL,1222,NULL,NULL),
(197,'草药','6f026010-317d-4f8d-8b41-e1a9614880eb.jpg',2,1,NULL,1222,'2023-11-30 11:04:05','2023-11-30 11:04:05');

/*Table structure for table `luck_draw_probability` */

DROP TABLE IF EXISTS `luck_draw_probability`;

CREATE TABLE `luck_draw_probability` (
  `probability_id` bigint NOT NULL AUTO_INCREMENT,
  `prize_id` bigint DEFAULT NULL COMMENT '奖品ID',
  `prize_phase` int DEFAULT NULL COMMENT '奖品期数',
  `probability` float(4,2) DEFAULT NULL COMMENT '概率',
  `prize_day_max_times` int NOT NULL DEFAULT '0' COMMENT '该商品平台每天最多抽中的次数',
  `user_prize_month_max_times` int DEFAULT NULL COMMENT '每位用户每月最多抽中该商品的次数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `user_category` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '人员类别：1一级用户 2二级用户 3三级用户',
  PRIMARY KEY (`probability_id`)
) ENGINE=InnoDB AUTO_INCREMENT=149 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='抽奖概率限制表';

/*Data for the table `luck_draw_probability` */

insert  into `luck_draw_probability`(`probability_id`,`prize_id`,`prize_phase`,`probability`,`prize_day_max_times`,`user_prize_month_max_times`,`create_time`,`update_time`,`user_category`) values 
(119,169,1216,0.10,6,NULL,NULL,NULL,'1'),
(120,170,995,0.10,5,NULL,NULL,NULL,'1'),
(121,171,1216,0.10,6,NULL,NULL,NULL,'1'),
(122,172,1219,0.10,3,NULL,NULL,NULL,'1'),
(123,173,1220,0.10,2,NULL,NULL,NULL,'1'),
(124,174,1219,0.10,3,NULL,NULL,NULL,'1'),
(125,175,1219,0.10,3,NULL,NULL,NULL,'1'),
(126,176,1215,0.10,7,NULL,NULL,NULL,'1'),
(137,187,1215,0.10,7,NULL,NULL,'2023-11-30 10:23:09','3'),
(138,188,1216,0.10,6,NULL,NULL,'2023-11-29 10:19:17','3'),
(139,189,1213,0.10,9,NULL,NULL,'2023-11-30 16:43:17','3'),
(140,190,1217,0.10,5,NULL,NULL,'2023-11-29 10:19:12','3'),
(141,191,1220,0.10,2,NULL,NULL,'2023-11-29 10:19:22','3'),
(142,192,1218,0.10,4,NULL,NULL,'2023-11-30 15:41:43','3'),
(143,193,1218,0.10,4,NULL,NULL,'2023-11-29 10:19:06','3'),
(144,194,1221,0.10,1,NULL,NULL,NULL,'3'),
(145,195,1222,0.10,0,NULL,NULL,NULL,'3'),
(148,197,1222,0.10,0,NULL,'2023-11-30 11:04:05','2023-11-30 11:04:05','2');

/*Table structure for table `luck_draw_record` */

DROP TABLE IF EXISTS `luck_draw_record`;

CREATE TABLE `luck_draw_record` (
  `record_id` bigint NOT NULL AUTO_INCREMENT,
  `user_account` varchar(20) DEFAULT NULL COMMENT '用户ID',
  `iphone_num` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '中奖用户手机号',
  `prize_id` bigint DEFAULT NULL COMMENT '奖品ID',
  `result` smallint DEFAULT '1' COMMENT '1:中奖 2:未中奖',
  `daily` date DEFAULT NULL COMMENT '中奖日期（不包括时间）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`record_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3171 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='抽奖记录表';

/*Data for the table `luck_draw_record` */

insert  into `luck_draw_record`(`record_id`,`user_account`,`iphone_num`,`prize_id`,`result`,`daily`,`create_time`,`update_time`) values 
(3100,'root','18712366624',170,1,'2023-11-27',NULL,NULL),
(3101,'root','18712366624',169,1,'2023-11-27',NULL,NULL),
(3102,'root','18712366624',170,1,'2023-11-27',NULL,NULL),
(3103,'root','18712366624',176,1,'2023-11-27',NULL,NULL),
(3104,'root','18712366624',174,1,'2023-11-27',NULL,NULL),
(3105,'root','18712366624',172,1,'2023-11-27',NULL,NULL),
(3106,'root','18712366624',173,1,'2023-11-27',NULL,NULL),
(3107,'root','18712366624',169,1,'2023-11-27',NULL,NULL),
(3111,'root','18712366624',171,1,'2023-11-27',NULL,NULL),
(3117,'root','18792988364',176,1,'2023-11-28',NULL,NULL),
(3118,'root','18792988364',176,1,'2023-11-28',NULL,NULL),
(3119,'root','18712366624',170,1,'2023-11-28',NULL,NULL),
(3120,'root','18712366624',170,1,'2023-11-28',NULL,NULL),
(3121,'root','18712366624',172,1,'2023-11-28',NULL,NULL),
(3122,'root','18712366624',171,1,'2023-11-28',NULL,NULL),
(3123,'root','18712366624',174,1,'2023-11-28',NULL,NULL),
(3124,'root','18712366624',175,1,'2023-11-28',NULL,NULL),
(3125,'root','18792988364',169,1,'2023-11-28',NULL,NULL),
(3126,'root','18792988364',171,1,'2023-11-28',NULL,NULL),
(3127,'root','18792988364',176,1,'2023-11-28',NULL,NULL),
(3128,'root','18792988364',175,1,'2023-11-28',NULL,NULL),
(3129,'root','18792988364',169,1,'2023-11-28',NULL,NULL),
(3130,'root','18792988364',174,1,'2023-11-28',NULL,NULL),
(3131,'root','18792988364',176,1,'2023-11-28',NULL,NULL),
(3132,'root','18792988364',169,1,'2023-11-28',NULL,NULL),
(3133,'123456','18712366624',193,1,'2023-11-28',NULL,NULL),
(3134,'123456','18712366624',189,1,'2023-11-28',NULL,NULL),
(3135,'123456','18712366624',188,1,'2023-11-28',NULL,NULL),
(3136,'123456','18712366624',188,1,'2023-11-28',NULL,NULL),
(3137,'123456','18712366624',192,1,'2023-11-28',NULL,NULL),
(3138,'123456','18712366624',193,1,'2023-11-28',NULL,NULL),
(3139,'123456','18712366624',189,1,'2023-11-28',NULL,NULL),
(3140,'123456','18712366624',192,1,'2023-11-28',NULL,NULL),
(3141,'12345','18712366624',188,1,'2023-11-28',NULL,NULL),
(3142,'12345','18712366624',191,1,'2023-11-28',NULL,NULL),
(3143,'12345','18712366624',187,1,'2023-11-28',NULL,NULL),
(3144,'12345','18712366624',190,1,'2023-11-28',NULL,NULL),
(3145,'12345','18712366624',189,1,'2023-11-28',NULL,NULL),
(3146,'11111','18712366624',187,1,'2023-11-28',NULL,NULL),
(3147,'11111','18712366624',189,1,'2023-11-28',NULL,NULL),
(3148,'12345678','18712366624',190,1,'2023-11-28',NULL,NULL),
(3149,'12345678','18712366624',187,1,'2023-11-28',NULL,NULL),
(3150,'12345678','18712366624',194,1,'2023-11-28',NULL,NULL),
(3151,'12345678','18712366624',192,1,'2023-11-28',NULL,NULL),
(3152,'12345678','17702908072',187,1,'2023-11-28',NULL,NULL),
(3153,'12345678','17702908072',189,1,'2023-11-28',NULL,NULL),
(3154,'12345678','17702908072',193,1,'2023-11-28',NULL,NULL),
(3155,'123456','17702908072',190,1,'2023-11-29',NULL,NULL),
(3156,'123456','17702908072',190,1,'2023-11-29',NULL,NULL),
(3157,'123456','17702908072',189,1,'2023-11-29',NULL,NULL),
(3158,'123456','17702908072',188,1,'2023-11-29',NULL,NULL),
(3159,'123456','17702908072',187,1,'2023-11-29',NULL,NULL),
(3160,'123456','17702908072',189,1,'2023-11-29',NULL,NULL),
(3161,'123456','17702908072',188,1,'2023-11-29',NULL,NULL),
(3162,'123456','17702908072',193,1,'2023-11-29','2023-11-29 10:19:06','2023-11-29 10:19:06'),
(3163,'123456','17702908072',190,1,'2023-11-29','2023-11-29 10:19:12','2023-11-29 10:19:12'),
(3164,'123456','17702908072',188,1,'2023-11-29','2023-11-29 10:19:17','2023-11-29 10:19:17'),
(3165,'123456','17702908072',191,1,'2023-11-29','2023-11-29 10:19:22','2023-11-29 10:19:22'),
(3166,'148148','18792988364',189,1,'2023-11-29','2023-11-29 10:45:20','2023-11-29 10:45:20'),
(3167,'148148','18792988364',187,1,'2023-11-29','2023-11-29 10:45:23','2023-11-29 10:45:23'),
(3168,'123456','17782862890',187,1,'2023-11-30','2023-11-30 10:23:09','2023-11-30 10:23:09'),
(3169,'123456','17782862890',192,1,'2023-11-30','2023-11-30 15:41:43','2023-11-30 15:41:43'),
(3170,'123456','17782862890',189,1,'2023-11-30','2023-11-30 16:43:17','2023-11-30 16:43:17');

/*Table structure for table `p_user` */

DROP TABLE IF EXISTS `p_user`;

CREATE TABLE `p_user` (
  `user_id` int NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `user_account` varchar(50) NOT NULL COMMENT '账号',
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '姓名',
  `device_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '设备号',
  `ip_addr` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'ip地址',
  `email` varchar(50) DEFAULT NULL COMMENT '邮箱',
  `password` varchar(50) NOT NULL COMMENT '密码',
  `iphone_num` varchar(11) DEFAULT NULL COMMENT '手机号',
  `user_category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT '3' COMMENT '人员类别：人员类别：1一级用户 2二级用户 3三级用户 4admin 5root',
  `user_image` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT 'root.jpg' COMMENT '图片路径',
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `user_account` (`user_account`)
) ENGINE=InnoDB AUTO_INCREMENT=123474 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `p_user` */

insert  into `p_user`(`user_id`,`user_account`,`user_name`,`device_number`,`ip_addr`,`email`,`password`,`iphone_num`,`user_category`,`user_image`) values 
(123321,'root',NULL,NULL,NULL,'20713558662@qq.com','123456Abc','17782862890','5','root.jpg'),
(123459,'2375521',NULL,NULL,NULL,NULL,'123456Abc',NULL,'3','root.jpg'),
(123460,'admin',NULL,NULL,NULL,NULL,'123456Abc','18792988364','4','root.jpg'),
(123461,'123456','李霞',NULL,NULL,'12316613@qq.com','456Abc','18712366624','3','root.jpg'),
(123462,'12345','王勇',NULL,NULL,'12316613@qq.com','222Abc','18712366624','3','root.jpg'),
(123463,'11111',NULL,NULL,NULL,NULL,'22222Abc',NULL,'3','root.jpg'),
(123464,'12345678','刘芳',NULL,NULL,'1231231245@qq.com','12345678Abc','17702908072','3','root.jpg'),
(123465,'148148',NULL,NULL,NULL,NULL,'123456Abc',NULL,'3','root.jpg'),
(123469,'1234567',NULL,NULL,NULL,NULL,'1234567Abc',NULL,'3','root.jpg'),
(123470,'123456789',NULL,NULL,NULL,NULL,'123456789Abc',NULL,'3','root.jpg'),
(123471,'tttttt',NULL,NULL,NULL,NULL,'123456Abc',NULL,'3','root.jpg'),
(123472,'aaaaaa',NULL,NULL,NULL,NULL,'123456Abc',NULL,'3','root.jpg'),
(123473,'bbbbbb',NULL,NULL,NULL,NULL,'123456Abc',NULL,'3','root.jpg');

/*Table structure for table `s_auth` */

DROP TABLE IF EXISTS `s_auth`;

CREATE TABLE `s_auth` (
  `auth_id` bigint NOT NULL AUTO_INCREMENT COMMENT '权限ID',
  `auth_name` varchar(50) NOT NULL COMMENT '权限名',
  `auth_state` tinyint(1) DEFAULT '1' COMMENT '权限状态: 1启用 0禁用',
  `auth_class` smallint NOT NULL DEFAULT '1' COMMENT '权限类别：1普通用户权限 2admin权限 3root权限',
  PRIMARY KEY (`auth_id`),
  UNIQUE KEY `auth_name` (`auth_name`,`auth_state`)
) ENGINE=InnoDB AUTO_INCREMENT=55 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `s_auth` */

insert  into `s_auth`(`auth_id`,`auth_name`,`auth_state`,`auth_class`) values 
(24,'普通用户添加',1,1),
(25,'普通用户删除',1,1),
(26,'普通用户修改',1,1),
(27,'普通用户查询',1,1),
(28,'奖品添加',1,2),
(29,'奖品删除',1,2),
(30,'奖品修改',1,2),
(31,'奖品查询',1,2),
(32,'中奖记录查询',1,1),
(33,'权限添加',1,2),
(34,'权限删除',1,2),
(35,'权限修改',1,2),
(36,'权限查询',1,2),
(37,'用户权限添加',1,2),
(38,'用户权限删除',1,2),
(39,'用户权限修改',1,2),
(40,'用户权限查询',1,2),
(54,'test2',1,3);

/*Table structure for table `user_auth` */

DROP TABLE IF EXISTS `user_auth`;

CREATE TABLE `user_auth` (
  `user_auth_account` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_account` varchar(50) NOT NULL COMMENT '用户id',
  `auth_id` bigint NOT NULL COMMENT '权限id',
  `user_auth_class` int NOT NULL DEFAULT '1' COMMENT '权限类别1（执行权）2赋予权3执行和赋予权',
  PRIMARY KEY (`user_auth_account`)
) ENGINE=InnoDB AUTO_INCREMENT=1619 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `user_auth` */

insert  into `user_auth`(`user_auth_account`,`user_account`,`auth_id`,`user_auth_class`) values 
(1285,'root',24,3),
(1286,'root',25,3),
(1287,'root',26,3),
(1288,'root',27,3),
(1297,'root',28,3),
(1298,'root',29,3),
(1299,'root',30,3),
(1300,'root',31,3),
(1301,'root',32,3),
(1302,'root',33,3),
(1303,'root',34,3),
(1304,'root',35,3),
(1305,'root',36,3),
(1306,'root',37,3),
(1307,'root',38,3),
(1308,'root',39,3),
(1309,'root',40,3),
(1368,'root',54,3),
(1369,'12345',24,1),
(1370,'12345',25,1),
(1371,'12345',26,1),
(1372,'12345',27,1),
(1373,'12345',32,1),
(1374,'11111',24,1),
(1375,'11111',25,1),
(1376,'11111',26,1),
(1377,'11111',27,1),
(1378,'11111',32,1),
(1390,'admin',24,1),
(1391,'admin',25,1),
(1392,'admin',26,1),
(1393,'admin',27,1),
(1394,'admin',28,1),
(1395,'admin',29,1),
(1396,'admin',30,1),
(1397,'admin',31,1),
(1398,'admin',32,1),
(1399,'admin',33,1),
(1400,'admin',34,1),
(1401,'admin',35,1),
(1402,'admin',36,1),
(1403,'admin',37,1),
(1404,'admin',38,1),
(1405,'admin',39,1),
(1406,'admin',40,1),
(1439,'undefined',40,1),
(1496,'12345678',36,1),
(1511,'148148',28,1),
(1550,'2375521',24,1),
(1551,'2375521',25,1),
(1552,'2375521',26,1),
(1553,'2375521',27,1),
(1554,'2375521',28,1),
(1555,'2375521',29,1),
(1556,'2375521',30,1),
(1584,'123456',24,1),
(1585,'123456',25,1),
(1586,'123456',26,1),
(1587,'123456',27,1),
(1588,'123456',32,1),
(1589,'123456',33,1),
(1590,'123456',34,1),
(1591,'123456',35,1),
(1592,'123456',36,1),
(1593,'123456',40,1),
(1594,'1234567',24,1),
(1595,'1234567',25,1),
(1596,'1234567',26,1),
(1597,'1234567',27,1),
(1598,'1234567',32,1),
(1599,'123456789',24,1),
(1600,'123456789',25,1),
(1601,'123456789',26,1),
(1602,'123456789',27,1),
(1603,'123456789',32,1),
(1604,'tttttt',24,1),
(1605,'tttttt',25,1),
(1606,'tttttt',26,1),
(1607,'tttttt',27,1),
(1608,'tttttt',32,1),
(1609,'aaaaaa',24,1),
(1610,'aaaaaa',25,1),
(1611,'aaaaaa',26,1),
(1612,'aaaaaa',27,1),
(1613,'aaaaaa',32,1),
(1614,'bbbbbb',24,1),
(1615,'bbbbbb',25,1),
(1616,'bbbbbb',26,1),
(1617,'bbbbbb',27,1),
(1618,'bbbbbb',32,1);

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
