package entity;

import core.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductDAO implements DAO<Product> {

    public ProductDAO() {}

    // get one product
    @Override
    public Optional<Product> get(int id) {
        DB db = DB.getInstance();
        String sql = "SELECT * FROM HD_Product WHERE Product_ID = ?";

        try (PreparedStatement stmt = db.getPreparedStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                Product product = null;
                if (rs.next()) {
                    product = new Product(
                            rs.getInt("Product_ID"),
                            rs.getString("Product_Name"),
                            rs.getString("Product_Description"),
                            rs.getString("Product_Color"),
                            rs.getString("Product_Size"),
                            rs.getString("Product_Price")
                    );
                }
                return Optional.ofNullable(product);
            }
        } catch (SQLException ex) {
            System.err.println(ex.toString());
            return Optional.empty();
        }
    }

    // get all products
    @Override
    public List<Product> getAll() {
        DB db = DB.getInstance();
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM HD_Product";

        try (ResultSet rs = db.executeQuery(sql)) {
            while (rs.next()) {
                products.add(new Product(
                        rs.getInt("Product_ID"),
                        rs.getString("Product_Name"),
                        rs.getString("Product_Description"),
                        rs.getString("Product_Color"),
                        rs.getString("Product_Size"),
                        rs.getString("Product_Price")
                ));
            }
        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
        return products;
    }

    // create. admin adds id not sure if we were supposed to have that as input or autogenerate
    @Override
    public void insert(Product product) {
        DB db = DB.getInstance();
        String sql = "INSERT INTO HD_Product " +
                "(Product_ID, Product_Name, Product_Description, Product_Color, Product_Size, Product_Price) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = db.getPreparedStatement(sql)) {
            stmt.setInt(1, product.getProduct_id());
            stmt.setString(2, product.getProduct_name());
            stmt.setString(3, product.getProduct_description());
            stmt.setString(4, product.getProduct_color());
            stmt.setString(5, product.getProduct_size());
            stmt.setString(6, product.getProduct_price());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
    }

    // update product stuff
    @Override
    public void update(Product product) {
        DB db = DB.getInstance();
        String sql = "UPDATE HD_Product " +
                "SET Product_Name=?, Product_Description=?, Product_Color=?, Product_Size=?, Product_Price=? " +
                "WHERE Product_ID=?";

        try (PreparedStatement stmt = db.getPreparedStatement(sql)) {
            stmt.setString(1, product.getProduct_name());
            stmt.setString(2, product.getProduct_description());
            stmt.setString(3, product.getProduct_color());
            stmt.setString(4, product.getProduct_size());
            stmt.setString(5, product.getProduct_price());
            stmt.setInt(6, product.getProduct_id());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
    }

    // delete the product
    @Override
    public void delete(Product product) {
        DB db = DB.getInstance();
        String sql = "DELETE FROM HD_Product WHERE Product_ID = ?";

        try (PreparedStatement stmt = db.getPreparedStatement(sql)) {
            stmt.setInt(1, product.getProduct_id());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
    }

    @Override
    public List<String> getColumnNames() {
        DB db = DB.getInstance();
        List<String> headers = new ArrayList<>();
        String sql = "SELECT * FROM HD_Product WHERE Product_ID = -1";

        try (ResultSet rs = db.executeQuery(sql)) {
            ResultSetMetaData rsmd = rs.getMetaData();
            int numberCols = rsmd.getColumnCount();
            for (int i = 1; i <= numberCols; i++) {
                headers.add(rsmd.getColumnLabel(i));
            }
        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
        return headers;
    }
}
