 /* This application remediation was done for embedded Oracle SQL to make it compatible with PostgreSQL with Newt DMAP Version: v9.2.0.0_v8.5.0.5 on Date: 26-Sep-2025 */
package th.co.ais.ipfm.dao.hibernate;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.springframework.dao.DataAccessException;

import th.co.ais.ipfm.dao.IPFunctionDao;
import th.co.ais.ipfm.domain1.IpFunction;

public class HibernateIPFunctionDao extends HibernateGenericDao<IpFunction> implements IPFunctionDao {

	@Override
	public IpFunction findIPFunctionByFuncID(String funcId) throws DataAccessException{ // DMAP Comment : Dead Code Detected - The Following Method has no reference findIPFunctionByFuncID
//		System.out.println("--findIPFunctionByFuncID-- "+funcId);
		Session session = this.getSessionFactory().getCurrentSession();
		IpFunction result = new IpFunction();
		String sql = "select t from IpFunction t where t.id.funcId = '"+funcId+"' ";
/**
DMAP TAG: Query converted but found same: Identifier90
DMAP ConvertedQuery - select t from IpFunction t where t.id.funcId = ' funcId ' 
**/

		result = (IpFunction) session.createQuery(sql).uniqueResult();
		Hibernate.initialize(result);
		return result;
	}
}
