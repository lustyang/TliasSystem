-- 学生表
create table student(
                        id int unsigned primary key auto_increment comment 'ID,主键',
                        name varchar(10) not null comment '姓名',
                        no char(10) not null unique comment '学号',
                        gender tinyint unsigned not null comment '性别，1：男，2：女',
                        phone varchar(11) not null unique comment '手机号',
                        id_card char(18) not null unique comment '身份证号',
                        is_college tinyint unsigned not null comment '是否来自于院校，1：是，0：否',
                        address varchar(100) comment '联系地址',
                        degree tinyint unsigned comment '最高学历，1：初中，2：高中，3：大专，4：本科，5：硕士，6：博士',
                        graduation_date date comment '毕业时间',
                        clazz_id int unsigned not null comment '班级ID，关联班级表ID',
                        violation_count tinyint unsigned default '0' not null comment '违纪次数',
                        violation_score tinyint unsigned default '0' not null comment '违纪扣分',
                        create_time datetime comment '创建时间',
                        update_time datetime comment '修改时间'
) comment '学员表';