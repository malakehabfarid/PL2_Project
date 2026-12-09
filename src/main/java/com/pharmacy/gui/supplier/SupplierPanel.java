package com.pharmacy.gui.supplier;

import com.pharmacy.gui.Ui;
import com.pharmacy.model.Supplier;
import com.pharmacy.service.SupplierService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class SupplierPanel extends JPanel {
    private final SupplierService service=new SupplierService();
    private final DefaultTableModel model=Ui.model("ID","Name","Phone","Email","Address","Medicine IDs");
    private final JTable table=new JTable(model);
    public SupplierPanel(){
        setLayout(new BorderLayout(8,8));add(new JLabel("Supplier Management"),BorderLayout.NORTH);add(new JScrollPane(table),BorderLayout.CENTER);
        JPanel b=new JPanel();JButton a=new JButton("Add"),u=new JButton("Update"),d=new JButton("Delete"),r=new JButton("Refresh");for(JButton x:new JButton[]{a,u,d,r})b.add(x);add(b,BorderLayout.SOUTH);
        a.addActionListener(e->add());u.addActionListener(e->update());d.addActionListener(e->delete());r.addActionListener(e->load());load();
    }
    private void load(){model.setRowCount(0);for(Supplier s:service.getAllSuppliers())model.addRow(new Object[]{s.getId(),s.getName(),s.getPhone(),s.getEmail(),s.getAddress(),s.getMedicineIds()});}
    private void add(){try{String n=Ui.ask(this,"Supplier name:");if(n==null)return;String p=Ui.ask(this,"Phone:");String e=Ui.ask(this,"Email:");String a=Ui.ask(this,"Address:");service.addSupplier(new Supplier(0,n,p,e,a,new ArrayList<>()));load();}catch(Exception ex){Ui.error(this,ex);}}
    private Supplier selected(){int r=table.getSelectedRow();if(r<0)throw new IllegalArgumentException("Select a supplier.");return service.getAllSuppliers().stream().filter(s->s.getId()==(int)model.getValueAt(r,0)).findFirst().orElseThrow();}
    private void update(){try{Supplier s=selected();String p=Ui.ask(this,"Phone:",s.getPhone());if(p==null)return;s.setPhone(p);s.setEmail(Ui.ask(this,"Email:",s.getEmail()));s.setAddress(Ui.ask(this,"Address:",s.getAddress()));service.updateSupplier(s);load();}catch(Exception ex){Ui.error(this,ex);}}
    private void delete(){try{Supplier s=selected();if(JOptionPane.showConfirmDialog(this,"Delete "+s.getName()+"?")==JOptionPane.YES_OPTION){service.deleteSupplier(s.getId());load();}}catch(Exception ex){Ui.error(this,ex);}}
}
