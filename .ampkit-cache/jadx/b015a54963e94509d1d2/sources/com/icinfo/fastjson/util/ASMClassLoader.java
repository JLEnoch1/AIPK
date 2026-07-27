package com.icinfo.fastjson.util;

import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONArray;
import com.icinfo.fastjson.JSONAware;
import com.icinfo.fastjson.JSONException;
import com.icinfo.fastjson.JSONObject;
import com.icinfo.fastjson.JSONPath;
import com.icinfo.fastjson.JSONPathException;
import com.icinfo.fastjson.JSONReader;
import com.icinfo.fastjson.JSONStreamAware;
import com.icinfo.fastjson.JSONWriter;
import com.icinfo.fastjson.TypeReference;
import com.icinfo.fastjson.parser.DefaultJSONParser;
import com.icinfo.fastjson.parser.Feature;
import com.icinfo.fastjson.parser.JSONLexer;
import com.icinfo.fastjson.parser.JSONLexerBase;
import com.icinfo.fastjson.parser.JSONReaderScanner;
import com.icinfo.fastjson.parser.JSONScanner;
import com.icinfo.fastjson.parser.JSONToken;
import com.icinfo.fastjson.parser.ParseContext;
import com.icinfo.fastjson.parser.ParserConfig;
import com.icinfo.fastjson.parser.SymbolTable;
import com.icinfo.fastjson.parser.deserializer.AutowiredObjectDeserializer;
import com.icinfo.fastjson.parser.deserializer.DefaultFieldDeserializer;
import com.icinfo.fastjson.parser.deserializer.ExtraProcessable;
import com.icinfo.fastjson.parser.deserializer.ExtraProcessor;
import com.icinfo.fastjson.parser.deserializer.ExtraTypeProvider;
import com.icinfo.fastjson.parser.deserializer.FieldDeserializer;
import com.icinfo.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.icinfo.fastjson.parser.deserializer.ObjectDeserializer;
import com.icinfo.fastjson.serializer.AfterFilter;
import com.icinfo.fastjson.serializer.BeanContext;
import com.icinfo.fastjson.serializer.BeforeFilter;
import com.icinfo.fastjson.serializer.ContextObjectSerializer;
import com.icinfo.fastjson.serializer.ContextValueFilter;
import com.icinfo.fastjson.serializer.JSONSerializer;
import com.icinfo.fastjson.serializer.JavaBeanSerializer;
import com.icinfo.fastjson.serializer.LabelFilter;
import com.icinfo.fastjson.serializer.Labels;
import com.icinfo.fastjson.serializer.NameFilter;
import com.icinfo.fastjson.serializer.ObjectSerializer;
import com.icinfo.fastjson.serializer.PropertyFilter;
import com.icinfo.fastjson.serializer.PropertyPreFilter;
import com.icinfo.fastjson.serializer.SerialContext;
import com.icinfo.fastjson.serializer.SerializeBeanInfo;
import com.icinfo.fastjson.serializer.SerializeConfig;
import com.icinfo.fastjson.serializer.SerializeFilter;
import com.icinfo.fastjson.serializer.SerializeFilterable;
import com.icinfo.fastjson.serializer.SerializeWriter;
import com.icinfo.fastjson.serializer.SerializerFeature;
import com.icinfo.fastjson.serializer.ValueFilter;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ASMClassLoader extends ClassLoader {
    private static Map<String, Class<?>> classMapping = new HashMap();
    private static ProtectionDomain DOMAIN = (ProtectionDomain) AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: com.icinfo.fastjson.util.ASMClassLoader.1
        @Override // java.security.PrivilegedAction
        public Object run() {
            return ASMClassLoader.class.getProtectionDomain();
        }
    });

    static {
        Class<?>[] clsArr = {JSON.class, JSONObject.class, JSONArray.class, JSONPath.class, JSONAware.class, JSONException.class, JSONPathException.class, JSONReader.class, JSONStreamAware.class, JSONWriter.class, TypeReference.class, FieldInfo.class, TypeUtils.class, IOUtils.class, IdentityHashMap.class, ParameterizedTypeImpl.class, JavaBeanInfo.class, ObjectSerializer.class, JavaBeanSerializer.class, SerializeFilterable.class, SerializeBeanInfo.class, JSONSerializer.class, SerializeWriter.class, SerializeFilter.class, Labels.class, LabelFilter.class, ContextValueFilter.class, AfterFilter.class, BeforeFilter.class, NameFilter.class, PropertyFilter.class, PropertyPreFilter.class, ValueFilter.class, SerializerFeature.class, ContextObjectSerializer.class, SerialContext.class, SerializeConfig.class, JavaBeanDeserializer.class, ParserConfig.class, DefaultJSONParser.class, JSONLexer.class, JSONLexerBase.class, ParseContext.class, JSONToken.class, SymbolTable.class, Feature.class, JSONScanner.class, JSONReaderScanner.class, AutowiredObjectDeserializer.class, ObjectDeserializer.class, ExtraProcessor.class, ExtraProcessable.class, ExtraTypeProvider.class, BeanContext.class, FieldDeserializer.class, DefaultFieldDeserializer.class};
        for (int i = 0; i < 56; i++) {
            Class<?> cls = clsArr[i];
            classMapping.put(cls.getName(), cls);
        }
    }

    public ASMClassLoader() {
        super(getParentClassLoader());
    }

    public static ClassLoader getParentClassLoader() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                contextClassLoader.loadClass(JSON.class.getName());
                return contextClassLoader;
            } catch (ClassNotFoundException unused) {
            }
        }
        return JSON.class.getClassLoader();
    }

    public Class<?> defineClassPublic(String str, byte[] bArr, int i, int i2) {
        return defineClass(str, bArr, i, i2, DOMAIN);
    }

    public boolean isExternalClass(Class<?> cls) {
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader == null) {
            return false;
        }
        for (ClassLoader parent = this; parent != null; parent = parent.getParent()) {
            if (parent == classLoader) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        Class<?> cls = classMapping.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            return super.loadClass(str, z);
        } catch (ClassNotFoundException e) {
            throw e;
        }
    }

    public ASMClassLoader(ClassLoader classLoader) {
        super(classLoader);
    }
}
