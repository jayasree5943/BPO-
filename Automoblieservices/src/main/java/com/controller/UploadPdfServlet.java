package com.controller;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import javax.imageio.ImageIO;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import com.dao.InvoiceImageDAO;
import com.model.InvoiceImageModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/UploadPdfServlet")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,    // 1MB
    maxFileSize = 1024 * 1024 * 10,     // 10MB
    maxRequestSize = 1024 * 1024 * 50   // 50MB
)
public class UploadPdfServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        Part pdfPart = request.getPart("pdfFile");
        String originalFileName = pdfPart.getSubmittedFileName();

        if (originalFileName == null || !originalFileName.toLowerCase().endsWith(".pdf")) {
            out.println("<h3 style='color:red;'>Only PDF files are allowed</h3>");
            out.println("<a href='image.jsp'>Go Back</a>");
            return;
        }

        // =============================
        // DIRECTORIES
        // =============================
        String webPath = getServletContext().getRealPath("/");
        String pdfDir = webPath + "temp_pdfs/";
        String imageDir = webPath + "invoice_images/";

        new File(pdfDir).mkdirs();
        new File(imageDir).mkdirs();

        long timestamp = System.currentTimeMillis();
        String pdfPath = pdfDir + timestamp + "_" + originalFileName.replace(" ", "_");
        pdfPart.write(pdfPath);

        InvoiceImageDAO dao = new InvoiceImageDAO();

        out.println("<h2>PDF Upload Result</h2>");
        out.println("<p><b>File:</b> " + originalFileName + "</p>");

        try (PDDocument document = PDDocument.load(new File(pdfPath))) {

            PDFRenderer renderer = new PDFRenderer(document);
            int totalPages = document.getNumberOfPages();
            int success = 0;

            out.println("<p>Total Pages: " + totalPages + "</p><hr>");

            for (int i = 0; i < totalPages; i++) {

                BufferedImage image = renderer.renderImageWithDPI(i, 150);
                String imageName = "invoice_" + timestamp + "_page_" + (i + 1) + ".jpg";
                String imagePath = imageDir + imageName;

                boolean saved = ImageIO.write(image, "jpg", new File(imagePath));

                if (saved) {
                    InvoiceImageModel model = new InvoiceImageModel();
                    model.setImagePath(imageName);
                    model.setStatus("pending");   // ⬅ ONLY pending here

                    dao.saveImage(model);
                    success++;

                    out.println("✔ Page " + (i + 1) + " saved<br>");
                }
            }

            out.println("<hr>");
            out.println("<h3>Upload Completed</h3>");
            out.println("<p>Images Created: " + success + "</p>");

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
            e.printStackTrace(out);
        }

        // Cleanup
        new File(pdfPath).delete();

        out.println("<br><a href='image.jsp'>Upload Another PDF</a>");
        out.println("<br><a href='verify_invoice_ui.jsp'>Go to VC Page</a>");
    }
}
