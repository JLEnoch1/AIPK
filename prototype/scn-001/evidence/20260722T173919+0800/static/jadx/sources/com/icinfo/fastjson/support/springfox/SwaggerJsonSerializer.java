package com.icinfo.fastjson.support.springfox;

import com.icinfo.fastjson.serializer.JSONSerializer;
import com.icinfo.fastjson.serializer.ObjectSerializer;
import java.lang.reflect.Type;
import springfox.documentation.spring.web.json.Json;

/* JADX INFO: loaded from: classes4.dex */
public class SwaggerJsonSerializer implements ObjectSerializer {
    public static final SwaggerJsonSerializer instance = new SwaggerJsonSerializer();

    @Override // com.icinfo.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) {
        jSONSerializer.getWriter().write(((Json) obj).value());
    }
}
