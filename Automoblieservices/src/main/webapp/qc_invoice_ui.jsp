<%@ page import="java.util.*,com.model.InvoiceDetailsModel,jakarta.servlet.http.HttpSession" %>

<%
    // 🔹 Direct JSP open ayite auto QCServlet call
    if (session.getAttribute("imagePath") == null) {
        response.sendRedirect("QCServlet");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>QC Invoice Entry</title>

<style>
* {
    box-sizing: border-box;
    font-family: "Segoe UI", Arial, sans-serif;
}

body {
    margin: 0;
    background: linear-gradient(135deg, #e8f1ff, #f5f9ff);
    color: #1e293b;
}

.header {
    height: 85px;
    background: #ffffff;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 0 30px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
}

.logout {
    background: #2563eb;
    color: #fff;
    border: none;
    padding: 10px 22px;
    border-radius: 6px;
    cursor: pointer;
}

.main { padding: 20px; }

.top-section { display: flex; gap: 20px; }

.form-box {
    width: 25%;
    background: #ffffff;
    padding: 22px;
    border-radius: 12px;
    box-shadow: 0 15px 30px rgba(37, 99, 235, 0.15);
}

.form-group { margin-bottom: 14px; }

.form-group label {
    font-size: 13px;
    font-weight: 600;
    display: block;
    margin-bottom: 5px;
}

.form-group input {
    width: 100%;
    padding: 10px;
    border-radius: 6px;
    border: 1px solid #c7d2fe;
}

.freeze-field {
    background-color: #f1f5f9;
    font-weight: 600;
}

.image-box {
    width: 75%;
    background: #ffffff;
    border-radius: 12px;
    box-shadow: 0 15px 30px rgba(37, 99, 235, 0.15);
    position: relative;
    min-height: 340px;
    display: flex;
    align-items: center;
    justify-content: center;
}

.invoice-img {
    max-width: 100%;
    max-height: 100%;
}

.table-box {
    margin-top: 25px;
    background: #ffffff;
    padding: 15px;
    border-radius: 12px;
    box-shadow: 0 15px 30px rgba(37, 99, 235, 0.15);
}

table {
    width: 100%;
    border-collapse: collapse;
}

th {
    background: #2563eb;
    color: white;
    padding: 10px;
}

td {
    border: 1px solid #e2e8f0;
    padding: 8px;
}

td input {
    width: 100%;
    padding: 7px;
    border-radius: 4px;
    border: 1px solid #c7d2fe;
    background: #e5e7eb;
    font-weight: 600;
}

.row-btn {
    background: #2563eb;
    color: white;
    border: none;
    padding: 6px 10px;
    border-radius: 4px;
    cursor: pointer;
    font-size: 12px;
}
</style>
</head>

<body>

<%
HttpSession s = request.getSession();
String imagePath = (String) s.getAttribute("imagePath");

List<InvoiceDetailsModel> qcItems =
    (List<InvoiceDetailsModel>) s.getAttribute("qcItems");
%>
<form id="invoiceForm" method="post" action="QCServlet">

		
<div class="header">
    <strong>QC Invoice Entry</strong>
    <a href="logout">
    <button type="button" class="logout">Logout</button>
</a>
    
</div>

<div class="main">

    <div class="top-section">

        <!-- LEFT HEADER (QC MANUAL – BLANK) -->
        <div class="form-box">
            <h3>QC Invoice Details</h3>

            <div class="form-group">
                <label>Vendor Name</label>
                <input type="text" class="freeze-field">
            </div>

            <div class="form-group">
                <label>Invoice Number</label>
                <input type="text" class="freeze-field">
            </div>

            <div class="form-group">
                <label>Invoice Date</label>
                <input type="text" class="freeze-field">
            </div>

            <div class="form-group">
                <label>P.O Number</label>
                <input type="text" class="freeze-field">
            </div>

            <div class="form-group">
                <label>Total</label>
                <input type="text" class="freeze-field">
            </div>
            <div class="footer-actions" style="margin-top:18px; display:flex; gap:10px;">
    
    <button class="row-btn" type="button" onclick="edit(this)">
        Edit
    </button>

    <button class="row-btn" type="button" id="skipBtn" disabled onclick="skip()">
        Skip
    </button>

    <button class="row-btn" type="submit">
        Submit
    </button>

</div>
            
        </div>

        <!-- RIGHT IMAGE -->
        <div class="image-box">
            <%
            if (imagePath != null && !imagePath.isEmpty()) {
            %>
                <img src="<%=request.getContextPath()%>/<%=imagePath%>" class="invoice-img">
            <%
            } else {
            %>
                <h3>No Image Found</h3>
            <%
            }
            %>
        </div>

    </div>

    <!-- ITEMS TABLE -->
    <div class="table-box">
        <table>
            <tr>
                <th>Item No</th>
                <th>Item Name</th>
                <th>Qty</th>
                <th>Price</th>
                <th>CGST</th>
                <th>SGST</th>
                <th>Total</th>
                <th>Action</th>
            </tr>

            <%
            if (qcItems != null && !qcItems.isEmpty()) {
                for (InvoiceDetailsModel item : qcItems) {
            %>
            <tr class="item-row">
                <td><input value="<%=item.getItemNo()%>" disabled></td>
                <td><input value="<%=item.getItemName()%>" disabled></td>
                <td><input value="<%=item.getQuantity()%>" disabled></td>
                <td><input value="<%=item.getPrice()%>" disabled></td>
                <td><input value="<%=item.getCgst()%>" disabled></td>
                <td><input value="<%=item.getSgst()%>" disabled></td>
                <td><input value="<%=item.getItemTotal()%>" disabled></td>
                <td>
                    <button type="button" class="row-btn" onclick="addRow(this)">Add</button>
<button type="button" class="row-btn" onclick="editRow(this)">Edit</button>
<button type="button" class="row-btn" onclick="deleteRow(this)">Delete</button>
                    
                </td>
            </tr>
            <%
                }
            } else {
            %>
            <tr>
                <td colspan="8" style="text-align:center;font-weight:bold;">
                    No item data found
                </td>
            </tr>
            <%
            }
            %>

        </table>
    </div>

</div>

</body>
</html>
