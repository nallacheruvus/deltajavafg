package com.sa.inte;

public interface DbConsts {
	String connStr="jdbc:mysql://localhost:3306/deltajavanov";
	String uname="root";
	String pass="admin";
	String dName="com.mysql.jdbc.Driver";
	String querya="select * from product";
	String queryb="call regproc()";
	String queryc="SELECT `regaddview`.`name`,\r\n"
			+ "    `regaddview`.`email`,\r\n"
			+ "    `regaddview`.`address`\r\n"
			+ "FROM `deltajavanov`.`regaddview`;\r\n"
			+ "";
}
