package com.demo.demo.tools;


import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class DatabaseTools {
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Tool(description = """
    Execute SQL query on the database
    Database schema:
        Table: users
        Columns:
        id INT
        name VARCHAR
        experience INT
        department VARCHAR
        salary INT""")
    public List<Map<String, Object>> runQuery(String sql) {
        return jdbcTemplate.queryForList(sql);
    }


}

