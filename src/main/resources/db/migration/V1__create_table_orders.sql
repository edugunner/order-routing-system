CREATE TABLE orders (
    cl_ord_id VARCHAR(50) NOT NULL,
    sender_comp_id VARCHAR(30) NOT NULL,
    target_comp_id VARCHAR(30) NOT NULL,
    symbol VARCHAR(15) NOT NULL,
    side CHAR(1) NOT NULL,
    quantity INT NOT NULL,
    price DECIMAL(18, 4) NOT NULL,
    ord_type CHAR(1) NOT NULL,
    status VARCHAR(30) NOT NULL,
    rejection_reason VARCHAR(255) DEFAULT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,


    CONSTRAINT pk_orders PRIMARY KEY (cl_ord_id, sender_comp_id)
);

CREATE INDEX idx_orders_status ON orders (status);
CREATE INDEX idx_orders_created ON orders (created_at);
