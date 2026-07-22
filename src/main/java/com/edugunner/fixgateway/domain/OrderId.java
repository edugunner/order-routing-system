package com.edugunner.fixgateway.domain;

import lombok.*;

import java.io.Serializable;
import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderId implements Serializable {
    private String clOrdId;
    private String senderCompId;

}
