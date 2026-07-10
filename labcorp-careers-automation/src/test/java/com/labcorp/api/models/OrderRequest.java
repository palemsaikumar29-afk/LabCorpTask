package com.labcorp.api.models;

import java.util.List;
import java.util.Map;

public class OrderRequest {
    public String order_id;
    public Map<String, Object> customer;
    public List<Map<String, Object>> items;
    public Map<String, Object> payment;
    public Map<String, Object> shipping;
    public String order_status;
    public String created_at;
}