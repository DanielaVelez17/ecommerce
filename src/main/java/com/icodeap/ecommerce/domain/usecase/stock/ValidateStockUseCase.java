package com.icodeap.ecommerce.domain.usecase.stock;

import com.icodeap.ecommerce.domain.model.product.Product;
import com.icodeap.ecommerce.domain.model.stock.Stock;
import com.icodeap.ecommerce.domain.model.stock.gateway.StockRepository;

import java.util.List;

public class ValidateStockUseCase {
    private final StockRepository stockRepository;

    public ValidateStockUseCase(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    private boolean existsBalance(Product product){
        List<Stock> stockList = stockRepository.getStockByProduct(product);
        return stockList.isEmpty() ? false : true;
    }

    public Stock calculateBalance(Stock stock){
        if (stock.getUnitIn()!=0){
            if (existsBalance(stock.getProduct())){
                List<Stock> stockList = stockRepository.getStockByProduct(stock.getProduct());
                Integer balance = stockList.get(stockList.size() - 1).getBalance();
                stock.setBalance(balance+stock.getUnitIn());
            }else {
                stock.setBalance(stock.getUnitIn());
            }
        }else {
            List<Stock> stockList = stockRepository.getStockByProduct(stock.getProduct());
            Integer balance = stockList.get(stockList.size() - 1).getBalance();
            stock.setBalance(balance-stock.getUnitOut());
        }
        return stock;

    }
}
