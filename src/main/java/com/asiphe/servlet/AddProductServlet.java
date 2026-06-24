package com.asiphe.servlet;

import java.io.IOException;
import java.math.BigDecimal;

import com.asiphe.dao.ProductDAO;
import com.asiphe.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddProductServlet")
public class AddProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private ProductDAO productDAO;

	@Override
	public void init() {
		productDAO = new ProductDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/productform.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		String name = request.getParameter("name");
		String priceStr = request.getParameter("price");
		String quantityStr = request.getParameter("quantity");
		String category = request.getParameter("category");

		request.setAttribute("name", name);
		request.setAttribute("price", priceStr);
		request.setAttribute("quantity", quantityStr);
		request.setAttribute("category", category);

		StringBuilder errors = new StringBuilder();

		if (name == null || name.trim().isEmpty()) {
			errors.append("Product name is required.<br>");
		}

		if (priceStr == null || priceStr.trim().isEmpty()) {
			errors.append("Price is required.<br>");
		}

		if (quantityStr == null || quantityStr.trim().isEmpty()) {
			errors.append("Quantity is required.<br>");
		}

		if (category == null || category.trim().isEmpty()) {
			errors.append("Category is required.<br>");
		}

		BigDecimal price = null;
		Integer quantity = null;

		if (errors.length() == 0) {
			try {
				price = new BigDecimal(priceStr);
				if (price.compareTo(BigDecimal.ZERO) <= 0) {
					errors.append("Price must be greater than 0.<br>");
				}
			} catch (NumberFormatException e) {
				errors.append("Price must be a valid number.<br>");
			}

			try {
				quantity = Integer.parseInt(quantityStr);
				if (quantity < 0) {
					errors.append("Quantity cannot be negative.<br>");
				}
			} catch (NumberFormatException e) {
				errors.append("Quantity must be a valid integer.<br>");
			}
		}

		if (errors.length() > 0) {
			request.setAttribute("error", errors.toString());
			request.getRequestDispatcher("/productform.jsp").forward(request, response);
			return;
		}

		try {
			Product product = new Product(name.trim(), price, quantity, category.trim());
			productDAO.saveProduct(product);

			request.setAttribute("success", "Product added successfully!");
			request.setAttribute("name", "");
			request.setAttribute("price", "");
			request.setAttribute("quantity", "");
			request.setAttribute("category", "");

		} catch (Exception e) {
			request.setAttribute("error", "Database error: " + e.getMessage());
		}

		request.getRequestDispatcher("/productform.jsp").forward(request, response);
	}
}