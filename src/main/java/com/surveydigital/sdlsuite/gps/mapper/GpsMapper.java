/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.surveydigital.sdlsuite.gps.mapper;

//import com.opencsv.CSVParser;
//import com.opencsv.CSVReader;
//import com.opencsv.exceptions.CsvException;
import java.awt.Color;
import java.awt.Desktop;
import java.io.BufferedReader;
import org.locationtech.jts.geom.Point;
import java.util.List;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.text.BadLocationException;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.eclipse.emf.ecore.util.EContentsEList.FeatureIterator;
import org.geotools.api.data.DataStore;
import org.geotools.api.data.DataStoreFinder;
import org.geotools.api.data.FileDataStore;
import org.geotools.api.data.FileDataStoreFinder;
import org.geotools.api.data.SimpleFeatureSource;
import org.geotools.api.feature.simple.SimpleFeature;
import org.geotools.api.referencing.crs.CoordinateReferenceSystem;
import org.geotools.data.simple.SimpleFeatureIterator;
import org.geotools.geometry.jts.JTSFactoryFinder;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.index.strtree.STRtree;

/**
 *
 * @author Dasarna
 */
public class GpsMapper extends javax.swing.JFrame {

    private javax.swing.table.DefaultTableModel tbModel;
    private StyledDocument std;
    private Style defaultStyle;
    private Style greenStyle;
    private Style redStyle;
    private static String SHP = "lka_admbnda_adm4_slsd_20220816.shp";
    /**
     * Creates new form GpsMapper
     */
    public GpsMapper() {
        initComponents();
        
        this.tbModel = new javax.swing.table.DefaultTableModel(
                new Object [][] {
                {null, null, null, null}
            },
            new String [] {
                "GND", "DSD", "DIST", "PROV"
            }
        );
        
        this.jTable1.setModel(tbModel);
        
        // Define styles
        std = this.jTextPane1.getStyledDocument();
        defaultStyle = std.addStyle("default", null);
        StyleConstants.setForeground(defaultStyle, Color.LIGHT_GRAY); // Default color

        greenStyle = std.addStyle("green", null);
        StyleConstants.setForeground(greenStyle, Color.GREEN); // Green for "OK"
        
        redStyle = std.addStyle("red", null);
        StyleConstants.setForeground(redStyle, Color.RED); // Red for "ERROR"
    }
    
