package com.hj.test.ibmmq.config;

public class MQConfig {
    public static final String HOST = "172.20.11.126";
    public static final String PORT = "34303";
    public static final String CHANNEL = "AKEIT.PSS_KAC.SA.KE";
    public static final String QUE_MGR = "KAC.SA.KE.TEST";
    public static final String QUE_NAME = "KE.SA.KAC.DOM.LDCS.CHKIN.LQ";
    public static final Integer CCSID = 1208; // IBM MQ에서 CCSID 1208은 UTF-8을 의미
}
