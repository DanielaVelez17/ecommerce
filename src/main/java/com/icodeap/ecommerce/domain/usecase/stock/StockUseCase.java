package com.icodeap.ecommerce.domain.usecase.stock;

import com.icodeap.ecommerce.domain.model.product.Product;
import com.icodeap.ecommerce.domain.model.stock.Stock;
import com.icodeap.ecommerce.domain.model.stock.gateway.StockRepository;

import java.util.List;

public class StockUseCase {
    private final StockRepository stockRepository;

    public StockUseCase(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public Stock saveStock(Stock stock){
        return stockRepository.saveStock(stock);
    }

    public List<Stock> getStockByProduct(Product product){
        return stockRepository.getStockByProduct(product);
    }
}
