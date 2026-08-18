package Lib;
import Model.SponarShip;
import Model.ContactInfor;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SponsorshipRepository implements Repository<SponarShip> {
	private SponarShip mapRow (ResultSet rs) throws SQLException {
		if (rs ==  null) throw new SQLException();
		SponarShip o = new SponarShip();
		o.setId(rs.getString("id"));
		o.setName(rs.getString("name"));
		o.setStatus(rs.getString("status"));
		o.setAmount(rs.getDouble("amount"));
		o.setCondition(rs.getString("conditions"));
		o.setDescription(rs.getString("description"));
		ContactInfor SpInfor = new ContactInfor();
		SpInfor.setPhone(rs.getString("offer_phone"));
		SpInfor.setEmail(rs.getString("offer_email"));
		SpInfor.setBank(rs.getString("offer_bank"));
		o.setContactInfor(SpInfor);
		return o;
	}
	
	@Override
	public List<SponarShip> getAll() {
		List<SponarShip> list = new ArrayList<>();
		try (Statement st = DatabaseManager.getConnection().createStatement()) {
			ResultSet rs = st.executeQuery("SELECT * FROM sponarship");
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
	public Optional<SponarShip> findById(String id) {
		Optional<SponarShip> result = Optional.empty();
		try(PreparedStatement st = DatabaseManager.getConnection().prepareStatement("SELECT * FROM sponarship WHERE id = ? ")) {
			st.setString(1, id);
			ResultSet rs = st.executeQuery();
			if (rs.next()) {
				result = Optional.of(mapRow(rs));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public void add(SponarShip item) {
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement("INSERT INTO sponarship (id,name,status,amount,conditions,description,offer_phone,offer_email,offer_bank) VALUES (?,?,?,?,?,?,?,?,?)")){
			st.setString(1, item.getId());
			st.setString(2, item.getName());
			st.setString(3, item.getStatus());
			st.setDouble(4,item.getAmount());
			st.setString(5, item.getCondition());
			st.setString(6, item.getDescription());
			st.setString(7, item.getContactInfor().getPhone());
			st.setString(8, item.getContactInfor().getEmail());
			st.setString(9, item.getContactInfor().getBank());
			st.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public void removeById(String id) {
		try(PreparedStatement st = DatabaseManager.getConnection().prepareStatement("DELETE FROM sponarship WHERE id = ? ")) {
			st.setString(1, id);
			st.executeUpdate();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<SponarShip> findByStatus(String status) {
		List<SponarShip> list = new ArrayList<>();
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement("SELECT * FROM sponarship WHERE status = ? ")) {
			st.setString(1, status);
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				list.add(mapRow(rs));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	public void updateStatus (String status, String id) {
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement("UPDATE sponarship SET status = ? WHERE id =? ")) {
			st.setString(1, status);
			st.setString(2, id);
			st.executeUpdate();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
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
