package org.zerock.ex00.sample;

import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCTests {

    @Test
    public void testConnection() throws Exception { // 예외 처리 설정

        //DB Driver class
        Class.forName("org.postgresql.Driver");
        // URL
        Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/ex00", "postgres", "1234");

        System.out.println("db 연결 성공! -> " + connection);
        //url/username/password

        connection.close();


    }

}
