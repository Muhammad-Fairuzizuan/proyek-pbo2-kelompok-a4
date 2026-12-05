package com.kelompoka4.pbo2.dao;

public class DataAksesException extends RuntimeException {
    public DataAksesException(String pesan) {
        super(pesan);
    }

    public DataAksesException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
}