package Lib;
import Model.Offer;
import Model.ContactInfor;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class OfferRepository implements Repository<Offer> {
	private Offer mapRow(ResultSet rs) throws SQLException {
			if (rs == null) throw new SQLException("Danh sach chong");
			Offer o = new Offer();
			o.setId(rs.getString("id"));
			o.setStudentId(rs.getString("student_id"));
			o.setName(rs.getString("name"));
			o.setStatus(rs.getString("status"));
			o.setSchool(rs.getString("school"));
			o.setMajor(rs.getString("major"));
			o.setGpa(rs.getDouble("gpa"));
			o.setConduct(rs.getInt("conduct"));
			o.setDescription(rs.getString("description"));
			o.setRewards(rs.getString("rewards"));
			o.setAmountOfRequest(rs.getDouble("amountofrequest"));
			ContactInfor contact = new ContactInfor();
			contact.setPhone(rs.getString("offer_phone"));
			contact.setEmail(rs.getString("offer_email"));
			contact.setBank(rs.getString("offer_bank"));
			o.setContactInfor(contact);
		return o;
	}
	@Override
	public List<Offer> getAll() {
		List<Offer> list = new ArrayList<>();
		try (Statement st = DatabaseManager.getConnection().createStatement()){
			ResultSet rs = st.executeQuery("Select * from offer");
			while (rs.next()) {
				list.add( mapRow(rs));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	@Override
	public Optional<Offer> findById(String id) {
		Optional<Offer> list = Optional.empty();
		try (PreparedStatement pst = DatabaseManager.getConnection().prepareStatement("Select * from offer where id = ?")) {
			pst.setString(1, id);
			ResultSet rs = pst.executeQuery();
			if (rs.next()) {
				return Optional.of(mapRow(rs));
		}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	@Override
	public void add(Offer item) {
		// TODO Auto-generated method stub
		String sql = "INSERT INTO offer (id, student_id, name, status, school, major, gpa, conduct, rewards, description, amountofrequest, offer_phone, offer_email, offer_bank) " +
	             "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement(sql)) {
			st.setString(1, item.getId());
			st.setString(2, item.getStudentId());
			st.setString(3, item.getName());
			st.setString(4, item.getStatus());
			st.setString(5, item.getSchool());
			st.setString(6, item.getMajor());
			st.setDouble(7, item.getGpa());
			st.setInt(8,item.getConduct());
			st.setString(9, item.getRewards());
			st.setString(10, item.getDescription());
			st.setDouble(11, item.getAmountOfRequest());
			st.setString(12, item.getContactInfor().getPhone());
			st.setString(13, item.getContactInfor().getEmail());
			st.setString(14, item.getContactInfor().getBank());
			st.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public void removeById(String id) {
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement("DELETE FROM offer WHERE id=? ")) {
			st.setString(1,id);
			st.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	@Override
	public List<Offer> findByStatus(String status) {
		List<Offer> list = new ArrayList<>();
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement("SELECT * FROM offer WHERE status = ?")) {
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
	public void updateStatus (String id, String status) {
		try (PreparedStatement st = DatabaseManager.getConnection().prepareStatement("UPDATE offer SET status = ? WHERE id =? " )){
			st.setString(1, status);
			st.setString(2, id);
			st.executeUpdate();
		}
		catch (SQLException e) {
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
