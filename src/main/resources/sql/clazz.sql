-- 班级表
create table clazz(
                      id int unsigned primary key auto_increment comment 'ID,主键',
                      name varchar(30) not null unique comment '班级名称',
                      room varchar(20) comment '班级教室',
                      begin_date date not null comment '开课时间',
                      end_date date not null comment '结课时间',
                      master_id int unsigned null comment '班主任ID，关联员工表ID',
                      subject tinyint unsigned not null comment '学科，1:java，2:前端，3:大数据，4:Python，5:Go，6:嵌入式',
                      create_time datetime comment '创建时间',
                      update_time datetime comment '修改时间'
) comment '班级表';