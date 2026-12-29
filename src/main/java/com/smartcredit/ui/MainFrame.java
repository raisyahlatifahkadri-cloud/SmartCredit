package com.smartcredit.ui;

import com.smartcredit.dao.CreditDAO;
import com.smartcredit.model.*;
import com.smartcredit.service.SmartService;
import com.smartcredit.util.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.*;
import java.util.List;
import org.jfree.chart.*;
import org.jfree.data.category.DefaultCategoryDataset;

public class MainFrame extends JFrame {
 private final CreditDAO dao=new CreditDAO();
 private final Color navy=new Color(13,31,58),blue=new Color(28,119,210);
 private JTable applicantTable,appTable;
 private DefaultTableModel applicantModel,appModel;
 private JComboBox<String> personBox,typeBox;
 private List<String[]> people=List.of(),types=List.of();
 private JTextField principal=new JTextField("24000000"),income=new JTextField("5000000"),rate=new JTextField("10");
 private JComboBox<String> method=new JComboBox<>(new String[]{"FLAT","EFEKTIF"});
 private JTextArea simulationOut=new JTextArea(9,40);
 private final JComboBox<String> appPersonBox=new JComboBox<>(),appTypeBox=new JComboBox<>();
 private final JTextField appPokok=new JTextField(),appTenor=new JTextField("12");
 private final JLabel appPreview=new JLabel(" ");
 private List<SmartService.Option> lastOptions=List.of();
 private final CardLayout pageLayout=new CardLayout();
 private final JPanel pageHost=new JPanel(pageLayout);
 private final Color canvas=new Color(245,248,252),muted=new Color(111,126,148),line=new Color(226,233,242);
 private final Map<String,JButton> navButtons=new LinkedHashMap<>();

