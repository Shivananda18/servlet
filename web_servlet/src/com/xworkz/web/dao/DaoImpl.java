
package com.xworkz.web.dao;

import com.xworkz.web.dto.ContactDto;
import com.xworkz.web.dto.CustomerFeedBackDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class DaoImpl implements Dao {

    @Override
    public String SaveContacts(ContactDto contactDto) {

        String createTable = "CREATE TABLE IF NOT EXISTS contact_info (" +
                "id INT PRIMARY KEY AUTO_INCREMENT," +
                "first_name VARCHAR(25)," +
                "last_name VARCHAR(25)," +
                "dob VARCHAR(20)," +
                "age INT," +
                "gender CHAR(1)," +
                "email VARCHAR(100)," +
                "mobile_number BIGINT," +
                "address VARCHAR(150)," +
                "city VARCHAR(50)," +
                "state VARCHAR(50)," +
                "country VARCHAR(50)," +
                "pin_code INT," +
                "occupation VARCHAR(50)," +
                "qualification VARCHAR(50)," +
                "blood_group VARCHAR(5)," +
                "comments VARCHAR(500)," +
                "file VARCHAR(255))";

        String insert = "INSERT INTO contact_info (" + "first_name,last_name,dob,age,gender,email," + "mobile_number,address,city,state,country,pin_code," + "occupation,qualification,blood_group,comments,file)" + " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.executeUpdate(createTable);

            try (PreparedStatement ps = connection.prepareStatement(insert)) {

                ps.setString(1, contactDto.getFirstName());
                ps.setString(2, contactDto.getLastName());
                ps.setString(3, contactDto.getDob());
                ps.setInt(4, contactDto.getAge());
                ps.setString(5, String.valueOf(contactDto.getGender()));
                ps.setString(6, contactDto.getEmail());
                ps.setLong(7, contactDto.getMobileNumber());
                ps.setString(8, contactDto.getAddress());
                ps.setString(9, contactDto.getCity());
                ps.setString(10, contactDto.getState());
                ps.setString(11, contactDto.getCountry());
                ps.setInt(12, contactDto.getPinCode());
                ps.setString(13, contactDto.getOccupation());
                ps.setString(14, contactDto.getQualification());
                ps.setString(15, contactDto.getBloodGroup());
                ps.setString(16, contactDto.getComments());
                ps.setString(17, contactDto.getFile());

                System.out.println("DAO method started");

                System.out.println("First Name: " + contactDto.getFirstName());
                System.out.println("Email: " + contactDto.getEmail());

                int result = ps.executeUpdate();

                System.out.println("Rows inserted: " + result);

                if (result > 0) {
                    System.out.println("Contact saved successfully");
                    return "Contact information saved successfully";
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Database insertion failed", e);
        }

        return "Contact not saved";
    }

    @Override
    public String saveFeedBack(CustomerFeedBackDto customerFeedBackDto) {

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            // STEP 1: CREATE TABLE

            String sql = "CREATE TABLE IF NOT EXISTS feed_back_info (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT," +
                    "full_name VARCHAR(100)," +
                    "email VARCHAR(100)," +
                    "phone_number BIGINT," +
                    "city VARCHAR(50)," +
                    "age INT," +
                    "visit_date VARCHAR(25)," +
                    "order_id INT," +
                    "product_name VARCHAR(100)," +
                    "rating FLOAT," +
                    "likes VARCHAR(255)," +
                    "recommended BOOLEAN," +
                    "buy_again BOOLEAN," +
                    "favorite_feature VARCHAR(100)," +
                    "suggestions TEXT," +
                    "comments TEXT," +
                    "file VARCHAR(255)" +
                    ")";

            statement.executeUpdate(sql);

            // STEP 2: INSERT QUERY

            String insertSql = "INSERT INTO feed_back_info (" +
                    "full_name, email, phone_number, city, age, " +
                    "visit_date, order_id, product_name, rating, " +
                    "likes, recommended, buy_again, favorite_feature, " +
                    "suggestions, comments, file) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            // STEP 3: CONVERT ARRAY INTO STRING

            String likes = customerFeedBackDto.getLikes() != null? String.join(", ", customerFeedBackDto.getLikes()): "";

            try (PreparedStatement preparedStatement =
                         connection.prepareStatement(insertSql)) {

                preparedStatement.setString(1, customerFeedBackDto.getFullName());
                preparedStatement.setString(2, customerFeedBackDto.getEmail());
                preparedStatement.setLong(3, customerFeedBackDto.getPhoneNumber());
                preparedStatement.setString(4, customerFeedBackDto.getCity());
                preparedStatement.setInt(5, customerFeedBackDto.getAge());
                preparedStatement.setString(6, customerFeedBackDto.getVisitDate());
                preparedStatement.setInt(7, customerFeedBackDto.getOrderId());
                preparedStatement.setString(8, customerFeedBackDto.getProductName());
                preparedStatement.setDouble(9, customerFeedBackDto.getRating());
                preparedStatement.setString(10, likes);
                preparedStatement.setBoolean(11, customerFeedBackDto.isRecommended());
                preparedStatement.setBoolean(12, customerFeedBackDto.isBuyAgain());
                preparedStatement.setString(13, customerFeedBackDto.getFavoriteFeature());
                preparedStatement.setString(14, customerFeedBackDto.getSuggestions());
                preparedStatement.setString(15, customerFeedBackDto.getComments());
                preparedStatement.setString(16, customerFeedBackDto.getFile());

                // STEP 5: EXECUTE INSERT

                int result = preparedStatement.executeUpdate();

                if (result > 0) {
                    return "Customer feedback saved successfully";
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

            throw new RuntimeException("Failed to save customer feedback", e);
        }

        return "Customer feedback not saved";
    }
    public Connection getConnection() {

        String url = "jdbc:mysql://localhost:3306/contact_db";
        String userName = "root";
        String password = "Shivu@2003";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, userName, password);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }
}
