package com.intern.SwariyaSarkar.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.* ;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;

import com.intern.SwariyaSarkar.Model.Product;
import com.mysql.cj.protocol.Resultset;

@Repository
public class ProductRepo {
    private JdbcTemplate jdbcTemplate ;

    public JdbcTemplate getJdbcTemplate(){
        return this.jdbcTemplate ;
    }
    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate ;
    }

    public void save(Product product){
        
        String query = "insert into product (id , name , price) values (?,?,?)" ;

        int rowsAffected = jdbcTemplate.update(query , product.getId() , product.getName() , product.getPrice()) ;
        System.out.println("Number of Rows Affected : "+rowsAffected);
    }

    public List<Product> findAllProducts(){
        String sql = "Select * From Product" ;
        RowMapper<Product> mapper = new RowMapper<Product>() {
            @Override
            public Product mapRow(ResultSet rs , int rows)throws SQLException{
                Product prod = new Product() ;
                prod.setId(rs.getInt(1));
                prod.setName(rs.getString(2));
                prod.setPrice(rs.getDouble(3));
                return prod;
            }
        };
        List<Product> products = jdbcTemplate.query(sql , mapper) ;
        return products ;
        
    }
}
