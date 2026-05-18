package org.yourcompany.yourproject;

import java.io.FileOutputStream;
import java.io.IOException;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

/**
 * Clase para generar PDF.
 * * @author Lopez, Macay y Paillacho
 * @version 1.0
 * @since 2026
 */
public class GenerarPDF {

   /**
    * Genera PDF con los datos del docente.
    * * @param nombre nombre
    * @param apellido apellido
    * @param cedula cedula
    * @param facultad facultad
    * @param carrera carrera
    * @param r registro
    */
   public static void crearPDF(String nombre, String apellido, int cedula, 
                               String facultad, String carrera, Registro r) {
      Document documento = new Document(PageSize.A6);
      try {
         // Nombre del archivo basado en la cédula del docente
         String nombreArchivo = "Reporte_" + cedula + ".pdf";
         PdfWriter.getInstance(documento, new FileOutputStream(nombreArchivo));
         documento.open();

         // Fuentes para el diseño
         Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.BLUE);
         Font fuenteNormal = FontFactory.getFont(FontFactory.HELVETICA, 11);

         // Título principal
         Paragraph titulo = new Paragraph("DATOS DEL DOCENTE\n\n", fuenteTitulo);
         titulo.setAlignment(Element.ALIGN_CENTER);
         documento.add(titulo);

         // Agregar los datos uno debajo de otro
         Paragraph datos = new Paragraph();
         datos.setFont(fuenteNormal);
         datos.add("Docente: " + nombre + " " + apellido + "\n");
         datos.add("Cédula: " + cedula + "\n");
         datos.add("Facultad: " + facultad + "\n");
         datos.add("Carrera: " + carrera + "\n");
         datos.add("Fecha: " + r.getfecha().mostrarInfo() + "\n");
         datos.add("Hora Entrada: " + r.gethora_llegada() + "\n");
         
         // Si ya se registró la salida, también agregamos esos datos
         if (r.gethora_salida() != null && !r.gethora_salida().isEmpty()) {
            datos.add("Hora Salida: " + r.gethora_salida() + "\n");
            datos.add("Horas Trabajadas: " + String.format("%.2f hrs", r.calcularHorasTrabajadas()) + "\n");
         }

         documento.add(datos);
         System.out.println("PDF generado correctamente: " + nombreArchivo);

      } catch (DocumentException | IOException e) {
         System.err.println("Error al generar el PDF: " + e.getMessage());
      } finally {
         documento.close();
      }
   }
}