 public MainFrame(){
  setTitle("SmartCredit | Banking & Financial Technology");setMinimumSize(new Dimension(1120,720));setSize(1320,820);setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);getContentPane().setBackground(canvas);
  JPanel root=new JPanel(new BorderLayout());root.setBackground(canvas);root.add(sidebar(),BorderLayout.WEST);
  JPanel content=new JPanel(new BorderLayout(0,0));content.setBackground(canvas);content.add(topbar(),BorderLayout.NORTH);
  String[] names={"Dashboard","Data Pemohon","Simulasi & Smart Feature","Pengajuan","Pembayaran","Laporan"};
  JPanel[] pages={dashboard(),applicants(),simulation(),applications(),payments(),reports()};
  for(int i=0;i<names.length;i++){if(i>0)styleTree(pages[i]);pageHost.add(pages[i],names[i]);}
  pageHost.setBackground(canvas);content.add(pageHost,BorderLayout.CENTER);root.add(content,BorderLayout.CENTER);setContentPane(root);showPage("Dashboard");refreshAll();
 }

 private JPanel sidebar(){
  JPanel p=new JPanel(new BorderLayout());p.setPreferredSize(new Dimension(238,0));p.setBackground(navy);
  JPanel top=new JPanel();top.setOpaque(false);top.setLayout(new BoxLayout(top,BoxLayout.Y_AXIS));
  JLabel brand=new JLabel("SMARTCREDIT");brand.setForeground(Color.WHITE);brand.setFont(new Font("Segoe UI",Font.BOLD,22));brand.setBorder(BorderFactory.createEmptyBorder(30,24,4,10));brand.setAlignmentX(Component.LEFT_ALIGNMENT);top.add(brand);
  JLabel desc=new JLabel("BANKING & FINANCE");desc.setForeground(new Color(145,169,199));desc.setFont(new Font("Segoe UI",Font.PLAIN,10));desc.setBorder(BorderFactory.createEmptyBorder(0,24,30,8));desc.setAlignmentX(Component.LEFT_ALIGNMENT);top.add(desc);
  String[] names={"Dashboard","Data Pemohon","Simulasi & Smart Feature","Pengajuan","Pembayaran","Laporan"};
  for(int i=0;i<names.length;i++){
   final String name=names[i];
   JButton b=new JButton(name){
    @Override protected void paintComponent(Graphics g){
     Graphics2D g2=(Graphics2D)g.create();
     g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
     boolean active=Boolean.TRUE.equals(getClientProperty("active"));
     Color bg=active?new Color(31,76,126):getModel().isRollover()?new Color(22,48,84):navy;
     g2.setColor(bg);g2.fillRoundRect(0,0,getWidth(),getHeight(),12,12);
     if(active){g2.setColor(new Color(70,160,255));g2.fillRoundRect(0,10,4,getHeight()-20,4,4);}
     g2.dispose();
     super.paintComponent(g);
    }
   };
   b.setContentAreaFilled(false);b.setOpaque(false);b.setBorderPainted(false);b.setFocusPainted(false);
   b.setRolloverEnabled(true);b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
   b.setHorizontalAlignment(SwingConstants.LEFT);
   b.setFont(new Font("Segoe UI",Font.PLAIN,13));b.setForeground(new Color(211,224,241));
   b.setBorder(BorderFactory.createEmptyBorder(0,22,0,8));
   b.addActionListener(e->showPage(name));
   navButtons.put(name,b);
   JPanel wrap=new JPanel(new BorderLayout());wrap.setOpaque(false);wrap.setBorder(BorderFactory.createEmptyBorder(0,12,4,12));
   wrap.setAlignmentX(Component.LEFT_ALIGNMENT);wrap.setPreferredSize(new Dimension(238,54));wrap.setMaximumSize(new Dimension(Short.MAX_VALUE,54));
   wrap.add(b,BorderLayout.CENTER);top.add(wrap);
  }
  p.add(top,BorderLayout.NORTH);
  JButton logout=new JButton("Keluar"){
   @Override protected void paintComponent(Graphics g){
    Graphics2D g2=(Graphics2D)g.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
    g2.setColor(getModel().isRollover()?new Color(120,40,50):new Color(20,43,75));
    g2.fillRoundRect(0,0,getWidth(),getHeight(),12,12);g2.dispose();
    super.paintComponent(g);
   }
  };
  logout.setContentAreaFilled(false);logout.setOpaque(false);logout.setBorderPainted(false);logout.setFocusPainted(false);logout.setRolloverEnabled(true);
  logout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
  logout.setHorizontalAlignment(SwingConstants.LEFT);logout.setFont(new Font("Segoe UI",Font.BOLD,13));logout.setForeground(new Color(255,205,205));
  logout.setBorder(BorderFactory.createEmptyBorder(0,22,0,8));logout.setPreferredSize(new Dimension(214,44));
  logout.addActionListener(e->{dispose();new LoginFrame().setVisible(true);});
  JPanel lw=new JPanel(new BorderLayout());lw.setOpaque(false);lw.setBorder(BorderFactory.createEmptyBorder(0,12,22,12));lw.add(logout,BorderLayout.CENTER);
  p.add(lw,BorderLayout.SOUTH);
  return p;
 }

 private JPanel topbar(){
  JPanel p=new JPanel(new BorderLayout());p.setBackground(Color.WHITE);p.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0,0,1,0,line),BorderFactory.createEmptyBorder(15,26,15,26)));
  JLabel title=new JLabel("SmartCredit Management System");title.setFont(new Font("Segoe UI",Font.BOLD,17));title.setForeground(new Color(31,48,72));
  JLabel user=new JLabel("ADMINISTRATOR");user.setFont(new Font("Segoe UI",Font.BOLD,11));user.setForeground(new Color(74,105,143));
  p.add(title,BorderLayout.WEST);p.add(user,BorderLayout.EAST);return p;
 }

 private void showPage(String name){
  pageLayout.show(pageHost,name);
  for(var entry:navButtons.entrySet()){
   boolean active=entry.getKey().equals(name);
   JButton b=entry.getValue();
   b.putClientProperty("active",active);
   b.setForeground(active?Color.WHITE:new Color(211,224,241));
   b.setFont(new Font("Segoe UI",active?Font.BOLD:Font.PLAIN,13));
   b.repaint();
  }
  pageHost.revalidate();pageHost.repaint();
 }

 private void styleTree(Component c){
  if(c instanceof JPanel panel){panel.setBackground(canvas);if(panel.getBorder()==null)panel.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));}
  if(c instanceof JLabel label){label.setFont(new Font("Segoe UI",Font.PLAIN,13));label.setForeground(new Color(48,63,83));}
  if(c instanceof JButton b){
   b.setUI(new javax.swing.plaf.basic.BasicButtonUI());
   b.setOpaque(true);b.setContentAreaFilled(true);b.setBorderPainted(false);b.setFocusPainted(false);b.setRolloverEnabled(true);
   b.setFont(new Font("Segoe UI",Font.BOLD,12));b.setForeground(Color.WHITE);b.setBackground(blue);
   b.setBorder(BorderFactory.createEmptyBorder(10,18,10,18));
   b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
   b.addChangeListener(ev->b.setBackground(b.getModel().isPressed()?new Color(20,92,168):b.getModel().isRollover()?new Color(44,134,225):blue));
  }
  if(c instanceof JTable t){t.setFont(new Font("Segoe UI",Font.PLAIN,12));t.setRowHeight(30);t.setShowVerticalLines(false);t.setGridColor(line);t.setSelectionBackground(new Color(220,236,255));t.setSelectionForeground(new Color(25,55,90));t.getTableHeader().setFont(new Font("Segoe UI",Font.BOLD,12));t.getTableHeader().setBackground(new Color(232,240,249));t.getTableHeader().setForeground(new Color(44,67,96));}
  if(c instanceof Container container)for(Component child:container.getComponents())styleTree(child);
 }

 private JPanel dashboard(){
  JPanel p=new JPanel(new BorderLayout(18,18));p.setBorder(BorderFactory.createEmptyBorder(25,28,24,28));p.setBackground(canvas);
  JPanel heading=new JPanel(new BorderLayout());heading.setOpaque(false);
  JLabel title=new JLabel("Dashboard Ringkasan");title.setFont(new Font("Segoe UI",Font.BOLD,25));title.setForeground(new Color(25,43,67));
  JLabel subtitle=new JLabel("Pantau aktivitas dan performa pembiayaan SmartCredit");subtitle.setFont(new Font("Segoe UI",Font.PLAIN,12));subtitle.setForeground(muted);
  JPanel titles=new JPanel();titles.setOpaque(false);titles.setLayout(new BoxLayout(titles,BoxLayout.Y_AXIS));title.setAlignmentX(Component.LEFT_ALIGNMENT);subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);subtitle.setBorder(BorderFactory.createEmptyBorder(5,0,0,0));titles.add(title);titles.add(subtitle);
  heading.add(titles,BorderLayout.WEST);p.add(heading,BorderLayout.NORTH);
  JPanel center=new JPanel(new GridLayout(1,4,15,15));center.setOpaque(false);
  String[] names={"TOTAL PEMOHON","PENGAJUAN","TOTAL POKOK KREDIT","PEMBAYARAN"};
  String[] symbols={"P","A","Rp","B"};
  Color[] accents={new Color(39,121,210),new Color(20,158,132),new Color(118,93,205),new Color(230,151,54)};
  for(int i=0;i<4;i++){
   JPanel card=new JPanel(new BorderLayout(8,12));card.setBackground(Color.WHITE);card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line),BorderFactory.createEmptyBorder(18,19,18,18)));
   JPanel top=new JPanel(new BorderLayout());top.setOpaque(false);
   JLabel l=new JLabel(names[i]);l.setFont(new Font("Segoe UI",Font.BOLD,10));l.setForeground(muted);
   JLabel icon=new JLabel(symbols[i],SwingConstants.CENTER);icon.setOpaque(true);icon.setBackground(new Color(accents[i].getRed(),accents[i].getGreen(),accents[i].getBlue(),25));icon.setForeground(accents[i]);icon.setFont(new Font("Segoe UI",Font.BOLD,15));icon.setPreferredSize(new Dimension(38,38));
   top.add(l,BorderLayout.WEST);top.add(icon,BorderLayout.EAST);
   JLabel v=new JLabel("-");v.setFont(new Font("Segoe UI",Font.BOLD,25));v.setForeground(new Color(28,45,68));
   card.add(top,BorderLayout.NORTH);card.add(v,BorderLayout.CENTER);
   JPanel stripe=new JPanel();stripe.setBackground(accents[i]);stripe.setPreferredSize(new Dimension(5,4));card.add(stripe,BorderLayout.SOUTH);
   card.putClientProperty("value",v);center.add(card);
  }
  DefaultCategoryDataset ds=new DefaultCategoryDataset();ds.addValue(0,"Jumlah","Pemohon");ds.addValue(0,"Jumlah","Pengajuan");ds.addValue(0,"Jumlah","Pembayaran");
  JFreeChart chart=ChartFactory.createBarChart("Aktivitas SmartCredit","Kategori","Jumlah",ds);
  chart.setBackgroundPaint(Color.WHITE);chart.getTitle().setFont(new Font("Segoe UI",Font.BOLD,17));chart.getTitle().setPaint(new Color(35,54,79));chart.getLegend().setVisible(false);
  org.jfree.chart.plot.CategoryPlot plot=chart.getCategoryPlot();
  plot.setBackgroundPaint(new Color(250,252,255));plot.setDomainGridlinePaint(new Color(231,237,245));plot.setRangeGridlinePaint(new Color(231,237,245));plot.setOutlineVisible(false);
  plot.getDomainAxis().setTickLabelFont(new Font("Segoe UI",Font.PLAIN,11));plot.getRangeAxis().setTickLabelFont(new Font("Segoe UI",Font.PLAIN,10));
  plot.getDomainAxis().setLabelFont(new Font("Segoe UI",Font.BOLD,11));plot.getRangeAxis().setLabelFont(new Font("Segoe UI",Font.BOLD,11));
  org.jfree.chart.renderer.category.BarRenderer renderer=(org.jfree.chart.renderer.category.BarRenderer)plot.getRenderer();
  renderer.setSeriesPaint(0,new Color(48,132,218));renderer.setBarPainter(new org.jfree.chart.renderer.category.StandardBarPainter());renderer.setShadowVisible(false);renderer.setMaximumBarWidth(0.16);
  ChartPanel chartPanel=new ChartPanel(chart);chartPanel.setBackground(Color.WHITE);chartPanel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line),BorderFactory.createEmptyBorder(12,12,12,12)));
  JPanel lower=new JPanel(new BorderLayout());lower.setBackground(Color.WHITE);lower.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));lower.add(chartPanel,BorderLayout.CENTER);
  JPanel body=new JPanel(new BorderLayout(0,17));body.setOpaque(false);body.add(center,BorderLayout.NORTH);body.add(lower,BorderLayout.CENTER);p.add(body,BorderLayout.CENTER);
  JButton refresh=new JButton("Perbarui Statistik"){
   @Override protected void paintComponent(Graphics g){
    Graphics2D g2=(Graphics2D)g.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
    g2.setColor(getModel().isRollover()?new Color(44,128,215):new Color(34,112,194));
    g2.fillRoundRect(0,0,getWidth(),getHeight(),10,10);g2.dispose();
    super.paintComponent(g);
   }
  };
  refresh.setContentAreaFilled(false);refresh.setOpaque(false);refresh.setBorderPainted(false);refresh.setFocusPainted(false);refresh.setRolloverEnabled(true);
  refresh.setForeground(Color.WHITE);refresh.setFont(new Font("Segoe UI",Font.BOLD,12));refresh.setBorder(BorderFactory.createEmptyBorder(10,18,10,18));
  refresh.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
  refresh.addActionListener(e->refreshDashboard(center,ds));
  JPanel foot=new JPanel(new FlowLayout(FlowLayout.RIGHT,0,0));foot.setOpaque(false);foot.add(refresh);p.add(foot,BorderLayout.SOUTH);
  SwingUtilities.invokeLater(()->refreshDashboard(center,ds));return p;
 }

 private JPanel applicants(){
  JPanel p=new JPanel(new BorderLayout(8,8));p.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
  JPanel form=new JPanel(new GridLayout(2,5,8,5));
  JTextField nik=new JTextField(),nama=new JTextField(),tel=new JTextField(),alamat=new JTextField(),gaji=new JTextField();
  for(String s:new String[]{"NIK","Nama","Telepon","Alamat","Pendapatan/bulan"})form.add(new JLabel(s));
  for(JTextField f:new JTextField[]{nik,nama,tel,alamat,gaji})form.add(f);
  JButton add=new JButton("Tambah Pemohon"),del=new JButton("Hapus Baris Terpilih"),reload=new JButton("Muat Ulang"),imp=new JButton("Impor Excel");
  JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT));actions.add(add);actions.add(del);actions.add(reload);actions.add(imp);
  JPanel top=new JPanel(new BorderLayout());top.add(form,BorderLayout.CENTER);top.add(actions,BorderLayout.SOUTH);p.add(top,BorderLayout.NORTH);
  applicantModel=model("ID","NIK","Nama","Telepon","Pendapatan");applicantTable=new JTable(applicantModel);p.add(new JScrollPane(applicantTable),BorderLayout.CENTER);
  add.addActionListener(e->{try{dao.addApplicant(nik.getText().trim(),nama.getText().trim(),tel.getText().trim(),alamat.getText().trim(),Double.parseDouble(gaji.getText()));clear(nik,nama,tel,alamat,gaji);refreshApplicants();refreshPeople();}catch(Exception ex){error(ex);}});
  del.addActionListener(e->{int r=applicantTable.getSelectedRow();if(r>=0)try{dao.deleteApplicant(Integer.parseInt(applicantModel.getValueAt(r,0).toString()));refreshApplicants();refreshPeople();}catch(Exception ex){error(ex);}else msg("Pilih pemohon yang akan dihapus.");});
  reload.addActionListener(e->refreshApplicants());
  imp.addActionListener(e->{JFileChooser fc=new JFileChooser();if(fc.showOpenDialog(this)==JFileChooser.APPROVE_OPTION)try{int count=0;for(String[] row:ExcelUtil.importApplicants(fc.getSelectedFile())){dao.addApplicant(row[0],row[1],row[2],row[3],Double.parseDouble(row[4]));count++;}refreshApplicants();refreshPeople();msg(count+" data pemohon berhasil diimpor.");}catch(Exception ex){error(ex);}});
  return p;
 }

 private JPanel simulation(){
  JPanel p=new JPanel(new BorderLayout(12,12));p.setBorder(BorderFactory.createEmptyBorder(18,18,18,18));
  JPanel f=new JPanel(new GridLayout(0,2,10,10));personBox=new JComboBox<>();typeBox=new JComboBox<>();
  f.add(new JLabel("Pemohon"));f.add(personBox);f.add(new JLabel("Jenis kredit"));f.add(typeBox);
  f.add(new JLabel("Pokok pinjaman (Rp)"));f.add(principal);f.add(new JLabel("Pendapatan bulanan (Rp)"));f.add(income);
  f.add(new JLabel("Bunga per tahun (%)"));f.add(rate);f.add(new JLabel("Metode bunga"));f.add(method);
  JButton calc=new JButton("Bandingkan Tenor & Rekomendasikan"),save=new JButton("Simpan Pengajuan Terpilih");
  JPanel buttons=new JPanel(new FlowLayout(FlowLayout.LEFT));buttons.add(calc);buttons.add(save);
  JPanel north=new JPanel(new BorderLayout());north.add(f,BorderLayout.CENTER);north.add(buttons,BorderLayout.SOUTH);p.add(north,BorderLayout.NORTH);
  simulationOut.setEditable(false);simulationOut.setFont(new Font(Font.MONOSPACED,Font.PLAIN,13));p.add(new JScrollPane(simulationOut),BorderLayout.CENTER);
  calc.addActionListener(e->calculate());save.addActionListener(e->saveSelected());return p;
 }

 private JPanel applications(){
  JPanel p=new JPanel(new BorderLayout(8,8));p.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
  JPanel form=new JPanel(new GridLayout(2,4,10,6));
  for(String s:new String[]{"Pemohon","Jenis kredit","Pokok pinjaman (Rp)","Tenor (bulan)"})form.add(new JLabel(s));
  form.add(appPersonBox);form.add(appTypeBox);form.add(appPokok);form.add(appTenor);
  JButton hitung=new JButton("Hitung Pratinjau"),simpan=new JButton("Simpan Pengajuan"),refresh=new JButton("Refresh");
  JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT));actions.add(simpan);actions.add(hitung);actions.add(refresh);
  JPanel south=new JPanel(new GridLayout(2,1,0,2));south.add(actions);south.add(appPreview);
  JPanel top=new JPanel(new BorderLayout());top.add(form,BorderLayout.CENTER);top.add(south,BorderLayout.SOUTH);p.add(top,BorderLayout.NORTH);
  appModel=model("ID","Pemohon","Jenis Kredit","Pokok","Tenor","Angsuran","Total Bayar","Rasio %","Rekomendasi","Status");
  appTable=new JTable(appModel);p.add(new JScrollPane(appTable),BorderLayout.CENTER);
  hitung.addActionListener(e->{try{double[] v=hitungPengajuan();appPreview.setText(String.format("Angsuran %s/bln  |  Total bayar %s  |  Rasio %.2f%%  |  %s",Format.rupiah(v[3]),Format.rupiah(v[4]),v[5],decide(v[5])));}catch(Exception ex){error(ex);}});
  simpan.addActionListener(e->{try{
   double[] v=hitungPengajuan();String[] person=people.get(appPersonBox.getSelectedIndex()),type=types.get(appTypeBox.getSelectedIndex());
   long id=dao.saveApplication(Integer.parseInt(person[0]),Integer.parseInt(type[0]),v[0],(int)v[1],type[3],v[2],v[3],v[4],v[5],decide(v[5]));
   appPokok.setText("");appPreview.setText(" ");msg("Pengajuan tersimpan. ID: "+id);refreshApplications();
  }catch(Exception ex){error(ex);}});
  refresh.addActionListener(e->refreshApplications());
  return p;
 }

 private double[] hitungPengajuan(){
  int pi=appPersonBox.getSelectedIndex(),ti=appTypeBox.getSelectedIndex();
  if(pi<0||ti<0)throw new IllegalStateException("Pilih pemohon dan jenis kredit terlebih dahulu.");
  double p;int n;
  try{p=Double.parseDouble(appPokok.getText().trim());n=Integer.parseInt(appTenor.getText().trim());}
  catch(NumberFormatException ex){throw new IllegalStateException("Pokok dan tenor harus berupa angka.");}
  String[] t=types.get(ti);double rate=Double.parseDouble(t[2]),min=Double.parseDouble(t[4]),max=Double.parseDouble(t[5]);
  if(p<min||p>max)throw new IllegalStateException("Pokok "+t[1]+" harus antara "+Format.rupiah(min)+" dan "+Format.rupiah(max)+".");
  if(n<=0||n>120)throw new IllegalStateException("Tenor harus antara 1 dan 120 bulan.");
  Kredit k="EFEKTIF".equalsIgnoreCase(t[3])?new KreditUsaha(rate):new KreditKendaraan(rate);
  LoanResult r=k.calculate(p,rate,n);
  double inc=Double.parseDouble(people.get(pi)[2]);
  double ratio=inc<=0?100:r.monthlyInstallment()/inc*100;
  return new double[]{p,n,rate,r.monthlyInstallment(),r.totalPayment(),ratio};
 }

 private String decide(double ratio){return ratio<=30?"DIREKOMENDASIKAN":ratio<=40?"PERTIMBANGKAN":"DI LUAR ANGGARAN";}

 private JPanel payments(){
  JPanel p=new JPanel(new GridLayout(0,2,10,10));p.setBorder(BorderFactory.createEmptyBorder(30,30,30,30));
  JTextField id=new JTextField(),ke=new JTextField(),jumlah=new JTextField(),note=new JTextField();
  p.add(new JLabel("ID Pengajuan"));p.add(id);p.add(new JLabel("Angsuran ke-"));p.add(ke);
  p.add(new JLabel("Jumlah pembayaran (Rp)"));p.add(jumlah);p.add(new JLabel("Catatan"));p.add(note);
  JButton pay=new JButton("Catat Pembayaran");p.add(new JLabel("Pembayaran dicatat dengan transaksi database."));p.add(pay);
  pay.addActionListener(e->{try{dao.payment(Long.parseLong(id.getText()),Integer.parseInt(ke.getText()),Double.parseDouble(jumlah.getText()),note.getText());msg("Pembayaran berhasil dicatat.");refreshApplications();}catch(Exception ex){error(ex);}});
  return p;
 }

 private JPanel reports(){
  JPanel p=new JPanel(new FlowLayout(FlowLayout.LEFT,15,20));
  JButton export=new JButton("Ekspor Laporan Pengajuan ke Excel (.xlsx)");
  export.addActionListener(e->{JFileChooser c=new JFileChooser();c.setSelectedFile(new File("laporan_smartcredit.xlsx"));if(c.showSaveDialog(this)==JFileChooser.APPROVE_OPTION)try{ExcelUtil.export(new String[]{"ID","Pemohon","Jenis Kredit","Pokok","Tenor","Angsuran","Total Bayar","Rasio","Rekomendasi","Status"},dao.applications(),c.getSelectedFile());msg("File Excel berhasil dibuat.");}catch(Exception ex){error(ex);}});
  p.add(export);return p;
 }

 private void calculate(){
  try{
   double p=Double.parseDouble(principal.getText()),inc=Double.parseDouble(income.getText()),r=Double.parseDouble(rate.getText());
   String m=method.getSelectedItem().toString();
   lastOptions=new SmartService().compare(p,r,inc,m,new int[]{6,12,18,24,36,48,60});
   StringBuilder b=new StringBuilder("HASIL PERBANDINGAN TENOR\n");
   b.append(String.format("Pokok: %s | Bunga: %.2f%% | Metode: %s\n\n",Format.rupiah(p),r,m));
   b.append(String.format("%-8s %-20s %-20s %-12s %s\n","Tenor","Angsuran/bln","Total bayar","Rasio","Keputusan"));
   for(var o:lastOptions)b.append(String.format("%-8d %-20s %-20s %-12.2f %s\n",o.months(),Format.rupiah(o.result().monthlyInstallment()),Format.rupiah(o.result().totalPayment()),o.ratio(),o.decision()));
   b.append("\nSMART ADVISOR\n").append(new SmartService().explain(lastOptions)).append("\n\nCatatan: ambang 30% hanya aturan latihan, bukan keputusan kredit nyata.");
   simulationOut.setText(b.toString());
  }catch(Exception ex){error(ex);}
 }

 private void saveSelected(){
  try{
   if(lastOptions.isEmpty())throw new IllegalStateException("Jalankan simulasi terlebih dahulu.");
   int pi=personBox.getSelectedIndex(),ti=typeBox.getSelectedIndex();
   if(pi<0||ti<0)throw new IllegalStateException("Tambahkan pemohon dan pilih jenis kredit.");
   var best=lastOptions.stream().filter(o->o.ratio()<=30).min(Comparator.comparingDouble(o->o.result().totalPayment())).orElse(lastOptions.get(0));
   String[] person=people.get(pi),type=types.get(ti);
   double p=Double.parseDouble(principal.getText()),r=Double.parseDouble(rate.getText());
   long id=dao.saveApplication(Integer.parseInt(person[0]),Integer.parseInt(type[0]),p,best.months(),method.getSelectedItem().toString(),r,best.result().monthlyInstallment(),best.result().totalPayment(),best.ratio(),best.decision());
   msg("Pengajuan tersimpan. ID: "+id);refreshApplications();
  }catch(Exception ex){error(ex);}
 }

 private DefaultTableModel model(String... cols){return new DefaultTableModel(cols,0){public boolean isCellEditable(int r,int c){return false;}};}
 private void refreshAll(){refreshApplicants();refreshPeople();refreshApplications();}
 private void refreshApplicants(){try{if(applicantModel!=null){applicantModel.setRowCount(0);for(String[] a:dao.applicants())applicantModel.addRow(a);}}catch(Exception ex){error(ex);}}
 private void refreshPeople(){try{people=dao.applicantsSimple();types=dao.loanTypes();if(personBox!=null){personBox.removeAllItems();for(String[] a:people)personBox.addItem(a[1]+" (ID "+a[0]+")");}if(typeBox!=null){typeBox.removeAllItems();for(String[] a:types)typeBox.addItem(a[1]+" - "+a[2]+"% "+a[3]);}appPersonBox.removeAllItems();for(String[] a:people)appPersonBox.addItem(a[1]+" (ID "+a[0]+")");appTypeBox.removeAllItems();for(String[] a:types)appTypeBox.addItem(a[1]+" - "+a[2]+"% "+a[3]);}catch(Exception ex){error(ex);}}
 private void refreshApplications(){try{if(appModel!=null){appModel.setRowCount(0);for(String[] a:dao.applications())appModel.addRow(a);}}catch(Exception ex){error(ex);}}
 private void refreshDashboard(JPanel panel,DefaultCategoryDataset ds){try{String[] s=dao.stats();for(int i=0;i<4;i++){JPanel card=(JPanel)panel.getComponent(i);JLabel v=(JLabel)card.getClientProperty("value");v.setText(i==2?Format.rupiah(Double.parseDouble(s[i])):s[i]);}ds.setValue(Integer.parseInt(s[0]),"Jumlah","Pemohon");ds.setValue(Integer.parseInt(s[1]),"Jumlah","Pengajuan");ds.setValue(Integer.parseInt(s[3]),"Jumlah","Pembayaran");}catch(Exception ex){error(ex);}}
 private void clear(JTextField... f){for(JTextField x:f)x.setText("");}
 private void msg(String s){JOptionPane.showMessageDialog(this,s);}
 private void error(Exception e){JOptionPane.showMessageDialog(this,e.getMessage(),"Terjadi kesalahan",JOptionPane.ERROR_MESSAGE);}
}