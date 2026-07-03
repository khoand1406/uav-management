/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import models.User;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import models.Role;

/**
 *
 * @author HPC
 */
public class UserDAO extends DBContext{
    public User findByUsername(String username) {
        String sql = """
            SELECT 
                u.UserId,
                u.Username,
                u.PasswordHash,
                u.FullName,
                u.Email,
                u.PhoneNumber,
                u.RoleId,
                u.Status,
                u.LastLoginAt,
                r.RoleCode,
                r.RoleName,
                r.Description AS RoleDescription
            FROM Users u
            INNER JOIN Roles r ON u.RoleId = r.RoleId
            WHERE u.Username = ?
        """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Role role = new Role();
                role.setRoleId(rs.getInt("RoleId"));
                role.setRoleCode(rs.getString("RoleCode"));
                role.setRoleName(rs.getString("RoleName"));
                role.setDescription(rs.getString("RoleDescription"));

                User user = new User();
                user.setUserId(rs.getInt("UserId"));
                user.setUsername(rs.getString("Username"));
                user.setPasswordHash(rs.getString("PasswordHash"));
                user.setFullName(rs.getString("FullName"));
                user.setEmail(rs.getString("Email"));
                user.setPhoneNumber(rs.getString("PhoneNumber"));
                user.setRoleId(rs.getInt("RoleId"));
                user.setStatus(rs.getString("Status"));
                user.setRole(role);

                if (rs.getTimestamp("LastLoginAt") != null) {
                    user.setLastLoginAt(
                        rs.getTimestamp("LastLoginAt").toLocalDateTime()
                    );
                }

                return user;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean existsByUsername(String username) {
        String sql = """
            SELECT 1
            FROM Users
            WHERE Username = ?
        """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean createUser(User user) {
        String sql = """
            INSERT INTO Users
            (
                Username,
                PasswordHash,
                FullName,
                Email,
                PhoneNumber,
                RoleId,
                Status,
                CreatedAt
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, SYSDATETIME())
        """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPasswordHash());
            ps.setString(3, user.getFullName());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getPhoneNumber());
            ps.setInt(6, user.getRoleId());
            ps.setString(7, user.getStatus().name());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateLastLogin(int userId) {
        String sql = """
            UPDATE Users
            SET LastLoginAt = SYSDATETIME()
            WHERE UserId = ?
        """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public void insertLoginLog(Integer userId, String ipAddress, String result, String description) {
        String sql = """
            INSERT INTO LoginLogs
            (
                UserId,
                IpAddress,
                Result,
                Description,
                LoginTime
            )
            VALUES (?, ?, ?, ?, SYSDATETIME())
        """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);

            if (userId == null) {
                ps.setNull(1, java.sql.Types.INTEGER);
            } else {
                ps.setInt(1, userId);
            }

            ps.setString(2, ipAddress);
            ps.setString(3, result);
            ps.setString(4, description);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