    private void appendToTextPane(String message) {
        
        try {
            // Split the message to handle "OK" separately
            int okStart = message.indexOf("[OK]");
            int errorStart = message.indexOf("[ERROR]");
            
            if (okStart != -1) {
                // Append text before "[OK]"
                if (okStart > 0) {
                    std.insertString(std.getLength(), message.substring(0, okStart), defaultStyle);
                }

                // Append "[OK]" in green
                std.insertString(std.getLength(), "[OK]", greenStyle);

                // Append text after "[OK]"
                if (okStart + 4 < message.length()) {
                    std.insertString(std.getLength(), message.substring(okStart + 4), defaultStyle);
                }
            } else if (errorStart !=  -1) {
                // Append text before "[OK]"
                if (errorStart > 0) {
                    std.insertString(std.getLength(), message.substring(0, errorStart), defaultStyle);
                }

                // Append "[OK]" in green
                std.insertString(std.getLength(), "[ERROR]", redStyle);

                // Append text after "[OK]"
                if (errorStart + 7 < message.length()) {
                    std.insertString(std.getLength(), message.substring(errorStart + 7), defaultStyle);
                }
            } else {
                // If "[OK]" not found, append the whole message with default style
                std.insertString(std.getLength(), message, defaultStyle);
            }
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jTextField3 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        jButton6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("GPS Mapper");
        setResizable(false);

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel1.setText("Lat:");

        jLabel2.setText("Lon:");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jButton1.setText("Search");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Clear");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextField1)
                            .addComponent(jTextField2, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1)
                            .addComponent(jButton2))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel3.setText("Coordinate File:");

        jButton3.setText("...");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("Generate");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton4)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(jButton3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButton5.setText("Close");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jTextPane1.setBackground(new java.awt.Color(0, 0, 0));
        jTextPane1.setBorder(null);
        jTextPane1.setFont(new java.awt.Font("Courier New", 1, 12)); // NOI18N
        jTextPane1.setForeground(new java.awt.Color(204, 204, 204));
        jTextPane1.setCaretColor(new java.awt.Color(204, 204, 204));
        jScrollPane3.setViewportView(jTextPane1);

        jButton6.setBackground(new java.awt.Color(255, 255, 255));
        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton6.setForeground(new java.awt.Color(51, 51, 255));
        jButton6.setText("HELP");
        jButton6.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton5))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane3))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 187, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        try {
            boolean found = false;
            
            double lat = Double.parseDouble(this.jTextField1.getText());
            double lon = Double.parseDouble(this.jTextField2.getText());
            
            this.jTextPane1.setText("");
            this.appendToTextPane("Searching for a single point ...\n");
            this.appendToTextPane("Parsing lat-lon ...\n");
            this.appendToTextPane("Latitude:\t" + lat);
            this.appendToTextPane("\nLongitude:\t" + lon);
            
            GeometryFactory geometryFactory = JTSFactoryFinder.getGeometryFactory();
            
            FileDataStore store = FileDataStoreFinder.
                    getDataStore(new File(SHP));
            SimpleFeatureSource featureSource = store.getFeatureSource();
            
            CoordinateReferenceSystem targetCRS = featureSource.getSchema().getCoordinateReferenceSystem();
            String adm4 = ""; String adm3 = ""; String adm2 = ""; String adm1 = "";
            
            try (SimpleFeatureIterator it = featureSource.getFeatures().features()) {
                List <SimpleFeature> polygons = new ArrayList<>();
                while (it.hasNext()) {
                    polygons.add(it.next());
                }
                
                Point point = geometryFactory.createPoint(new Coordinate(lon, lat));
                
                for (SimpleFeature polygonFeature : polygons) {
                    Geometry polygon = (Geometry) polygonFeature.getDefaultGeometry();
                    if (polygon.contains(point)) {
                        adm4 = (String) polygonFeature.getAttribute("ADM4_EN");
                        adm3 = (String) polygonFeature.getAttribute("ADM3_EN");
                        adm2 = (String) polygonFeature.getAttribute("ADM2_EN");
                        adm1 = (String) polygonFeature.getAttribute("ADM1_EN");
                        found = true;
                        break;
                    }
                }
                
                if (!found) this.appendToTextPane("\n[ERROR] Point not found within spatial file ...");
            }
            
            //this.jTextArea1.append("\nADM4: " +adm4+ "ADM3: " +adm3+ "ADM2: " +adm2+ "ADM1: " +adm1);
            
            this.tbModel.setValueAt(adm4, 0, 0);
            this.tbModel.setValueAt(adm3, 0, 1);
            this.tbModel.setValueAt(adm2, 0, 2);
            this.tbModel.setValueAt(adm1, 0, 3);            
        } catch (NumberFormatException e) {
            //this.jTextArea1.append(e.printStackTrace());
            //this.jTextArea1.append("\n" + e.toString());
            JOptionPane.showMessageDialog(null, e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            this.appendToTextPane("\n[ERROR] " + e.toString());
        }
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed
    
    private String cleanHeader(String value) {
        // Remove BOM if present and trim whitespace
        return value.replace("\uFEFF", "").trim();
    }
    
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showOpenDialog(this);
        
        if (option == JFileChooser.APPROVE_OPTION) {
            try (BufferedReader br = new BufferedReader(
            new InputStreamReader(new FileInputStream(fileChooser.getSelectedFile()), StandardCharsets.UTF_8))) {
                String firstLine = br.readLine();
                if (firstLine == null) {
                    JOptionPane.showMessageDialog(this, "Empty file!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }                
                // Remove UTF-8 BOM if present
                if (firstLine.startsWith("\uFEFF")) {
                    firstLine = firstLine.substring(1);
                }
                
                // Validate header
                String[] header = firstLine.split(",");
                String col1 = cleanHeader(header[0]);
                String col2 = cleanHeader(header[1]);
                String col3 = cleanHeader(header[2]);
                
                if (header.length < 3 ||
                    !col1.trim().equalsIgnoreCase("id") ||
                    !col2.trim().equalsIgnoreCase("latitude") ||
                    !col3.trim().equalsIgnoreCase("longitude")) {
                    System.out.println("."+col1+col2+col3+".");
                    JOptionPane.showMessageDialog(this,
                            "Invalid header! Required: id, latitude, longitude",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                String line;
                int rowNum = 2;
                
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;

                    String[] cols = line.split(",");
                    if (cols.length < 3 ||
                        cols[0].trim().isEmpty() ||
                        cols[1].trim().isEmpty() ||
                        cols[2].trim().isEmpty()) {
                        JOptionPane.showMessageDialog(this,
                                "Empty cell found at row " + rowNum,
                                "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    rowNum++;
                }

                //JOptionPane.showMessageDialog(this, "CSV loaded and validated successfully!");
                this.jTextField3.setText(fileChooser.getSelectedFile().getAbsolutePath());
                this.jTextPane1.setText("");
                this.appendToTextPane("[OK] CSV loaded and validated successfully ...");
            }
            catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error reading CSV: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                this.appendToTextPane("\n[ERROR] " + ex.getMessage());
            }
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        String inputCsv = this.jTextField3.getText(); // id,latitude,longitude
        String shapefilePath = SHP; 
        String outputCsv = "output.csv";

        if (inputCsv.isBlank()) {
            JOptionPane.showMessageDialog(this, "Invalid input file ...",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            this.appendToTextPane("\nGenerating spatial index ...");
            // 1. Load shapefile
            File file = new File(shapefilePath);
            Map<String, Object> map = new HashMap<>();
            map.put("url", file.toURI().toURL());

            DataStore dataStore = DataStoreFinder.getDataStore(map);
            String typeName = dataStore.getTypeNames()[0];
            SimpleFeatureSource featureSource = dataStore.getFeatureSource(typeName);

            // 2. Build spatial index
            STRtree index = new STRtree();
            List<SimpleFeature> featuresList = new ArrayList<>();

            try (SimpleFeatureIterator it = featureSource.getFeatures().features()) {
                while (it.hasNext()) {
                    SimpleFeature feature = it.next();
                    Geometry geom = (Geometry) feature.getDefaultGeometry();
                    index.insert(geom.getEnvelopeInternal(), feature);
                    featuresList.add(feature);
                }
            }
            index.build();
            this.appendToTextPane("\n[OK] Spatial index built with " + featuresList.size() + " polygons ...");

            // 3. Read CSV and clean headers
            /*
            Reader reader = new InputStreamReader(new FileInputStream(inputCsv), StandardCharsets.UTF_8);
            CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim());

            Map<String, Integer> cleanedHeaderMap = new LinkedHashMap<>();
            csvParser.getHeaderMap().forEach((header, ind) -> {
                cleanedHeaderMap.put(header.replace("\uFEFF", "").trim().toLowerCase(), ind);
            });
            */
            
            Reader reader = new InputStreamReader(new FileInputStream(inputCsv), StandardCharsets.UTF_8);
            String content = new String(Files.readAllBytes(Paths.get(inputCsv)), StandardCharsets.UTF_8);
            content = content.replace("\uFEFF", ""); // Remove BOM
            Files.write(Paths.get(inputCsv), content.getBytes(StandardCharsets.UTF_8));

            CSVParser csvParser = new CSVParser(
            new FileReader(inputCsv, StandardCharsets.UTF_8),
            CSVFormat.DEFAULT.withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim()
            );
            
            // SAVE AS DIALOG BOX
            JFileChooser fileChooser = new JFileChooser();
            // Set CSV file filter
            fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
                @Override
                public boolean accept(File f) {
                    return f.isDirectory() || f.getName().toLowerCase().endsWith(".csv");
                }

                @Override
                public String getDescription() {
                    return "CSV Files (*.csv)";
                }
            });
            // Show save dialog
            int result = fileChooser.showSaveDialog(this);
            
            if (result == JFileChooser.APPROVE_OPTION) {
                this.appendToTextPane("\nWriting to file ...");
                File selectedFile = fileChooser.getSelectedFile();
                outputCsv = selectedFile.getAbsolutePath();
                
                // Ensure .csv extension
                if (!outputCsv.toLowerCase().endsWith(".csv")) {
                    outputCsv += ".csv";
                }
                
                Writer writer = new OutputStreamWriter(new FileOutputStream(outputCsv), StandardCharsets.UTF_8);
                CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT
                        .withHeader("Id", "Latitude", "Longitude", "GND", "DSD", "District", "Province"));

                GeometryFactory gf = new GeometryFactory();

                for (CSVRecord record : csvParser) {
                    /*String id = record.get(cleanedHeaderMap.containsKey("id") ? "id" : record.getParser().getHeaderNames().get(0)).trim();
                    String latStr = record.get(cleanedHeaderMap.containsKey("latitude") ? "latitude" : "lat").trim();
                    String lonStr = record.get(cleanedHeaderMap.containsKey("longitude") ? "longitude" : "lon").trim();
                    */
                    String id = record.get("id").trim();
                    String latStr = record.get("latitude").trim();
                    String lonStr = record.get("longitude").trim();


                    if (id.isEmpty() || latStr.isEmpty() || lonStr.isEmpty()) {
                        continue;
                    }

                    double lat = Double.parseDouble(latStr);
                    double lon = Double.parseDouble(lonStr);

                    // Create point
                    Point point = gf.createPoint(new Coordinate(lon, lat));

                    // Search in index
                    @SuppressWarnings("unchecked")
                    List<SimpleFeature> candidates = index.query(point.getEnvelopeInternal());
                    String adm4 = "", adm3 = "", adm2 = "", adm1 = "";

                    for (SimpleFeature f : candidates) {
                        Geometry poly = (Geometry) f.getDefaultGeometry();
                        if (poly.contains(point)) {
                            adm4 = String.valueOf(f.getAttribute("ADM4_EN"));
                            adm3 = String.valueOf(f.getAttribute("ADM3_EN"));
                            adm2 = String.valueOf(f.getAttribute("ADM2_EN"));
                            adm1 = String.valueOf(f.getAttribute("ADM1_EN"));
                            break;
                        }
                    }

                    csvPrinter.printRecord(id, lat, lon, adm4, adm3, adm2, adm1);
                }

                csvParser.close();
                csvPrinter.flush();
                csvPrinter.close();
                dataStore.dispose();

                this.appendToTextPane("\n[OK] Processing complete. Results saved to " + outputCsv + " ...");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.toString());
            this.appendToTextPane("\n[ERROR]" + e.toString());
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        
        try {
                // Method 1: Open local HTML file
                File htmlFile = new File("help.html"); // path relative to JAR location
                Desktop.getDesktop().browse(htmlFile.toURI());
                //String htmlFile = new File("help.html").getAbsolutePath();
                //Runtime.getRuntime().exec(new String[]{"cmd", "/c", "start msedge \"" + htmlFile + "\""});
                // Method 2 (if online help):
                // Desktop.getDesktop().browse(new URI("https://example.com/help.html"));
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Unable to open help file.", "Error", JOptionPane.ERROR_MESSAGE);
            }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        this.jTextField1.setText("");
        this.jTextField2.setText("");
        
        this.tbModel.setValueAt("", 0, 0);
        this.tbModel.setValueAt("", 0, 1);
        this.tbModel.setValueAt("", 0, 2);
        this.tbModel.setValueAt("", 0, 3);        
    }//GEN-LAST:event_jButton2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(GpsMapper.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GpsMapper.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GpsMapper.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GpsMapper.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GpsMapper().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextPane jTextPane1;
    // End of variables declaration//GEN-END:variables
}
