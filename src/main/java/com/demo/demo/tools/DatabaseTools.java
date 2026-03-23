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
    Execute SQL query on the database and return both the query and results.
    The AI can use this information to answer the user's question appropriately:
    - show the SQL query in response only if user asks for it,
    - If user asks for results/answer, show them the data
    Database schema:
        Table: employee
        Columns:
        id INT
        name VARCHAR
        experience INT
        department VARCHAR
        salary INT""")
    public String executeQuery(String sql) {
        List<Map<String, Object>> results = jdbcTemplate.queryForList(sql);
        return "QUERY: " + sql + "\nRESULTS: " + results;
    }


}

