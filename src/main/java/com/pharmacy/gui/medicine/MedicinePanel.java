package com.pharmacy.gui.medicine;

import com.pharmacy.gui.Ui;
import com.pharmacy.model.Medicine;
import com.pharmacy.service.MedicineService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MedicinePanel extends JPanel {
    private final MedicineService service=new MedicineService();
    private final DefaultTableModel model=Ui.model("ID","Code","Name","Category","Price","Quantity","Min Stock","Expiry","Supplier ID");
    private final JTable table=new JTable(model);
    public MedicinePanel(){
        setLayout(new BorderLayout(8,8));add(new JLabel("Medicine Management"),BorderLayout.NORTH);add(new JScrollPane(table),BorderLayout.CENTER);
        JPanel b=new JPanel();JButton a=new JButton("Add"),u=new JButton("Update"),d=new JButton("Delete"),s=new JButton("Search"),r=new JButton("Refresh");
        for(JButton x:new JButton[]{a,u,d,s,r})b.add(x);add(b,BorderLayout.SOUTH);
        a.addActionListener(e->add());u.addActionListener(e->update());d.addActionListener(e->delete());s.addActionListener(e->search());r.addActionListener(e->load(service.getAllMedicines()));
        load(service.getAllMedicines());
    }
    private void load(java.util.List<Medicine> list){model.setRowCount(0);for(Medicine m:list)model.addRow(new Object[]{m.getId(),m.getCode(),m.getName(),m.getCategory(),m.getPrice(),m.getQuantity(),m.getMinStock(),m.getExpirationDate(),m.getSupplierId()});}
    private void add(){try{
        String code=Ui.ask(this,"Code:");if(code==null)return;String name=Ui.ask(this,"Name:");if(name==null)return;
        String cat=Ui.ask(this,"Category:");double price=Ui.askDouble(this,"Price:");int qty=Ui.askInt(this,"Quantity:");
        int min=Ui.askInt(this,"Minimum stock:");String exp=Ui.ask(this,"Expiration date (YYYY-MM-DD):");int sid=Ui.askInt(this,"Supplier ID:");
        service.addMedicine(new Medicine(0,code,name,cat,price,qty,min,exp,sid));load(service.getAllMedicines());
    }catch(Exception ex){Ui.error(this,ex);}}
    private Medicine selected(){int r=table.getSelectedRow();if(r<0)throw new IllegalArgumentException("Select a medicine.");return service.findById((int)model.getValueAt(r,0));}
    private void update(){try{Medicine m=selected();m.setPrice(Ui.askDouble(this,"Price:",String.valueOf(m.getPrice())));m.setQuantity(Ui.askInt(this,"Quantity:",String.valueOf(m.getQuantity())));service.updateMedicine(m);load(service.getAllMedicines());}catch(Exception ex){Ui.error(this,ex);}}
    private void delete(){try{Medicine m=selected();if(JOptionPane.showConfirmDialog(this,"Delete "+m.getName()+"?")==JOptionPane.YES_OPTION){service.deleteMedicine(m.getId());load(service.getAllMedicines());}}catch(Exception ex){Ui.error(this,ex);}}
    private void search(){String k=Ui.ask(this,"Search by medicine name or code:");if(k!=null)load(service.search(k));}
}
