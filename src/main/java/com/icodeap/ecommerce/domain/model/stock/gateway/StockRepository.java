package com.icodeap.ecommerce.domain.model.stock.gateway;

import com.icodeap.ecommerce.domain.model.product.Product;
import com.icodeap.ecommerce.domain.model.stock.Stock;

import java.util.List;

public interface StockRepository {
    Stock saveStock(Stock stock);
    List<Stock> getStockByProduct(Product product);
}
