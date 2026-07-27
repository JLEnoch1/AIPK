package com.icinfo.fastjson.parser.deserializer;

import com.icinfo.fastjson.JSONException;
import com.icinfo.fastjson.JSONPObject;
import com.icinfo.fastjson.parser.DefaultJSONParser;
import com.icinfo.fastjson.parser.JSONLexerBase;
import defpackage.ko4;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class JSONPDeserializer implements ObjectDeserializer {
    public static final JSONPDeserializer instance = new JSONPDeserializer();

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.icinfo.fastjson.JSONPObject] */
    @Override // com.icinfo.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        int i;
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.getLexer();
        String strScanSymbolUnQuoted = jSONLexerBase.scanSymbolUnQuoted(defaultJSONParser.getSymbolTable());
        jSONLexerBase.nextToken();
        int i2 = jSONLexerBase.token();
        if (i2 == 25) {
            String strScanSymbolUnQuoted2 = jSONLexerBase.scanSymbolUnQuoted(defaultJSONParser.getSymbolTable());
            strScanSymbolUnQuoted = com.bouncycastle.util.a.a(strScanSymbolUnQuoted, ".") + strScanSymbolUnQuoted2;
            jSONLexerBase.nextToken();
            i2 = jSONLexerBase.token();
        }
        ?? r1 = (T) new JSONPObject(strScanSymbolUnQuoted);
        if (i2 != 10) {
            StringBuilder sbA = ko4.a("illegal jsonp : ");
            sbA.append(jSONLexerBase.info());
            throw new JSONException(sbA.toString());
        }
        jSONLexerBase.nextToken();
        while (true) {
            r1.addParameter(defaultJSONParser.parse());
            i = jSONLexerBase.token();
            if (i != 16) {
                break;
            }
            jSONLexerBase.nextToken();
        }
        if (i != 11) {
            StringBuilder sbA2 = ko4.a("illegal jsonp : ");
            sbA2.append(jSONLexerBase.info());
            throw new JSONException(sbA2.toString());
        }
        jSONLexerBase.nextToken();
        if (jSONLexerBase.token() == 24) {
            jSONLexerBase.nextToken();
        }
        return r1;
    }

    @Override // com.icinfo.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 0;
    }
}
