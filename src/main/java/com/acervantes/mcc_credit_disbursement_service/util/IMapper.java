package com.acervantes.mcc_credit_disbursement_service.util;

public interface IMapper<T> {

    T getDTO();
    void setData(T t);
}
