 /* This application remediation was done for embedded Oracle SQL to make it compatible with PostgreSQL with Newt DMAP Version: v9.2.0.0_v8.5.0.5 on Date: 26-Sep-2025 */
package th.co.ais.ipfm.dao.hibernate;


import org.hibernate.Session;
import org.springframework.dao.DataAccessException;

import th.co.ais.ipfm.dao.IpNetworkConfigDao;
import th.co.ais.ipfm.domain1.IpNetworkConfig;

public class HibernateIpNetworkConfigDao  extends HibernateGenericDao<IpNetworkConfig> implements IpNetworkConfigDao{

	@Override
	public void deleteNetWorkConfigByIpAddress(String ipAddress, String ipPort) // DMAP Comment : Dead Code Detected - The Following Method has no reference deleteNetWorkConfigByIpAddress
			throws DataAccessException {
		// TODO Auto-generated method stub
		Session session = getSessionFactory().getCurrentSession();
String sql = "DELETE FROM IP_NETWORK_CONFIG WHERE (IP_ADDRESS = ?) and (VIP_PORT = ?) and sub_ur_no like 'F5%'"; /*DMAP Converted Line */
/**
DMAP TAG: Query converted: Identifier293
DMAP ConvertedQuery - DELETE FROM IP_NETWORK_CONFIG WHERE (IP_ADDRESS = ?) and (VIP_PORT = ?) and sub_ur_no like 'F5%'
**/

		session.createSQLQuery(sql)
			.setString(0,ipAddress)
			.setString(1,ipPort)
			.executeUpdate();
	}


}
