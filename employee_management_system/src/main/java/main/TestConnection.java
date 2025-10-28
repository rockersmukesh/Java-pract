package main;

import java.sql.Connection;

import connection.DbConnect;

public class TestConnection {

	public static void main(String[] args) {
		Connection conn = DbConnect.getConnection();
		System.out.println(conn);
	}

}
