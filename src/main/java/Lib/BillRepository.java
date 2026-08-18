package Lib;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import Model.Bill;

public class BillRepository implements Repository<Bill> {
	private Bill mapRow (ResultSet rs) throws SQLException {
		if (rs == null) throw new SQLException("Danh sach trong");
		Bill b = new Bill();
		b.setId(rs.getString("id"));
		b.setType(rs.getString("typee"));
		b.setReciver(rs.getString("reciver"));
		b.setSender(rs.getString("sender"));
		b.setReciveAccount(rs.getString("reciveraccount"));
		b.setSenderAccount(rs.getString("senderaccount"));
		b.setAmount(rs.getDouble("amount"));
		b.setTimeStamp(rs.getLong("timestamp"));
		return b;
	}
	@Override
	public List<Bill> getAll() {
		List<Bill> list = new ArrayList<>();
		try (Statement st = DatabaseManager.getConnection().createStatement()) {
			ResultSet rs = st.executeQuery("SELECT * FROM bill");
			while (rs.next()) {
				list.add(mapRow(rs));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public Optional<Bill> findById(String id) {
		Optional<Bill> op = Optional.empty();
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement("SELECT * FROM bill WHERE id = ? ")) {
			st.setString(1, id);
			ResultSet rs = st.executeQuery();
			if (rs.next()) {
				op = Optional.of(mapRow(rs));
			}
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return op;
	}

	@Override
	public void add(Bill item) {
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement("INSERT INTO bill (id,typee,sender,reciver,senderaccount,reciveraccount,amount,timestamp) VALUES  (?,?,?,?,?,?,?,?)")){
			st.setString(1, item.getId());
			st.setString(2, item.getType());
			st.setString(3,item.getSender());
			st.setString(4, item.getReciver());
			st.setString(5, item.getSenderAccount());
			st.setString(6, item.getReciveAccount());
			st.setDouble(7, item.getAmount());
			st.setLong(8, item.getTimeStamp());
			st.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void removeById(String id) {
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement("DELETE FROM bill WHERE id = ?")) {
			st.setString(1, id);
			st.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Bill> findByStatus(String status) {
		List<Bill> list = new ArrayList<>();
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement("SELECT * FROM bill WHERE typee = ? ")) {
			st.setString(1, status);
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				list.add(mapRow(rs));
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	public double getTotalIncom() {
		double totalIncom = 0;
		try (Statement st = DatabaseManager.getConnection().createStatement()) {
			ResultSet rs = st.executeQuery("SELECT COALESCE (SUM(amount),0) AS total_income FROM bill WHERE typee ='INCOME'");
			if (rs.next()) {
				totalIncom = rs.getDouble("total_income");
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return totalIncom;
	}
	public double getTotalOutcome() {
		double totalOutcome = 0;
		try (Statement st = DatabaseManager.getConnection().createStatement()) {
			ResultSet rs = st.executeQuery("SELECT COALESCE (SUM(amount),0) AS total_outcome FROM bill WHERE typee = 'OUTCOME' ");
			if (rs.next()) {
				totalOutcome = rs.getDouble("total_outcome");
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return totalOutcome;
	}
	public double getCurrentBalance () {
		return this.getTotalIncom()-this.getTotalOutcome();
	}
	@Override
	public void save() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void reload() {
		// TODO Auto-generated method stub
		
	}

}
