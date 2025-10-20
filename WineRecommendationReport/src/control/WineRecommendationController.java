package control;
//Maria Abergel 345210470 Rema Naamneh 318695681 

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.HashMap;
import java.util.Map;

import entity.Consts;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.swing.JRViewer;

import javax.swing.*;

public class WineRecommendationController {

	private final JasperReportEngine reportEngine;

	// Constructor to initialize the JasperReportEngine
	public WineRecommendationController() {
		this.reportEngine = new JasperReportEngine();
	}

	// Prepares the parameters for the JasperReports query
	public Map<String, Object> prepareReportParameters(String wineType, String foodPairing, String occasion) {
		Map<String, Object> parameters = new HashMap<>();
		parameters.put("typeName", wineType != null && !wineType.isEmpty() ? wineType : null);
		parameters.put("foodPairing", foodPairing != null && !foodPairing.isEmpty() ? foodPairing : null);
		parameters.put("occasion", occasion != null && !occasion.isEmpty() ? occasion : null);
		return parameters;
	}

    public boolean generateWineReport(Map<String, Object> parameters) {
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try (Connection conn = DriverManager.getConnection(Consts.CONN_STR)) {

                // ✅ Add this line here:
                System.out.println("JRXML URL = " +
                        WineRecommendationController.class.getResource("/boundary/WineReport.jrxml"));

                InputStream jrxml  = getClass().getResourceAsStream("/boundary/WineReport.jrxml");
                InputStream jasper = getClass().getResourceAsStream("/boundary/WineReport.jasper");

                JasperPrint print;
                if (jrxml != null) {
                    JasperReport report = JasperCompileManager.compileReport(jrxml);
                    print = JasperFillManager.fillReport(report, parameters, conn);
                } else if (jasper != null) {
                    print = JasperFillManager.fillReport(jasper, parameters, conn);
                } else {
                    throw new FileNotFoundException(
                            "WineReport(.jrxml/.jasper) not found in /boundary"
                    );
                }

                if (print.getPages() == null || print.getPages().isEmpty()) {
                    return false;
                }

                displayReport(print);
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // Displays the generated report in a JFrame
	private void displayReport(JasperPrint print) {
		JFrame frame = new JFrame("Wine Recommendation Report");
		frame.getContentPane().add(new JRViewer(print)); // Add the viewer to the frame
		frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Set the frame to full screen
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setVisible(true); // Show the report
	}
}
