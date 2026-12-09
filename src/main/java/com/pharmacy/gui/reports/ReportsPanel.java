package com.pharmacy.gui.reports;

import com.pharmacy.gui.Ui;
import com.pharmacy.model.*;
import com.pharmacy.service.ReportService;
import javax.swing.*;
import java.awt.*;

public class ReportsPanel extends JPanel {
    private final ReportService service=new ReportService();
    private final JTextArea output=new JTextArea();
    public ReportsPanel(){
        setLayout(new BorderLayout(8,8));add(new JLabel("Reports"),BorderLayout.NORTH);output.setEditable(false);add(new JScrollPane(output),BorderLayout.CENTER);
        JPanel b=new JPanel();JButton sales=new JButton("Today's Sales"),inv=new JButton("Inventory"),low=new JButton("Low Stock"),exp=new JButton("Expired"),soon=new JButton("Soon to Expire");
        for(JButton x:new JButton[]{sales,inv,low,exp,soon})b.add(x);add(b,BorderLayout.SOUTH);
        sales.addActionListener(e->showSales());inv.addActionListener(e->showMedicines("INVENTORY",service.getInventory()));low.addActionListener(e->showMedicines("LOW STOCK",service.getLowStock()));exp.addActionListener(e->showMedicines("EXPIRED",service.getExpired()));soon.addActionListener(e->showMedicines("SOON TO EXPIRE",service.getSoonToExpire()));
    }
    private void showSales(){StringBuilder s=new StringBuilder("TODAY'S SALES\nTotal: "+String.format("%.2f",service.getTodayTotal())+"\n\n");
        for(Sale sale:service.getTodaySales())s.append("Sale #").append(sale.getId()).append(" | ").append(sale.getSaleDate()).append(" | ").append(sale.getTotalAmount()).append("\n");
        output.setText(s.toString());}
    private void showMedicines(String title,java.util.List<Medicine> list){StringBuilder s=new StringBuilder(title+"\n\n");
        for(Medicine m:list)s.append(m.getId()).append(" | ").append(m.getName()).append(" | Qty: ").append(m.getQuantity()).append(" | Expiry: ").append(m.getExpirationDate()).append("\n");
        output.setText(s.toString());}
}
