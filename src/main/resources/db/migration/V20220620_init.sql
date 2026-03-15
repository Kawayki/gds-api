DROP TABLE IF EXISTS t_sys_role_group;
DROP TABLE IF EXISTS t_sys_user_group;
DROP TABLE IF EXISTS t_sys_auth;
DROP TABLE IF EXISTS t_sys_role;
DROP TABLE IF EXISTS t_sys_user;

CREATE TABLE IF NOT EXISTS t_sys_auth
(
    id        int NOT NULL AUTO_INCREMENT,
    parent_id int          DEFAULT NULL COMMENT '父级节点',
    path      varchar(255) DEFAULT NULL COMMENT '路径',
    code      varchar(300) DEFAULT NULL COMMENT '编码',
    type      int          DEFAULT NULL COMMENT '1菜单2接口',
    name      varchar(200) DEFAULT NULL COMMENT '权限名字',
    router    varchar(200) DEFAULT NULL COMMENT '路由匹配',
    status    tinyint   DEFAULT '1' COMMENT '状态，1正常，0无效',
    installed tinyint   DEFAULT NULL COMMENT '是否内置',
    is_public tinyint   DEFAULT NULL COMMENT '是否公共，0非公共，1公共',
    remark    varchar(300) DEFAULT NULL COMMENT '备注',
    sort      int          DEFAULT NULL COMMENT '排序',
    PRIMARY KEY (id)
);
COMMENT ON TABLE t_sys_auth IS '权限表';

INSERT INTO t_sys_auth(id, parent_id, path, code, type, name, router, status,installed,
                       is_public, remark, sort)
VALUES (1, 0, 0, 'root', 2, '全部', '/**', 1, 1, 0, NULL, NULL);


CREATE TABLE IF NOT EXISTS t_sys_role
(
    id        INT NOT NULL AUTO_INCREMENT,
    name      VARCHAR(200) DEFAULT NULL COMMENT '角色名字',
    code      VARCHAR(255) DEFAULT NULL COMMENT '编码',
    sort      INT          DEFAULT NULL COMMENT '排序',
    status    TINYINT      DEFAULT '1' COMMENT '状态 1正常，0失效',
    installed TINYINT      DEFAULT '0' COMMENT '是否内置',
    remark    VARCHAR(255) DEFAULT NULL COMMENT '备注',
    data_auth TINYINT   DEFAULT NULL COMMENT '数据权限',
    PRIMARY KEY (id),
    UNIQUE(code)
);
COMMENT ON TABLE t_sys_role IS '角色表';

INSERT INTO t_sys_role (id, name, code, sort, status, installed,remark, data_auth)
VALUES (1, 'admin', 'root', NULL, 1, 1, 'admin', 1);

CREATE TABLE IF NOT EXISTS t_sys_role_group
(
    id  INT NOT NULL AUTO_INCREMENT,
    rid INT DEFAULT NULL COMMENT 'role的id',
    pid INT DEFAULT NULL COMMENT 'auth的id',
    PRIMARY KEY (id)
);
COMMENT ON TABLE t_sys_role_group IS '角色权限表';

INSERT INTO t_sys_role_group (id, rid, pid)
VALUES (1, 1, 1);

CREATE TABLE IF NOT EXISTS t_sys_user
(
    id        INT      NOT NULL AUTO_INCREMENT,
    account   varchar(255) NOT NULL COMMENT '账号',
    password  varchar(255) NOT NULL COMMENT '密码加密',
    name      varchar(255) DEFAULT NULL COMMENT '名字',
    sex       tinyint       DEFAULT NULL COMMENT '性别：1男，2女',
    mobile    varchar(100) DEFAULT NULL COMMENT '手机',
    email     varchar(100) DEFAULT NULL COMMENT '邮箱',
    status    tinyint       DEFAULT NULL COMMENT '状态：0禁用，1正常，-1删除',
    create_at datetime     DEFAULT NULL COMMENT '创建时间',
    update_at datetime     DEFAULT NULL COMMENT '更新时间',
    avatar    varchar(255) DEFAULT NULL COMMENT '头像地址',
    salt      varchar(255) DEFAULT NULL COMMENT '加盐',
    dept_id     INT DEFAULT NULL COMMENT '部门ID',
    PRIMARY KEY (id),
    UNIQUE(`account`)
);
CREATE TABLE IF NOT EXISTS t_sys_dept
(
    id INT NOT NULL AUTO_INCREMENT,
    parent_id INT DEFAULT 0 COMMENT '父节点',
    path varchar(255) DEFAULT 0 COMMENT '路径',
    name varchar(255) NOT NULL COMMENT '名字',
    sort INT NOT NULL DEFAULT 0 COMMENT '排序',
    PRIMARY KEY (id)
);
COMMENT ON TABLE t_sys_dept IS '部门表';


INSERT INTO t_sys_user (id, account, password, name, salt, status,create_at)
VALUES (1, 'admin', 'cf645402d488273f543540e28a4f0a6d', 'admin', '/T0ARhvjMBy4oEWAv8hucA==', 1,'2024-01-01 00:00:00');


CREATE TABLE IF NOT EXISTS t_sys_user_group
(
    id  INT NOT NULL AUTO_INCREMENT,
    uid INT DEFAULT NULL COMMENT 'user的id',
    rid INT DEFAULT NULL COMMENT 'role的id',
    PRIMARY KEY (id)
);
COMMENT ON TABLE t_sys_role_group IS '用户角色表';
INSERT INTO t_sys_user_group (id, uid, rid)
VALUES (1, 1, 1);







