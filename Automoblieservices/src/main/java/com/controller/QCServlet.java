package com.controller;

import java.io.IOException;
import java.util.List;

import com.dao.InvoiceDetailsDAO;
import com.dao.InvoiceImageDAO;
import com.model.InvoiceDetailsModel;
import com.model.InvoiceImageModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/QCServlet")
public class QCServlet extends HttpServlet {

    // =============================
    // QC PAGE LOAD
    // =============================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String qcUser = (String) session.getAttribute("username");

        if (qcUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        InvoiceImageDAO imageDao = new InvoiceImageDAO();
        InvoiceDetailsDAO detailsDao = new InvoiceDetailsDAO();

        // Get next completed image
        InvoiceImageModel image =
                imageDao.getNextCompletedImageForQC(qcUser);

        if (image == null) {
            session.setAttribute("imagePath", "");
            response.sendRedirect("qc_invoice_ui.jsp");
            return;
        }

        session.setAttribute("imageId", image.getImageId());
        session.setAttribute(
                "imagePath",
                "invoice_images/" + image.getImagePath()
        );

        // HEADER → BLANK (QC MANUAL)
        session.setAttribute("vendorname", "");
        session.setAttribute("invoicenumber", "");
        session.setAttribute("invoiceissuedate", "");
        session.setAttribute("poNo", "");
        session.setAttribute("total", "");

        // ITEMS → FETCH VC DATA (READ ONLY)
        List<InvoiceDetailsModel> items =
                detailsDao.getItemsByImageId(image.getImageId());

        session.setAttribute("qcItems", items);

        response.sendRedirect("qc_invoice_ui.jsp");
    }

    // =============================
    // QC SUBMIT (HEADER ONLY)
    // =============================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Integer imageId = (Integer) session.getAttribute("imageId");
        String qcUser = (String) session.getAttribute("username");

        if (imageId == null || qcUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        InvoiceDetailsDAO dao = new InvoiceDetailsDAO();

        dao.updateHeaderByQC(
                imageId,
                request.getParameter("vendorname"),
                request.getParameter("invoicenumber"),
                request.getParameter("invoiceissuedate"),
                request.getParameter("poNo"),
                request.getParameter("total"),
                qcUser
        );

        // Update image status
        InvoiceImageDAO imageDao = new InvoiceImageDAO();
        imageDao.updateStatus(imageId, "qc_completed", qcUser);

        response.sendRedirect("QCServlet");
    }
}
