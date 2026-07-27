package com.icinfo.fastjson.support.spring;

import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.parser.Feature;
import com.icinfo.fastjson.serializer.JSONSerializer;
import com.icinfo.fastjson.serializer.SerializeWriter;
import java.io.InputStream;
import org.springframework.web.socket.sockjs.frame.AbstractSockJsMessageCodec;

/* JADX INFO: loaded from: classes4.dex */
public class FastjsonSockJsMessageCodec extends AbstractSockJsMessageCodec {
    public char[] applyJsonQuoting(String str) {
        SerializeWriter serializeWriter = new SerializeWriter();
        try {
            new JSONSerializer(serializeWriter).write(str);
            return serializeWriter.toCharArrayForSpringWebSocket();
        } finally {
            serializeWriter.close();
        }
    }

    public String[] decode(String str) {
        return (String[]) JSON.parseObject(str, String[].class);
    }

    public String[] decodeInputStream(InputStream inputStream) {
        return (String[]) JSON.parseObject(inputStream, String[].class, new Feature[0]);
    }
}
