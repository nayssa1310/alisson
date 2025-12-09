package com.ferreteria.alisson.controller;

import com.ferreteria.alisson.model.Venta;
import com.ferreteria.alisson.repository.VentaRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@Controller
public class ReporteController {

    @Autowired private VentaRepository ventaRepo;

    @GetMapping("/reportes")
    public String verReportes(Model model) {
        model.addAttribute("ventas", ventaRepo.findAll());
        return "reportes";
    }

    @GetMapping("/reportes/exportar/excel")
    public void exportarExcel(HttpServletResponse response) throws IOException {
        response.setContentType("application/octet-stream");
        String headerKey = "Content-Disposition";
        String headerValue = "attachment; filename=reporte_ventas.xlsx";
        response.setHeader(headerKey, headerValue);

        List<Venta> listaVentas = ventaRepo.findAll();

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Ventas");
            
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("ID Venta");
            headerRow.createCell(1).setCellValue("Fecha");
            headerRow.createCell(2).setCellValue("Cliente");
            headerRow.createCell(3).setCellValue("Total");

            int rowIdx = 1;
            for (Venta v : listaVentas) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(v.getIdVenta());
                row.createCell(1).setCellValue(v.getFechaHora().toString());
                row.createCell(2).setCellValue(v.getCliente() != null ? v.getCliente().getNombre() : "Público");
                row.createCell(3).setCellValue(v.getMontoTotal());
            }

            workbook.write(response.getOutputStream());
        }
    }
}