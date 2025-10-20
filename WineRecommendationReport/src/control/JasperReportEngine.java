package control;
//Maria Abergel 345210470 Rema Naamneh 318695681 

import java.io.InputStream;
import java.sql.Connection;
import java.util.Map;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

public class JasperReportEngine {
	public JasperPrint fillReport(InputStream jasperFile, Map<String, Object> parameters, Connection conn)
			throws Exception {
		return JasperFillManager.fillReport(jasperFile, parameters, conn);
	}
}
