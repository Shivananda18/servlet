package com.xworkz.plug.dao;

import com.xworkz.plug.dto.*;

import java.sql.*;

import static java.sql.DriverManager.getConnection;

public class DaoImpl implements Dao {

    @Override
    public String saveTimeCapsule(TimeCapsuleDto timeCapsuleDto) {

        String createTable = "create table if not exists time_capsule_info (" +
                "id int primary key auto_increment," +
                "sender_name varchar(50)," +
                "recipient_email varchar(100)," +
                "unlock_date date," +
                "secret_message varchar(1000)" +
                ")";

        String insert ="insert into time_capsule_info (sender_name,recipient_email,unlock_date,secret_message)values(?,?,?,?)";

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.executeUpdate(createTable);

            try (PreparedStatement ps = connection.prepareStatement(insert)) {

                ps.setString(1, timeCapsuleDto.getSenderName());
                ps.setString(2, timeCapsuleDto.getRecipientEmail());
                ps.setDate(3, Date.valueOf(timeCapsuleDto.getUnlockDate()));
                ps.setString(4, timeCapsuleDto.getSecretMessage());

                System.out.println("DAO method started");

                System.out.println("Sender Name: " + timeCapsuleDto.getSenderName());
                System.out.println("Recipient Email: " + timeCapsuleDto.getRecipientEmail());

                int result = ps.executeUpdate();

                System.out.println("Rows inserted: " + result);

                if (result > 0) {
                    System.out.println("Time capsule saved successfully");
                    return "Time capsule information saved successfully";
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Database insertion failed", e);
        }

        return "Time capsule not saved";
    }

    public String saveSighting(UfoSightingDto sightingDto) {

        String createTable = "create table if not exists ufo_sighting_info (" +
                "id int primary key auto_increment," +
                "witness_alias varchar(50)," +
                "coordinates_or_city varchar(100)," +
                "craft_shape varchar(30)," +
                "sighting_time time," +
                "abduction_attempted boolean)";

        String insert = "insert into ufo_sighting_info (witness_alias,coordinates_or_city,craft_shape,sighting_time,abduction_attempted)values (?,?,?,?,?)";

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.executeUpdate(createTable);

            try (PreparedStatement ps = connection.prepareStatement(insert)) {

                ps.setString(1, sightingDto.getWitnessAlias());
                ps.setString(2, sightingDto.getCoordinatesOrCity());
                ps.setString(3, sightingDto.getCraftShape());
                ps.setTime(4, Time.valueOf(sightingDto.getSightingTime()));
                ps.setBoolean(5, Boolean.TRUE.equals(sightingDto.getAbductionAttempted()));

                System.out.println("DAO method started");

                System.out.println("Witness Alias: " + sightingDto.getWitnessAlias());
                System.out.println("Craft Shape: " + sightingDto.getCraftShape());

                int result = ps.executeUpdate();

                System.out.println("Rows inserted: " + result);

                if (result > 0) {
                    System.out.println("Sighting saved successfully");
                    return "UFO sighting information saved successfully";
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Database insertion failed", e);
        }

        return "UFO sighting not saved";
    }
    public String saveScore(ArcadeScoreDto arcadeScoreDto) {

        String createTable = "create table if not exists arcade_score_info (" +
                "id int primary key auto_increment," +
                "player_initials varchar(3)," +
                "arcade_machine varchar(50)," +
                "final_score bigint," +
                "coins_used int" +
                ")";

        String insert = "insert into arcade_score_info (player_initials,arcade_machine,final_score,coins_used)values(?,?,?,?)";

        try (Connection connection = getConnection(); Statement statement = connection.createStatement();
             PreparedStatement ps = connection.prepareStatement(insert)) {

            statement.executeUpdate(createTable);

            ps.setString(1, arcadeScoreDto.getPlayerInitials());
            ps.setString(2, arcadeScoreDto.getArcadeMachine());
            ps.setLong(3, arcadeScoreDto.getFinalScore());
            ps.setInt(4, arcadeScoreDto.getCoinsUsed());

            int result = ps.executeUpdate();

            if (result > 0) {
                return "Arcade high score saved successfully";
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Database insertion failed", e);
        }
        return "Arcade high score not saved";
    }
    public String saveGhostLog(GhostLogDto ghostLogDto) {

        String createTable = "create table if not exists ghost_log_info (" +
                "id int primary key auto_increment," +
                "location_name varchar(100)," +
                "emf_reading double," +
                "cold_spot_detected varchar(10)," +
                "activity_types varchar(255))";

        String insert = "insert into ghost_log_info (" + "location_name,emf_reading,cold_spot_detected,activity_types)" + " values (?,?,?,?)";

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement();
             PreparedStatement ps = connection.prepareStatement(insert)) {

            statement.executeUpdate(createTable);

            ps.setString(1, ghostLogDto.getLocationName());
            ps.setDouble(2, ghostLogDto.getEmfReading());
            ps.setString(3, ghostLogDto.getColdSpotDetected());
            ps.setString(4, ghostLogDto.getActivityTypes());

            System.out.println("DAO method started");

            System.out.println("Location Name: " + ghostLogDto.getLocationName());
            System.out.println("Activity Types: " + ghostLogDto.getActivityTypes());

            int result = ps.executeUpdate();

            System.out.println("Rows inserted: " + result);

            if (result > 0) {
                System.out.println("Ghost log saved successfully");
                return "Paranormal investigation log saved successfully";
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Database insertion failed", e);
        }

        return "Paranormal investigation log not saved";
    }
    public int saveCyberOrder(CyberOrderDto cyberOrderDto) {

        String createTable = "create table if not exists cyber_order_info (" +
                "order_id int primary key auto_increment," +
                "runner_handle varchar(50)," +
                "implant_name varchar(50)," +
                "humanity_cost int," +
                "crypto_credits double)";

        String insert = "insert into cyber_order_info (runner_handle,implant_name,humanity_cost,crypto_credits)values (?,?,?,?)";

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement();
             PreparedStatement ps = connection.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS)) {

            statement.executeUpdate(createTable);

            ps.setString(1, cyberOrderDto.getRunnerHandle());
            ps.setString(2, cyberOrderDto.getImplantName());
            ps.setInt(3, cyberOrderDto.getHumanityCost());
            ps.setDouble(4, cyberOrderDto.getCryptoCredits());

            System.out.println("DAO method started");

            System.out.println("Runner Handle: " + cyberOrderDto.getRunnerHandle());
            System.out.println("Implant Name: " + cyberOrderDto.getImplantName());

            int result = ps.executeUpdate();

            System.out.println("Rows inserted: " + result);

            if (result > 0) {
                try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedOrderId = generatedKeys.getInt(1);
                        cyberOrderDto.setOrderId(generatedOrderId);
                        System.out.println("Generated Order ID: " + generatedOrderId);
                        return generatedOrderId;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Database insertion failed", e);
        }
        return -1;
    }
    public String saveBotEntry(BotEntryDto botEntryDto) {

        String createTable = "create table if not exists bot_entry_info (" +
                "id int primary key auto_increment," +
                "bot_name varchar(50)," +
                "builder_team varchar(50)," +
                "weight_class varchar(30)," +
                "primary_weapon varchar(30)," +
                "entry_fee_paid double)";

        String insert = "insert into bot_entry_info (bot_name,builder_team,weight_class,primary_weapon,entry_fee_paid)values(?,?,?,?,?)";

        try (Connection connection = getConnection(); Statement statement = connection.createStatement();PreparedStatement ps = connection.prepareStatement(insert)) {

            statement.executeUpdate(createTable);

            ps.setString(1, botEntryDto.getBotName());
            ps.setString(2, botEntryDto.getBuilderTeam());
            ps.setString(3, botEntryDto.getWeightClass());
            ps.setString(4, botEntryDto.getPrimaryWeapon());
            ps.setDouble(5, botEntryDto.getEntryFeePaid());

            System.out.println("DAO method started");

            System.out.println("Bot Name: " + botEntryDto.getBotName());
            System.out.println("Entry Fee Paid: " + botEntryDto.getEntryFeePaid());

            int result = ps.executeUpdate();

            System.out.println("Rows inserted: " + result);

            if (result > 0) {
                System.out.println("Bot entry saved successfully");
                return "Robot Wars entry saved successfully";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Database insertion failed", e);
        }
        return "Robot Wars entry not saved";
    }

        public Connection getConnection() {
        String url = "jdbc:mysql://localhost:3306/plug_db";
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
