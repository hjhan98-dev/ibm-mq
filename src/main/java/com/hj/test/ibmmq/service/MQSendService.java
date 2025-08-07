package com.hj.test.ibmmq.service;

import com.hj.test.ibmmq.config.MQConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.ibm.mq.MQC;
import com.ibm.mq.MQEnvironment;
import com.ibm.mq.MQMessage;
import com.ibm.mq.MQPutMessageOptions;
import com.ibm.mq.MQQueue;
import com.ibm.mq.MQQueueManager;


@Slf4j
@Service
public class MQSendService {
    public boolean sendMessage(String message) {
        boolean isSuccess = false;
        MQQueueManager qMgr = null;
        MQQueue queue = null;

        int openOptions = MQC.MQOO_OUTPUT | MQC.MQGMO_CONVERT;

        try {
            MQEnvironment.hostname = MQConfig.HOST;
            MQEnvironment.channel = MQConfig.CHANNEL;
            MQEnvironment.port = Integer.parseInt(MQConfig.PORT);
            MQEnvironment.CCSID = MQConfig.CCSID;
            MQEnvironment.properties.put(MQC.TRANSPORT_PROPERTY, MQC.TRANSPORT_MQSERIES_BINDINGS); // 로컬 접속 전용
//            MQEnvironment.properties.put(MQC.TRANSPORT_PROPERTY, MQC.TRANSPORT_MQSERIES_CLIENT); // 원격 접속 전용

            qMgr = new MQQueueManager(MQConfig.QUE_MGR);
            queue = qMgr.accessQueue(MQConfig.QUE_NAME, openOptions);

            MQMessage msg = new MQMessage();
            msg.persistence = MQC.MQPER_PERSISTENT;
            msg.format = MQC.MQFMT_STRING; // 포맷설정
            msg.characterSet = MQEnvironment.CCSID;

            MQPutMessageOptions pmo = new MQPutMessageOptions();
            msg.clearMessage();
            try{
                msg.writeString(message);
            } catch (Exception e) {
                log.error("send Error :" + e.getMessage());
            }
            queue.put(msg, pmo);

            isSuccess = true;
        } catch (Exception ex) {
            log.error("Connect Error: " + ex.getMessage());
        } finally {
            try {
                if (queue != null) queue.close();
                if (qMgr != null) qMgr.disconnect();
            } catch (Exception ex) {
                log.error("Close Error : " + ex.getMessage());
            }
        }
        return isSuccess;
    }
}
