package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.adapter;

import com.icodeap.ecommerce.domain.model.product.Product;
import com.icodeap.ecommerce.domain.model.stock.Stock;
import com.icodeap.ecommerce.domain.model.stock.gateway.StockRepository;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.ProductDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.StockDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.repository.IStockRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

//Adaptador
@Repository
public class StockRepositoryAdapter implements StockRepository {
    private final IStockRepository stockRepository;

    public StockRepositoryAdapter(IStockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    @Override
    public Stock saveStock(Stock stock) {
        StockDBO stockDBO = stockRepository.save(StockDBO.fromDomain(stock));
        return stockDBO.toDomain();
    }

    @Override
    public List<Stock> getStockByProduct(Product product) {
        ProductDBO productDBO = ProductDBO.fromDomain(product);
        List<Stock> stocks = new ArrayList<>();
        stockRepository.findByProductDBO(productDBO).forEach(dbo -> stocks.add(dbo.toDomain()));
        return stocks;
    }
}
