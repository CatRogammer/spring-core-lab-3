package org.uca.springcorelab3.config;

public interface DiscountPolicy {
    int apply(int originalPrice);
}