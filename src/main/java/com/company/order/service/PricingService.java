package com.company.order.service;

import com.company.order.model.Customer;
import com.company.order.model.OrderItem;

import java.util.List;

public interface PricingService {

    double calculateFinalAmount(List<OrderItem> items,
                                Customer customer,
                                boolean festivalOfferEnabled);
}
