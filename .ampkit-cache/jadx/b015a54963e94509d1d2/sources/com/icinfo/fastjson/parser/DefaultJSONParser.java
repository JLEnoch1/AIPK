package com.icinfo.fastjson.parser;

import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONArray;
import com.icinfo.fastjson.JSONException;
import com.icinfo.fastjson.JSONObject;
import com.icinfo.fastjson.JSONPath;
import com.icinfo.fastjson.JSONPathException;
import com.icinfo.fastjson.a;
import com.icinfo.fastjson.parser.deserializer.ExtraProcessable;
import com.icinfo.fastjson.parser.deserializer.ExtraProcessor;
import com.icinfo.fastjson.parser.deserializer.ExtraTypeProvider;
import com.icinfo.fastjson.parser.deserializer.FieldDeserializer;
import com.icinfo.fastjson.parser.deserializer.FieldTypeResolver;
import com.icinfo.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.icinfo.fastjson.parser.deserializer.MapDeserializer;
import com.icinfo.fastjson.parser.deserializer.ObjectDeserializer;
import com.icinfo.fastjson.parser.deserializer.PropertyProcessable;
import com.icinfo.fastjson.parser.deserializer.ResolveFieldDeserializer;
import com.icinfo.fastjson.serializer.BeanContext;
import com.icinfo.fastjson.serializer.IntegerCodec;
import com.icinfo.fastjson.serializer.LongCodec;
import com.icinfo.fastjson.serializer.StringCodec;
import com.icinfo.fastjson.util.FieldInfo;
import com.icinfo.fastjson.util.TypeUtils;
import defpackage.ko4;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultJSONParser implements Closeable {
    public static final int NONE = 0;
    public static final int NeedToResolve = 1;
    public static final int TypeNameRedirect = 2;
    private static final Set<Class<?>> primitiveClasses;
    private String[] autoTypeAccept;
    private boolean autoTypeEnable;
    public ParserConfig config;
    public ParseContext context;
    private ParseContext[] contextArray;
    private int contextArrayIndex;
    private DateFormat dateFormat;
    private String dateFormatPattern;
    private List<ExtraProcessor> extraProcessors;
    private List<ExtraTypeProvider> extraTypeProviders;
    public FieldTypeResolver fieldTypeResolver;
    public final Object input;
    public transient BeanContext lastBeanContext;
    public final JSONLexer lexer;
    private int objectKeyLevel;
    public int resolveStatus;
    private List<ResolveTask> resolveTaskList;
    public final SymbolTable symbolTable;

    public static class ResolveTask {
        public final ParseContext context;
        public FieldDeserializer fieldDeserializer;
        public ParseContext ownerContext;
        public final String referenceValue;

        public ResolveTask(ParseContext parseContext, String str) {
            this.context = parseContext;
            this.referenceValue = str;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        primitiveClasses = hashSet;
        hashSet.addAll(Arrays.asList(Boolean.TYPE, Byte.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, BigInteger.class, BigDecimal.class, String.class));
    }

    public DefaultJSONParser(String str) {
        this(str, ParserConfig.getGlobalInstance(), JSON.DEFAULT_PARSER_FEATURE);
    }

    private void addContext(ParseContext parseContext) {
        int i = this.contextArrayIndex;
        this.contextArrayIndex = i + 1;
        ParseContext[] parseContextArr = this.contextArray;
        if (parseContextArr == null) {
            this.contextArray = new ParseContext[8];
        } else if (i >= parseContextArr.length) {
            ParseContext[] parseContextArr2 = new ParseContext[(parseContextArr.length * 3) / 2];
            System.arraycopy(parseContextArr, 0, parseContextArr2, 0, parseContextArr.length);
            this.contextArray = parseContextArr2;
        }
        this.contextArray[i] = parseContext;
    }

    public final void accept(int i) {
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == i) {
            jSONLexer.nextToken();
            return;
        }
        StringBuilder sbA = ko4.a("syntax error, expect ");
        sbA.append(JSONToken.name(i));
        sbA.append(", actual ");
        sbA.append(JSONToken.name(jSONLexer.token()));
        throw new JSONException(sbA.toString());
    }

    public void acceptType(String str) {
        JSONLexer jSONLexer = this.lexer;
        jSONLexer.nextTokenWithColon();
        if (jSONLexer.token() != 4) {
            throw new JSONException("type not match error");
        }
        if (!str.equals(jSONLexer.stringVal())) {
            throw new JSONException("type not match error");
        }
        jSONLexer.nextToken();
        if (jSONLexer.token() == 16) {
            jSONLexer.nextToken();
        }
    }

    public void addResolveTask(ResolveTask resolveTask) {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        this.resolveTaskList.add(resolveTask);
    }

    public void checkListResolve(Collection collection) {
        if (this.resolveStatus == 1) {
            if (!(collection instanceof List)) {
                ResolveTask lastResolveTask = getLastResolveTask();
                lastResolveTask.fieldDeserializer = new ResolveFieldDeserializer(collection);
                lastResolveTask.ownerContext = this.context;
                setResolveStatus(0);
                return;
            }
            int size = collection.size() - 1;
            ResolveTask lastResolveTask2 = getLastResolveTask();
            lastResolveTask2.fieldDeserializer = new ResolveFieldDeserializer(this, (List) collection, size);
            lastResolveTask2.ownerContext = this.context;
            setResolveStatus(0);
        }
    }

    public void checkMapResolve(Map map, Object obj) {
        if (this.resolveStatus == 1) {
            ResolveFieldDeserializer resolveFieldDeserializer = new ResolveFieldDeserializer(map, obj);
            ResolveTask lastResolveTask = getLastResolveTask();
            lastResolveTask.fieldDeserializer = resolveFieldDeserializer;
            lastResolveTask.ownerContext = this.context;
            setResolveStatus(0);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JSONLexer jSONLexer = this.lexer;
        try {
            if (jSONLexer.isEnabled(Feature.AutoCloseSource) && jSONLexer.token() != 20) {
                throw new JSONException("not close json text, token : " + JSONToken.name(jSONLexer.token()));
            }
        } finally {
            jSONLexer.close();
        }
    }

    public void config(Feature feature, boolean z) {
        this.lexer.config(feature, z);
    }

    public ParserConfig getConfig() {
        return this.config;
    }

    public ParseContext getContext() {
        return this.context;
    }

    public String getDateFomartPattern() {
        return this.dateFormatPattern;
    }

    public DateFormat getDateFormat() {
        if (this.dateFormat == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.dateFormatPattern, this.lexer.getLocale());
            this.dateFormat = simpleDateFormat;
            simpleDateFormat.setTimeZone(this.lexer.getTimeZone());
        }
        return this.dateFormat;
    }

    public List<ExtraProcessor> getExtraProcessors() {
        if (this.extraProcessors == null) {
            this.extraProcessors = new ArrayList(2);
        }
        return this.extraProcessors;
    }

    public List<ExtraTypeProvider> getExtraTypeProviders() {
        if (this.extraTypeProviders == null) {
            this.extraTypeProviders = new ArrayList(2);
        }
        return this.extraTypeProviders;
    }

    public FieldTypeResolver getFieldTypeResolver() {
        return this.fieldTypeResolver;
    }

    public String getInput() {
        Object obj = this.input;
        return obj instanceof char[] ? new String((char[]) obj) : obj.toString();
    }

    public ResolveTask getLastResolveTask() {
        return this.resolveTaskList.get(r0.size() - 1);
    }

    public JSONLexer getLexer() {
        return this.lexer;
    }

    public Object getObject(String str) {
        for (int i = 0; i < this.contextArrayIndex; i++) {
            if (str.equals(this.contextArray[i].toString())) {
                return this.contextArray[i].object;
            }
        }
        return null;
    }

    public ParseContext getOwnerContext() {
        return this.context.parent;
    }

    public int getResolveStatus() {
        return this.resolveStatus;
    }

    public List<ResolveTask> getResolveTaskList() {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        return this.resolveTaskList;
    }

    public SymbolTable getSymbolTable() {
        return this.symbolTable;
    }

    public void handleResovleTask(Object obj) {
        Object objEval;
        FieldInfo fieldInfo;
        List<ResolveTask> list = this.resolveTaskList;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ResolveTask resolveTask = this.resolveTaskList.get(i);
            String str = resolveTask.referenceValue;
            ParseContext parseContext = resolveTask.ownerContext;
            Object obj2 = parseContext != null ? parseContext.object : null;
            if (str.startsWith("$")) {
                objEval = getObject(str);
                if (objEval == null) {
                    try {
                        JSONPath jSONPathCompile = JSONPath.compile(str);
                        if (jSONPathCompile.isRef()) {
                            objEval = jSONPathCompile.eval(obj);
                        }
                    } catch (JSONPathException unused) {
                    }
                }
            } else {
                objEval = resolveTask.context.object;
            }
            FieldDeserializer fieldDeserializer = resolveTask.fieldDeserializer;
            if (fieldDeserializer != null) {
                if (objEval != null && objEval.getClass() == JSONObject.class && (fieldInfo = fieldDeserializer.fieldInfo) != null && !Map.class.isAssignableFrom(fieldInfo.fieldClass)) {
                    Object obj3 = this.contextArray[0].object;
                    JSONPath jSONPathCompile2 = JSONPath.compile(str);
                    if (jSONPathCompile2.isRef()) {
                        objEval = jSONPathCompile2.eval(obj3);
                    }
                }
                if (fieldDeserializer.getOwnerClass() != null && !fieldDeserializer.getOwnerClass().isInstance(obj2) && resolveTask.ownerContext.parent != null && fieldDeserializer.getOwnerClass().isInstance(resolveTask.ownerContext.parent.object)) {
                    obj2 = resolveTask.ownerContext.parent.object;
                }
                fieldDeserializer.setValue(obj2, objEval);
            }
        }
    }

    public boolean isEnabled(Feature feature) {
        return this.lexer.isEnabled(feature);
    }

    public Object parse() {
        return parse(null);
    }

    public <T> List<T> parseArray(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        parseArray((Class<?>) cls, (Collection) arrayList);
        return arrayList;
    }

    public Object parseArrayWithType(Type type) {
        if (this.lexer.token() == 8) {
            this.lexer.nextToken();
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        if (actualTypeArguments.length != 1) {
            throw new JSONException("not support type " + type);
        }
        Type type2 = actualTypeArguments[0];
        if (type2 instanceof Class) {
            ArrayList arrayList = new ArrayList();
            parseArray((Class<?>) type2, (Collection) arrayList);
            return arrayList;
        }
        if (type2 instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type2;
            Type type3 = wildcardType.getUpperBounds()[0];
            if (!Object.class.equals(type3)) {
                ArrayList arrayList2 = new ArrayList();
                parseArray((Class<?>) type3, (Collection) arrayList2);
                return arrayList2;
            }
            if (wildcardType.getLowerBounds().length == 0) {
                return parse();
            }
            throw new JSONException("not support type : " + type);
        }
        if (type2 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type2;
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length != 1) {
                throw new JSONException("not support : " + typeVariable);
            }
            Type type4 = bounds[0];
            if (type4 instanceof Class) {
                ArrayList arrayList3 = new ArrayList();
                parseArray((Class<?>) type4, (Collection) arrayList3);
                return arrayList3;
            }
        }
        if (type2 instanceof ParameterizedType) {
            ArrayList arrayList4 = new ArrayList();
            parseArray((ParameterizedType) type2, arrayList4);
            return arrayList4;
        }
        throw new JSONException("TODO : " + type);
    }

    public void parseExtra(Object obj, String str) {
        this.lexer.nextTokenWithColon();
        List<ExtraTypeProvider> list = this.extraTypeProviders;
        Type extraType = null;
        if (list != null) {
            Iterator<ExtraTypeProvider> it = list.iterator();
            while (it.hasNext()) {
                extraType = it.next().getExtraType(obj, str);
            }
        }
        Object object = extraType == null ? parse() : parseObject(extraType);
        if (obj instanceof ExtraProcessable) {
            ((ExtraProcessable) obj).processExtra(str, object);
            return;
        }
        List<ExtraProcessor> list2 = this.extraProcessors;
        if (list2 != null) {
            Iterator<ExtraProcessor> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().processExtra(obj, str, object);
            }
        }
        if (this.resolveStatus == 1) {
            this.resolveStatus = 0;
        }
    }

    public Object parseKey() {
        if (this.lexer.token() != 18) {
            return parse(null);
        }
        String strStringVal = this.lexer.stringVal();
        this.lexer.nextToken(16);
        return strStringVal;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x0284, code lost:
    
        r4.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x028f, code lost:
    
        if (r4.token() != 13) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0291, code lost:
    
        r4.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x029c, code lost:
    
        if ((r17.config.getDeserializer(r7) instanceof com.icinfo.fastjson.parser.deserializer.JavaBeanDeserializer) == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x029e, code lost:
    
        r0 = com.icinfo.fastjson.util.TypeUtils.cast((java.lang.Object) r18, (java.lang.Class<java.lang.Object>) r7, r17.config);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02a5, code lost:
    
        r0 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02a6, code lost:
    
        if (r0 != null) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02aa, code lost:
    
        if (r7 != java.lang.Cloneable.class) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02ac, code lost:
    
        r0 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02b8, code lost:
    
        if ("java.util.Collections$EmptyMap".equals(r6) == false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02ba, code lost:
    
        r0 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02c5, code lost:
    
        if ("java.util.Collections$UnmodifiableMap".equals(r6) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02c7, code lost:
    
        r0 = java.util.Collections.unmodifiableMap(new java.util.HashMap());
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02d1, code lost:
    
        r0 = r7.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02d8, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02d9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02e1, code lost:
    
        throw new com.icinfo.fastjson.JSONException("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02e2, code lost:
    
        setResolveStatus(2);
        r3 = r17.context;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02e8, code lost:
    
        if (r3 == null) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02ea, code lost:
    
        if (r19 == null) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02ee, code lost:
    
        if ((r19 instanceof java.lang.Integer) != false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02f4, code lost:
    
        if ((r3.fieldName instanceof java.lang.Integer) != false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02f6, code lost:
    
        popContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02fd, code lost:
    
        if (r18.size() <= 0) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02ff, code lost:
    
        r0 = com.icinfo.fastjson.util.TypeUtils.cast((java.lang.Object) r18, (java.lang.Class<java.lang.Object>) r7, r17.config);
        setResolveStatus(0);
        parseObject(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x030f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0310, code lost:
    
        r0 = r17.config.getDeserializer(r7);
        r3 = r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0320, code lost:
    
        if (com.icinfo.fastjson.parser.deserializer.JavaBeanDeserializer.class.isAssignableFrom(r3) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0324, code lost:
    
        if (r3 == com.icinfo.fastjson.parser.deserializer.JavaBeanDeserializer.class) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0328, code lost:
    
        if (r3 == com.icinfo.fastjson.parser.deserializer.ThrowableDeserializer.class) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x032a, code lost:
    
        setResolveStatus(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0331, code lost:
    
        if ((r0 instanceof com.icinfo.fastjson.parser.deserializer.MapDeserializer) == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0333, code lost:
    
        setResolveStatus(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x033e, code lost:
    
        return r0.deserialze(r17, r7, r19);
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0212 A[Catch: all -> 0x0675, TryCatch #0 {all -> 0x0675, blocks: (B:24:0x006e, B:26:0x0072, B:29:0x007c, B:32:0x008f, B:36:0x00a7, B:115:0x0212, B:116:0x0218, B:118:0x0223, B:120:0x022b, B:124:0x0240, B:126:0x024e, B:141:0x027e, B:142:0x0284, B:144:0x0291, B:145:0x0294, B:147:0x029e, B:152:0x02ac, B:153:0x02b2, B:155:0x02ba, B:156:0x02bf, B:158:0x02c7, B:159:0x02d1, B:163:0x02da, B:164:0x02e1, B:165:0x02e2, B:168:0x02ec, B:170:0x02f0, B:172:0x02f6, B:173:0x02f9, B:175:0x02ff, B:178:0x0310, B:184:0x032a, B:188:0x0337, B:185:0x032f, B:187:0x0333, B:128:0x0255, B:130:0x025b, B:135:0x0268, B:138:0x026e, B:195:0x0349, B:197:0x034f, B:199:0x0357, B:201:0x0361, B:203:0x0372, B:205:0x037d, B:207:0x0385, B:209:0x0389, B:211:0x038f, B:214:0x0394, B:216:0x0398, B:239:0x03f7, B:241:0x03ff, B:244:0x0408, B:245:0x0422, B:218:0x039d, B:220:0x03a5, B:223:0x03ab, B:224:0x03b7, B:227:0x03c0, B:230:0x03c6, B:233:0x03cb, B:234:0x03d7, B:236:0x03e1, B:238:0x03ee, B:246:0x0423, B:247:0x0441, B:250:0x0445, B:252:0x0449, B:254:0x044d, B:257:0x0453, B:261:0x045b, B:267:0x046b, B:269:0x047a, B:271:0x0485, B:272:0x048d, B:273:0x0490, B:285:0x04bc, B:287:0x04c7, B:291:0x04d4, B:294:0x04e4, B:295:0x0504, B:280:0x04a0, B:282:0x04aa, B:284:0x04b9, B:283:0x04af, B:298:0x0509, B:300:0x0513, B:301:0x0516, B:303:0x0521, B:304:0x0525, B:306:0x0530, B:309:0x0537, B:312:0x0540, B:313:0x0545, B:316:0x054a, B:318:0x054f, B:322:0x055a, B:324:0x0562, B:326:0x0575, B:330:0x0590, B:332:0x0598, B:335:0x059e, B:337:0x05a4, B:339:0x05ac, B:342:0x05bd, B:345:0x05c5, B:347:0x05c9, B:348:0x05d0, B:350:0x05d5, B:351:0x05d8, B:353:0x05e0, B:356:0x05ea, B:359:0x05f4, B:360:0x05f9, B:361:0x05fe, B:362:0x0618, B:327:0x057e, B:328:0x0583, B:363:0x0619, B:365:0x062b, B:368:0x0632, B:371:0x0640, B:372:0x0660, B:39:0x00b9, B:40:0x00d7, B:43:0x00dc, B:45:0x00e7, B:47:0x00eb, B:49:0x00ef, B:52:0x00f5, B:59:0x0104, B:61:0x010c, B:64:0x011c, B:65:0x0134, B:66:0x0135, B:67:0x013a, B:78:0x014f, B:79:0x0155, B:81:0x015c, B:83:0x0165, B:90:0x0177, B:93:0x017f, B:94:0x0199, B:88:0x0172, B:82:0x0161, B:95:0x019a, B:96:0x01b4, B:102:0x01be, B:104:0x01c6, B:107:0x01d7, B:108:0x01f7, B:109:0x01f8, B:110:0x01fd, B:111:0x01fe, B:113:0x0208, B:373:0x0661, B:374:0x0668, B:375:0x0669, B:376:0x066e, B:377:0x066f, B:378:0x0674), top: B:382:0x006e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0445 A[Catch: all -> 0x0675, TryCatch #0 {all -> 0x0675, blocks: (B:24:0x006e, B:26:0x0072, B:29:0x007c, B:32:0x008f, B:36:0x00a7, B:115:0x0212, B:116:0x0218, B:118:0x0223, B:120:0x022b, B:124:0x0240, B:126:0x024e, B:141:0x027e, B:142:0x0284, B:144:0x0291, B:145:0x0294, B:147:0x029e, B:152:0x02ac, B:153:0x02b2, B:155:0x02ba, B:156:0x02bf, B:158:0x02c7, B:159:0x02d1, B:163:0x02da, B:164:0x02e1, B:165:0x02e2, B:168:0x02ec, B:170:0x02f0, B:172:0x02f6, B:173:0x02f9, B:175:0x02ff, B:178:0x0310, B:184:0x032a, B:188:0x0337, B:185:0x032f, B:187:0x0333, B:128:0x0255, B:130:0x025b, B:135:0x0268, B:138:0x026e, B:195:0x0349, B:197:0x034f, B:199:0x0357, B:201:0x0361, B:203:0x0372, B:205:0x037d, B:207:0x0385, B:209:0x0389, B:211:0x038f, B:214:0x0394, B:216:0x0398, B:239:0x03f7, B:241:0x03ff, B:244:0x0408, B:245:0x0422, B:218:0x039d, B:220:0x03a5, B:223:0x03ab, B:224:0x03b7, B:227:0x03c0, B:230:0x03c6, B:233:0x03cb, B:234:0x03d7, B:236:0x03e1, B:238:0x03ee, B:246:0x0423, B:247:0x0441, B:250:0x0445, B:252:0x0449, B:254:0x044d, B:257:0x0453, B:261:0x045b, B:267:0x046b, B:269:0x047a, B:271:0x0485, B:272:0x048d, B:273:0x0490, B:285:0x04bc, B:287:0x04c7, B:291:0x04d4, B:294:0x04e4, B:295:0x0504, B:280:0x04a0, B:282:0x04aa, B:284:0x04b9, B:283:0x04af, B:298:0x0509, B:300:0x0513, B:301:0x0516, B:303:0x0521, B:304:0x0525, B:306:0x0530, B:309:0x0537, B:312:0x0540, B:313:0x0545, B:316:0x054a, B:318:0x054f, B:322:0x055a, B:324:0x0562, B:326:0x0575, B:330:0x0590, B:332:0x0598, B:335:0x059e, B:337:0x05a4, B:339:0x05ac, B:342:0x05bd, B:345:0x05c5, B:347:0x05c9, B:348:0x05d0, B:350:0x05d5, B:351:0x05d8, B:353:0x05e0, B:356:0x05ea, B:359:0x05f4, B:360:0x05f9, B:361:0x05fe, B:362:0x0618, B:327:0x057e, B:328:0x0583, B:363:0x0619, B:365:0x062b, B:368:0x0632, B:371:0x0640, B:372:0x0660, B:39:0x00b9, B:40:0x00d7, B:43:0x00dc, B:45:0x00e7, B:47:0x00eb, B:49:0x00ef, B:52:0x00f5, B:59:0x0104, B:61:0x010c, B:64:0x011c, B:65:0x0134, B:66:0x0135, B:67:0x013a, B:78:0x014f, B:79:0x0155, B:81:0x015c, B:83:0x0165, B:90:0x0177, B:93:0x017f, B:94:0x0199, B:88:0x0172, B:82:0x0161, B:95:0x019a, B:96:0x01b4, B:102:0x01be, B:104:0x01c6, B:107:0x01d7, B:108:0x01f7, B:109:0x01f8, B:110:0x01fd, B:111:0x01fe, B:113:0x0208, B:373:0x0661, B:374:0x0668, B:375:0x0669, B:376:0x066e, B:377:0x066f, B:378:0x0674), top: B:382:0x006e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x046b A[Catch: all -> 0x0675, TryCatch #0 {all -> 0x0675, blocks: (B:24:0x006e, B:26:0x0072, B:29:0x007c, B:32:0x008f, B:36:0x00a7, B:115:0x0212, B:116:0x0218, B:118:0x0223, B:120:0x022b, B:124:0x0240, B:126:0x024e, B:141:0x027e, B:142:0x0284, B:144:0x0291, B:145:0x0294, B:147:0x029e, B:152:0x02ac, B:153:0x02b2, B:155:0x02ba, B:156:0x02bf, B:158:0x02c7, B:159:0x02d1, B:163:0x02da, B:164:0x02e1, B:165:0x02e2, B:168:0x02ec, B:170:0x02f0, B:172:0x02f6, B:173:0x02f9, B:175:0x02ff, B:178:0x0310, B:184:0x032a, B:188:0x0337, B:185:0x032f, B:187:0x0333, B:128:0x0255, B:130:0x025b, B:135:0x0268, B:138:0x026e, B:195:0x0349, B:197:0x034f, B:199:0x0357, B:201:0x0361, B:203:0x0372, B:205:0x037d, B:207:0x0385, B:209:0x0389, B:211:0x038f, B:214:0x0394, B:216:0x0398, B:239:0x03f7, B:241:0x03ff, B:244:0x0408, B:245:0x0422, B:218:0x039d, B:220:0x03a5, B:223:0x03ab, B:224:0x03b7, B:227:0x03c0, B:230:0x03c6, B:233:0x03cb, B:234:0x03d7, B:236:0x03e1, B:238:0x03ee, B:246:0x0423, B:247:0x0441, B:250:0x0445, B:252:0x0449, B:254:0x044d, B:257:0x0453, B:261:0x045b, B:267:0x046b, B:269:0x047a, B:271:0x0485, B:272:0x048d, B:273:0x0490, B:285:0x04bc, B:287:0x04c7, B:291:0x04d4, B:294:0x04e4, B:295:0x0504, B:280:0x04a0, B:282:0x04aa, B:284:0x04b9, B:283:0x04af, B:298:0x0509, B:300:0x0513, B:301:0x0516, B:303:0x0521, B:304:0x0525, B:306:0x0530, B:309:0x0537, B:312:0x0540, B:313:0x0545, B:316:0x054a, B:318:0x054f, B:322:0x055a, B:324:0x0562, B:326:0x0575, B:330:0x0590, B:332:0x0598, B:335:0x059e, B:337:0x05a4, B:339:0x05ac, B:342:0x05bd, B:345:0x05c5, B:347:0x05c9, B:348:0x05d0, B:350:0x05d5, B:351:0x05d8, B:353:0x05e0, B:356:0x05ea, B:359:0x05f4, B:360:0x05f9, B:361:0x05fe, B:362:0x0618, B:327:0x057e, B:328:0x0583, B:363:0x0619, B:365:0x062b, B:368:0x0632, B:371:0x0640, B:372:0x0660, B:39:0x00b9, B:40:0x00d7, B:43:0x00dc, B:45:0x00e7, B:47:0x00eb, B:49:0x00ef, B:52:0x00f5, B:59:0x0104, B:61:0x010c, B:64:0x011c, B:65:0x0134, B:66:0x0135, B:67:0x013a, B:78:0x014f, B:79:0x0155, B:81:0x015c, B:83:0x0165, B:90:0x0177, B:93:0x017f, B:94:0x0199, B:88:0x0172, B:82:0x0161, B:95:0x019a, B:96:0x01b4, B:102:0x01be, B:104:0x01c6, B:107:0x01d7, B:108:0x01f7, B:109:0x01f8, B:110:0x01fd, B:111:0x01fe, B:113:0x0208, B:373:0x0661, B:374:0x0668, B:375:0x0669, B:376:0x066e, B:377:0x066f, B:378:0x0674), top: B:382:0x006e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04c7 A[Catch: all -> 0x0675, TryCatch #0 {all -> 0x0675, blocks: (B:24:0x006e, B:26:0x0072, B:29:0x007c, B:32:0x008f, B:36:0x00a7, B:115:0x0212, B:116:0x0218, B:118:0x0223, B:120:0x022b, B:124:0x0240, B:126:0x024e, B:141:0x027e, B:142:0x0284, B:144:0x0291, B:145:0x0294, B:147:0x029e, B:152:0x02ac, B:153:0x02b2, B:155:0x02ba, B:156:0x02bf, B:158:0x02c7, B:159:0x02d1, B:163:0x02da, B:164:0x02e1, B:165:0x02e2, B:168:0x02ec, B:170:0x02f0, B:172:0x02f6, B:173:0x02f9, B:175:0x02ff, B:178:0x0310, B:184:0x032a, B:188:0x0337, B:185:0x032f, B:187:0x0333, B:128:0x0255, B:130:0x025b, B:135:0x0268, B:138:0x026e, B:195:0x0349, B:197:0x034f, B:199:0x0357, B:201:0x0361, B:203:0x0372, B:205:0x037d, B:207:0x0385, B:209:0x0389, B:211:0x038f, B:214:0x0394, B:216:0x0398, B:239:0x03f7, B:241:0x03ff, B:244:0x0408, B:245:0x0422, B:218:0x039d, B:220:0x03a5, B:223:0x03ab, B:224:0x03b7, B:227:0x03c0, B:230:0x03c6, B:233:0x03cb, B:234:0x03d7, B:236:0x03e1, B:238:0x03ee, B:246:0x0423, B:247:0x0441, B:250:0x0445, B:252:0x0449, B:254:0x044d, B:257:0x0453, B:261:0x045b, B:267:0x046b, B:269:0x047a, B:271:0x0485, B:272:0x048d, B:273:0x0490, B:285:0x04bc, B:287:0x04c7, B:291:0x04d4, B:294:0x04e4, B:295:0x0504, B:280:0x04a0, B:282:0x04aa, B:284:0x04b9, B:283:0x04af, B:298:0x0509, B:300:0x0513, B:301:0x0516, B:303:0x0521, B:304:0x0525, B:306:0x0530, B:309:0x0537, B:312:0x0540, B:313:0x0545, B:316:0x054a, B:318:0x054f, B:322:0x055a, B:324:0x0562, B:326:0x0575, B:330:0x0590, B:332:0x0598, B:335:0x059e, B:337:0x05a4, B:339:0x05ac, B:342:0x05bd, B:345:0x05c5, B:347:0x05c9, B:348:0x05d0, B:350:0x05d5, B:351:0x05d8, B:353:0x05e0, B:356:0x05ea, B:359:0x05f4, B:360:0x05f9, B:361:0x05fe, B:362:0x0618, B:327:0x057e, B:328:0x0583, B:363:0x0619, B:365:0x062b, B:368:0x0632, B:371:0x0640, B:372:0x0660, B:39:0x00b9, B:40:0x00d7, B:43:0x00dc, B:45:0x00e7, B:47:0x00eb, B:49:0x00ef, B:52:0x00f5, B:59:0x0104, B:61:0x010c, B:64:0x011c, B:65:0x0134, B:66:0x0135, B:67:0x013a, B:78:0x014f, B:79:0x0155, B:81:0x015c, B:83:0x0165, B:90:0x0177, B:93:0x017f, B:94:0x0199, B:88:0x0172, B:82:0x0161, B:95:0x019a, B:96:0x01b4, B:102:0x01be, B:104:0x01c6, B:107:0x01d7, B:108:0x01f7, B:109:0x01f8, B:110:0x01fd, B:111:0x01fe, B:113:0x0208, B:373:0x0661, B:374:0x0668, B:375:0x0669, B:376:0x066e, B:377:0x066f, B:378:0x0674), top: B:382:0x006e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x05bd A[Catch: all -> 0x0675, TryCatch #0 {all -> 0x0675, blocks: (B:24:0x006e, B:26:0x0072, B:29:0x007c, B:32:0x008f, B:36:0x00a7, B:115:0x0212, B:116:0x0218, B:118:0x0223, B:120:0x022b, B:124:0x0240, B:126:0x024e, B:141:0x027e, B:142:0x0284, B:144:0x0291, B:145:0x0294, B:147:0x029e, B:152:0x02ac, B:153:0x02b2, B:155:0x02ba, B:156:0x02bf, B:158:0x02c7, B:159:0x02d1, B:163:0x02da, B:164:0x02e1, B:165:0x02e2, B:168:0x02ec, B:170:0x02f0, B:172:0x02f6, B:173:0x02f9, B:175:0x02ff, B:178:0x0310, B:184:0x032a, B:188:0x0337, B:185:0x032f, B:187:0x0333, B:128:0x0255, B:130:0x025b, B:135:0x0268, B:138:0x026e, B:195:0x0349, B:197:0x034f, B:199:0x0357, B:201:0x0361, B:203:0x0372, B:205:0x037d, B:207:0x0385, B:209:0x0389, B:211:0x038f, B:214:0x0394, B:216:0x0398, B:239:0x03f7, B:241:0x03ff, B:244:0x0408, B:245:0x0422, B:218:0x039d, B:220:0x03a5, B:223:0x03ab, B:224:0x03b7, B:227:0x03c0, B:230:0x03c6, B:233:0x03cb, B:234:0x03d7, B:236:0x03e1, B:238:0x03ee, B:246:0x0423, B:247:0x0441, B:250:0x0445, B:252:0x0449, B:254:0x044d, B:257:0x0453, B:261:0x045b, B:267:0x046b, B:269:0x047a, B:271:0x0485, B:272:0x048d, B:273:0x0490, B:285:0x04bc, B:287:0x04c7, B:291:0x04d4, B:294:0x04e4, B:295:0x0504, B:280:0x04a0, B:282:0x04aa, B:284:0x04b9, B:283:0x04af, B:298:0x0509, B:300:0x0513, B:301:0x0516, B:303:0x0521, B:304:0x0525, B:306:0x0530, B:309:0x0537, B:312:0x0540, B:313:0x0545, B:316:0x054a, B:318:0x054f, B:322:0x055a, B:324:0x0562, B:326:0x0575, B:330:0x0590, B:332:0x0598, B:335:0x059e, B:337:0x05a4, B:339:0x05ac, B:342:0x05bd, B:345:0x05c5, B:347:0x05c9, B:348:0x05d0, B:350:0x05d5, B:351:0x05d8, B:353:0x05e0, B:356:0x05ea, B:359:0x05f4, B:360:0x05f9, B:361:0x05fe, B:362:0x0618, B:327:0x057e, B:328:0x0583, B:363:0x0619, B:365:0x062b, B:368:0x0632, B:371:0x0640, B:372:0x0660, B:39:0x00b9, B:40:0x00d7, B:43:0x00dc, B:45:0x00e7, B:47:0x00eb, B:49:0x00ef, B:52:0x00f5, B:59:0x0104, B:61:0x010c, B:64:0x011c, B:65:0x0134, B:66:0x0135, B:67:0x013a, B:78:0x014f, B:79:0x0155, B:81:0x015c, B:83:0x0165, B:90:0x0177, B:93:0x017f, B:94:0x0199, B:88:0x0172, B:82:0x0161, B:95:0x019a, B:96:0x01b4, B:102:0x01be, B:104:0x01c6, B:107:0x01d7, B:108:0x01f7, B:109:0x01f8, B:110:0x01fd, B:111:0x01fe, B:113:0x0208, B:373:0x0661, B:374:0x0668, B:375:0x0669, B:376:0x066e, B:377:0x066f, B:378:0x0674), top: B:382:0x006e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x05c9 A[Catch: all -> 0x0675, TryCatch #0 {all -> 0x0675, blocks: (B:24:0x006e, B:26:0x0072, B:29:0x007c, B:32:0x008f, B:36:0x00a7, B:115:0x0212, B:116:0x0218, B:118:0x0223, B:120:0x022b, B:124:0x0240, B:126:0x024e, B:141:0x027e, B:142:0x0284, B:144:0x0291, B:145:0x0294, B:147:0x029e, B:152:0x02ac, B:153:0x02b2, B:155:0x02ba, B:156:0x02bf, B:158:0x02c7, B:159:0x02d1, B:163:0x02da, B:164:0x02e1, B:165:0x02e2, B:168:0x02ec, B:170:0x02f0, B:172:0x02f6, B:173:0x02f9, B:175:0x02ff, B:178:0x0310, B:184:0x032a, B:188:0x0337, B:185:0x032f, B:187:0x0333, B:128:0x0255, B:130:0x025b, B:135:0x0268, B:138:0x026e, B:195:0x0349, B:197:0x034f, B:199:0x0357, B:201:0x0361, B:203:0x0372, B:205:0x037d, B:207:0x0385, B:209:0x0389, B:211:0x038f, B:214:0x0394, B:216:0x0398, B:239:0x03f7, B:241:0x03ff, B:244:0x0408, B:245:0x0422, B:218:0x039d, B:220:0x03a5, B:223:0x03ab, B:224:0x03b7, B:227:0x03c0, B:230:0x03c6, B:233:0x03cb, B:234:0x03d7, B:236:0x03e1, B:238:0x03ee, B:246:0x0423, B:247:0x0441, B:250:0x0445, B:252:0x0449, B:254:0x044d, B:257:0x0453, B:261:0x045b, B:267:0x046b, B:269:0x047a, B:271:0x0485, B:272:0x048d, B:273:0x0490, B:285:0x04bc, B:287:0x04c7, B:291:0x04d4, B:294:0x04e4, B:295:0x0504, B:280:0x04a0, B:282:0x04aa, B:284:0x04b9, B:283:0x04af, B:298:0x0509, B:300:0x0513, B:301:0x0516, B:303:0x0521, B:304:0x0525, B:306:0x0530, B:309:0x0537, B:312:0x0540, B:313:0x0545, B:316:0x054a, B:318:0x054f, B:322:0x055a, B:324:0x0562, B:326:0x0575, B:330:0x0590, B:332:0x0598, B:335:0x059e, B:337:0x05a4, B:339:0x05ac, B:342:0x05bd, B:345:0x05c5, B:347:0x05c9, B:348:0x05d0, B:350:0x05d5, B:351:0x05d8, B:353:0x05e0, B:356:0x05ea, B:359:0x05f4, B:360:0x05f9, B:361:0x05fe, B:362:0x0618, B:327:0x057e, B:328:0x0583, B:363:0x0619, B:365:0x062b, B:368:0x0632, B:371:0x0640, B:372:0x0660, B:39:0x00b9, B:40:0x00d7, B:43:0x00dc, B:45:0x00e7, B:47:0x00eb, B:49:0x00ef, B:52:0x00f5, B:59:0x0104, B:61:0x010c, B:64:0x011c, B:65:0x0134, B:66:0x0135, B:67:0x013a, B:78:0x014f, B:79:0x0155, B:81:0x015c, B:83:0x0165, B:90:0x0177, B:93:0x017f, B:94:0x0199, B:88:0x0172, B:82:0x0161, B:95:0x019a, B:96:0x01b4, B:102:0x01be, B:104:0x01c6, B:107:0x01d7, B:108:0x01f7, B:109:0x01f8, B:110:0x01fd, B:111:0x01fe, B:113:0x0208, B:373:0x0661, B:374:0x0668, B:375:0x0669, B:376:0x066e, B:377:0x066f, B:378:0x0674), top: B:382:0x006e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x05d5 A[Catch: all -> 0x0675, TryCatch #0 {all -> 0x0675, blocks: (B:24:0x006e, B:26:0x0072, B:29:0x007c, B:32:0x008f, B:36:0x00a7, B:115:0x0212, B:116:0x0218, B:118:0x0223, B:120:0x022b, B:124:0x0240, B:126:0x024e, B:141:0x027e, B:142:0x0284, B:144:0x0291, B:145:0x0294, B:147:0x029e, B:152:0x02ac, B:153:0x02b2, B:155:0x02ba, B:156:0x02bf, B:158:0x02c7, B:159:0x02d1, B:163:0x02da, B:164:0x02e1, B:165:0x02e2, B:168:0x02ec, B:170:0x02f0, B:172:0x02f6, B:173:0x02f9, B:175:0x02ff, B:178:0x0310, B:184:0x032a, B:188:0x0337, B:185:0x032f, B:187:0x0333, B:128:0x0255, B:130:0x025b, B:135:0x0268, B:138:0x026e, B:195:0x0349, B:197:0x034f, B:199:0x0357, B:201:0x0361, B:203:0x0372, B:205:0x037d, B:207:0x0385, B:209:0x0389, B:211:0x038f, B:214:0x0394, B:216:0x0398, B:239:0x03f7, B:241:0x03ff, B:244:0x0408, B:245:0x0422, B:218:0x039d, B:220:0x03a5, B:223:0x03ab, B:224:0x03b7, B:227:0x03c0, B:230:0x03c6, B:233:0x03cb, B:234:0x03d7, B:236:0x03e1, B:238:0x03ee, B:246:0x0423, B:247:0x0441, B:250:0x0445, B:252:0x0449, B:254:0x044d, B:257:0x0453, B:261:0x045b, B:267:0x046b, B:269:0x047a, B:271:0x0485, B:272:0x048d, B:273:0x0490, B:285:0x04bc, B:287:0x04c7, B:291:0x04d4, B:294:0x04e4, B:295:0x0504, B:280:0x04a0, B:282:0x04aa, B:284:0x04b9, B:283:0x04af, B:298:0x0509, B:300:0x0513, B:301:0x0516, B:303:0x0521, B:304:0x0525, B:306:0x0530, B:309:0x0537, B:312:0x0540, B:313:0x0545, B:316:0x054a, B:318:0x054f, B:322:0x055a, B:324:0x0562, B:326:0x0575, B:330:0x0590, B:332:0x0598, B:335:0x059e, B:337:0x05a4, B:339:0x05ac, B:342:0x05bd, B:345:0x05c5, B:347:0x05c9, B:348:0x05d0, B:350:0x05d5, B:351:0x05d8, B:353:0x05e0, B:356:0x05ea, B:359:0x05f4, B:360:0x05f9, B:361:0x05fe, B:362:0x0618, B:327:0x057e, B:328:0x0583, B:363:0x0619, B:365:0x062b, B:368:0x0632, B:371:0x0640, B:372:0x0660, B:39:0x00b9, B:40:0x00d7, B:43:0x00dc, B:45:0x00e7, B:47:0x00eb, B:49:0x00ef, B:52:0x00f5, B:59:0x0104, B:61:0x010c, B:64:0x011c, B:65:0x0134, B:66:0x0135, B:67:0x013a, B:78:0x014f, B:79:0x0155, B:81:0x015c, B:83:0x0165, B:90:0x0177, B:93:0x017f, B:94:0x0199, B:88:0x0172, B:82:0x0161, B:95:0x019a, B:96:0x01b4, B:102:0x01be, B:104:0x01c6, B:107:0x01d7, B:108:0x01f7, B:109:0x01f8, B:110:0x01fd, B:111:0x01fe, B:113:0x0208, B:373:0x0661, B:374:0x0668, B:375:0x0669, B:376:0x066e, B:377:0x066f, B:378:0x0674), top: B:382:0x006e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x05ea A[Catch: all -> 0x0675, TRY_ENTER, TryCatch #0 {all -> 0x0675, blocks: (B:24:0x006e, B:26:0x0072, B:29:0x007c, B:32:0x008f, B:36:0x00a7, B:115:0x0212, B:116:0x0218, B:118:0x0223, B:120:0x022b, B:124:0x0240, B:126:0x024e, B:141:0x027e, B:142:0x0284, B:144:0x0291, B:145:0x0294, B:147:0x029e, B:152:0x02ac, B:153:0x02b2, B:155:0x02ba, B:156:0x02bf, B:158:0x02c7, B:159:0x02d1, B:163:0x02da, B:164:0x02e1, B:165:0x02e2, B:168:0x02ec, B:170:0x02f0, B:172:0x02f6, B:173:0x02f9, B:175:0x02ff, B:178:0x0310, B:184:0x032a, B:188:0x0337, B:185:0x032f, B:187:0x0333, B:128:0x0255, B:130:0x025b, B:135:0x0268, B:138:0x026e, B:195:0x0349, B:197:0x034f, B:199:0x0357, B:201:0x0361, B:203:0x0372, B:205:0x037d, B:207:0x0385, B:209:0x0389, B:211:0x038f, B:214:0x0394, B:216:0x0398, B:239:0x03f7, B:241:0x03ff, B:244:0x0408, B:245:0x0422, B:218:0x039d, B:220:0x03a5, B:223:0x03ab, B:224:0x03b7, B:227:0x03c0, B:230:0x03c6, B:233:0x03cb, B:234:0x03d7, B:236:0x03e1, B:238:0x03ee, B:246:0x0423, B:247:0x0441, B:250:0x0445, B:252:0x0449, B:254:0x044d, B:257:0x0453, B:261:0x045b, B:267:0x046b, B:269:0x047a, B:271:0x0485, B:272:0x048d, B:273:0x0490, B:285:0x04bc, B:287:0x04c7, B:291:0x04d4, B:294:0x04e4, B:295:0x0504, B:280:0x04a0, B:282:0x04aa, B:284:0x04b9, B:283:0x04af, B:298:0x0509, B:300:0x0513, B:301:0x0516, B:303:0x0521, B:304:0x0525, B:306:0x0530, B:309:0x0537, B:312:0x0540, B:313:0x0545, B:316:0x054a, B:318:0x054f, B:322:0x055a, B:324:0x0562, B:326:0x0575, B:330:0x0590, B:332:0x0598, B:335:0x059e, B:337:0x05a4, B:339:0x05ac, B:342:0x05bd, B:345:0x05c5, B:347:0x05c9, B:348:0x05d0, B:350:0x05d5, B:351:0x05d8, B:353:0x05e0, B:356:0x05ea, B:359:0x05f4, B:360:0x05f9, B:361:0x05fe, B:362:0x0618, B:327:0x057e, B:328:0x0583, B:363:0x0619, B:365:0x062b, B:368:0x0632, B:371:0x0640, B:372:0x0660, B:39:0x00b9, B:40:0x00d7, B:43:0x00dc, B:45:0x00e7, B:47:0x00eb, B:49:0x00ef, B:52:0x00f5, B:59:0x0104, B:61:0x010c, B:64:0x011c, B:65:0x0134, B:66:0x0135, B:67:0x013a, B:78:0x014f, B:79:0x0155, B:81:0x015c, B:83:0x0165, B:90:0x0177, B:93:0x017f, B:94:0x0199, B:88:0x0172, B:82:0x0161, B:95:0x019a, B:96:0x01b4, B:102:0x01be, B:104:0x01c6, B:107:0x01d7, B:108:0x01f7, B:109:0x01f8, B:110:0x01fd, B:111:0x01fe, B:113:0x0208, B:373:0x0661, B:374:0x0668, B:375:0x0669, B:376:0x066e, B:377:0x066f, B:378:0x0674), top: B:382:0x006e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x04d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x05e0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object parseObject(Map map, Object obj) {
        Object objScanSymbolUnQuoted;
        boolean z;
        char current;
        Map jSONObject;
        boolean z2;
        Object object;
        Object obj2;
        char current2;
        Object objFluentPut;
        Object obj3;
        Object obj4;
        Class<?> clsCheckAutoType;
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == 8) {
            jSONLexer.nextToken();
            return null;
        }
        if (jSONLexer.token() == 13) {
            jSONLexer.nextToken();
            return map;
        }
        if (jSONLexer.token() == 4 && jSONLexer.stringVal().length() == 0) {
            jSONLexer.nextToken();
            return map;
        }
        if (jSONLexer.token() != 12 && jSONLexer.token() != 16) {
            StringBuilder sbA = ko4.a("syntax error, expect {, actual ");
            sbA.append(jSONLexer.tokenName());
            sbA.append(", ");
            sbA.append(jSONLexer.info());
            throw new JSONException(sbA.toString());
        }
        ParseContext parseContext = this.context;
        try {
            boolean z3 = map instanceof JSONObject;
            Map innerMap = z3 ? ((JSONObject) map).getInnerMap() : map;
            boolean z4 = false;
            while (true) {
                jSONLexer.skipWhitespace();
                char current3 = jSONLexer.getCurrent();
                if (jSONLexer.isEnabled(Feature.AllowArbitraryCommas)) {
                    while (current3 == ',') {
                        jSONLexer.next();
                        jSONLexer.skipWhitespace();
                        current3 = jSONLexer.getCurrent();
                    }
                }
                boolean z5 = true;
                if (current3 == '\"') {
                    objScanSymbolUnQuoted = jSONLexer.scanSymbol(this.symbolTable, '\"');
                    jSONLexer.skipWhitespace();
                    if (jSONLexer.getCurrent() != ':') {
                        throw new JSONException("expect ':' at " + jSONLexer.pos() + ", name " + objScanSymbolUnQuoted);
                    }
                } else {
                    if (current3 == '}') {
                        jSONLexer.next();
                        jSONLexer.resetStringPosition();
                        jSONLexer.nextToken();
                        if (!z4) {
                            ParseContext parseContext2 = this.context;
                            if (parseContext2 != null && obj == parseContext2.fieldName && map == parseContext2.object) {
                                parseContext = parseContext2;
                            } else {
                                ParseContext context = setContext(map, obj);
                                if (parseContext == null) {
                                    parseContext = context;
                                }
                            }
                        }
                        return map;
                    }
                    if (current3 == '\'') {
                        if (!jSONLexer.isEnabled(Feature.AllowSingleQuotes)) {
                            throw new JSONException("syntax error");
                        }
                        objScanSymbolUnQuoted = jSONLexer.scanSymbol(this.symbolTable, '\'');
                        jSONLexer.skipWhitespace();
                        if (jSONLexer.getCurrent() != ':') {
                            throw new JSONException("expect ':' at " + jSONLexer.pos());
                        }
                    } else {
                        if (current3 == 26) {
                            throw new JSONException("syntax error");
                        }
                        if (current3 == ',') {
                            throw new JSONException("syntax error");
                        }
                        if ((current3 < '0' || current3 > '9') && current3 != '-') {
                            if (current3 != '{' && current3 != '[') {
                                if (!jSONLexer.isEnabled(Feature.AllowUnQuotedFieldNames)) {
                                    throw new JSONException("syntax error");
                                }
                                objScanSymbolUnQuoted = jSONLexer.scanSymbolUnQuoted(this.symbolTable);
                                jSONLexer.skipWhitespace();
                                char current4 = jSONLexer.getCurrent();
                                if (current4 != ':') {
                                    throw new JSONException("expect ':' at " + jSONLexer.pos() + ", actual " + current4);
                                }
                            }
                            int i = this.objectKeyLevel;
                            this.objectKeyLevel = i + 1;
                            if (i > 512) {
                                throw new JSONException("object key level > 512");
                            }
                            jSONLexer.nextToken();
                            objScanSymbolUnQuoted = parse();
                            z = true;
                            if (!z) {
                                jSONLexer.next();
                                jSONLexer.skipWhitespace();
                            }
                            current = jSONLexer.getCurrent();
                            jSONLexer.resetStringPosition();
                            if (objScanSymbolUnQuoted != JSON.DEFAULT_TYPE_KEY && !jSONLexer.isEnabled(Feature.DisableSpecialKeyDetect)) {
                                String strScanSymbol = jSONLexer.scanSymbol(this.symbolTable, '\"');
                                if (!jSONLexer.isEnabled(Feature.IgnoreAutoType)) {
                                    if (map == null || !map.getClass().getName().equals(strScanSymbol)) {
                                        for (int i2 = 0; i2 < strScanSymbol.length(); i2++) {
                                            char cCharAt = strScanSymbol.charAt(i2);
                                            if (cCharAt >= '0' && cCharAt <= '9') {
                                            }
                                            z5 = false;
                                        }
                                        if (z5) {
                                            obj4 = null;
                                            clsCheckAutoType = null;
                                        } else {
                                            obj4 = null;
                                            clsCheckAutoType = this.config.checkAutoType(strScanSymbol, null, jSONLexer.getFeatures());
                                        }
                                    } else {
                                        clsCheckAutoType = map.getClass();
                                        obj4 = null;
                                    }
                                    if (clsCheckAutoType != null) {
                                        break;
                                    }
                                    innerMap.put(JSON.DEFAULT_TYPE_KEY, strScanSymbol);
                                }
                            } else if (objScanSymbolUnQuoted == "$ref" || parseContext == null || (!(map == null || map.size() == 0) || jSONLexer.isEnabled(Feature.DisableSpecialKeyDetect))) {
                                if (!z4) {
                                    ParseContext parseContext3 = this.context;
                                    if (parseContext3 != null && obj == parseContext3.fieldName && map == parseContext3.object) {
                                        parseContext = parseContext3;
                                    } else {
                                        ParseContext context2 = setContext(map, obj);
                                        if (parseContext == null) {
                                            parseContext = context2;
                                        }
                                        z4 = true;
                                    }
                                }
                                if (map.getClass() == JSONObject.class && objScanSymbolUnQuoted == null) {
                                    objScanSymbolUnQuoted = "null";
                                }
                                if (current != '\"') {
                                    jSONLexer.scanString();
                                    String strStringVal = jSONLexer.stringVal();
                                    Object obj5 = strStringVal;
                                    if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                                        JSONScanner jSONScanner = new JSONScanner(strStringVal);
                                        Object time = strStringVal;
                                        if (jSONScanner.scanISO8601DateIfMatch()) {
                                            time = jSONScanner.getCalendar().getTime();
                                        }
                                        jSONScanner.close();
                                        obj5 = time;
                                    }
                                    innerMap.put(objScanSymbolUnQuoted, obj5);
                                    obj2 = obj5;
                                } else if ((current >= '0' && current <= '9') || current == '-') {
                                    jSONLexer.scanNumber();
                                    Number numberIntegerValue = jSONLexer.token() == 2 ? jSONLexer.integerValue() : jSONLexer.decimalValue(jSONLexer.isEnabled(Feature.UseBigDecimal));
                                    innerMap.put(objScanSymbolUnQuoted, numberIntegerValue);
                                    obj2 = numberIntegerValue;
                                } else if (current == '[') {
                                    jSONLexer.nextToken();
                                    JSONArray jSONArray = new JSONArray();
                                    if (obj == null) {
                                        setContext(parseContext);
                                    }
                                    parseArray(jSONArray, objScanSymbolUnQuoted);
                                    JSONArray array = jSONArray;
                                    if (jSONLexer.isEnabled(Feature.UseObjectArray)) {
                                        array = jSONArray.toArray();
                                    }
                                    innerMap.put(objScanSymbolUnQuoted, array);
                                    if (jSONLexer.token() == 13) {
                                        jSONLexer.nextToken();
                                        return map;
                                    }
                                    if (jSONLexer.token() != 16) {
                                        throw new JSONException("syntax error");
                                    }
                                } else if (current == '{') {
                                    jSONLexer.nextToken();
                                    boolean z6 = obj != null && obj.getClass() == Integer.class;
                                    if (jSONLexer.isEnabled(Feature.CustomMapDeserializer)) {
                                        MapDeserializer mapDeserializer = (MapDeserializer) this.config.getDeserializer(Map.class);
                                        jSONObject = (jSONLexer.getFeatures() & Feature.OrderedField.mask) != 0 ? mapDeserializer.createMap(Map.class, jSONLexer.getFeatures()) : mapDeserializer.createMap(Map.class);
                                    } else {
                                        jSONObject = new JSONObject(jSONLexer.isEnabled(Feature.OrderedField));
                                    }
                                    ParseContext context3 = !z6 ? setContext(this.context, jSONObject, objScanSymbolUnQuoted) : null;
                                    if (this.fieldTypeResolver == null) {
                                        z2 = false;
                                        object = null;
                                        if (!z2) {
                                            object = parseObject(jSONObject, objScanSymbolUnQuoted);
                                        }
                                        if (context3 != null && jSONObject != object) {
                                            context3.object = map;
                                        }
                                        if (objScanSymbolUnQuoted != null) {
                                            checkMapResolve(map, objScanSymbolUnQuoted.toString());
                                        }
                                        innerMap.put(objScanSymbolUnQuoted, object);
                                        if (z6) {
                                            setContext(object, objScanSymbolUnQuoted);
                                        }
                                        if (jSONLexer.token() != 13) {
                                            jSONLexer.nextToken();
                                            setContext(parseContext);
                                            return map;
                                        }
                                        if (jSONLexer.token() != 16) {
                                            throw new JSONException("syntax error, " + jSONLexer.tokenName());
                                        }
                                        if (z6) {
                                            popContext();
                                        } else {
                                            setContext(parseContext);
                                        }
                                    } else {
                                        Type typeResolve = this.fieldTypeResolver.resolve(map, objScanSymbolUnQuoted != null ? objScanSymbolUnQuoted.toString() : null);
                                        if (typeResolve != null) {
                                            object = this.config.getDeserializer(typeResolve).deserialze(this, typeResolve, objScanSymbolUnQuoted);
                                            z2 = true;
                                        }
                                        if (!z2) {
                                        }
                                        if (context3 != null) {
                                            context3.object = map;
                                        }
                                        if (objScanSymbolUnQuoted != null) {
                                        }
                                        innerMap.put(objScanSymbolUnQuoted, object);
                                        if (z6) {
                                        }
                                        if (jSONLexer.token() != 13) {
                                        }
                                    }
                                } else {
                                    jSONLexer.nextToken();
                                    innerMap.put(objScanSymbolUnQuoted, parse());
                                    if (jSONLexer.token() == 13) {
                                        jSONLexer.nextToken();
                                        return map;
                                    }
                                    if (jSONLexer.token() != 16) {
                                        throw new JSONException("syntax error, position at " + jSONLexer.pos() + ", name " + objScanSymbolUnQuoted);
                                    }
                                }
                                jSONLexer.skipWhitespace();
                                current2 = jSONLexer.getCurrent();
                                if (current2 == ',') {
                                    if (current2 == '}') {
                                        jSONLexer.next();
                                        jSONLexer.resetStringPosition();
                                        jSONLexer.nextToken();
                                        setContext(obj2, objScanSymbolUnQuoted);
                                        return map;
                                    }
                                    throw new JSONException("syntax error, position at " + jSONLexer.pos() + ", name " + objScanSymbolUnQuoted);
                                }
                                jSONLexer.next();
                            } else {
                                jSONLexer.nextToken(4);
                                if (jSONLexer.token() != 4) {
                                    throw new JSONException("illegal ref, " + JSONToken.name(jSONLexer.token()));
                                }
                                String strStringVal2 = jSONLexer.stringVal();
                                jSONLexer.nextToken(13);
                                if (jSONLexer.token() != 16) {
                                    if ("@".equals(strStringVal2)) {
                                        ParseContext parseContext4 = this.context;
                                        if (parseContext4 != null) {
                                            obj3 = parseContext4.object;
                                            if ((obj3 instanceof Object[]) || (obj3 instanceof Collection)) {
                                                objFluentPut = obj3;
                                            } else {
                                                ParseContext parseContext5 = parseContext4.parent;
                                                objFluentPut = parseContext5 != null ? parseContext5.object : null;
                                            }
                                        }
                                    } else if ("..".equals(strStringVal2)) {
                                        Object obj6 = parseContext.object;
                                        if (obj6 != null) {
                                            objFluentPut = obj6;
                                        } else {
                                            addResolveTask(new ResolveTask(parseContext, strStringVal2));
                                            setResolveStatus(1);
                                        }
                                    } else if ("$".equals(strStringVal2)) {
                                        ParseContext parseContext6 = parseContext;
                                        while (true) {
                                            ParseContext parseContext7 = parseContext6.parent;
                                            if (parseContext7 == null) {
                                                break;
                                            }
                                            parseContext6 = parseContext7;
                                        }
                                        obj3 = parseContext6.object;
                                        if (obj3 != null) {
                                            objFluentPut = obj3;
                                        } else {
                                            addResolveTask(new ResolveTask(parseContext6, strStringVal2));
                                            setResolveStatus(1);
                                        }
                                    } else if (JSONPath.compile(strStringVal2).isRef()) {
                                        addResolveTask(new ResolveTask(parseContext, strStringVal2));
                                        setResolveStatus(1);
                                    } else {
                                        objFluentPut = new JSONObject().fluentPut("$ref", strStringVal2);
                                    }
                                    if (jSONLexer.token() == 13) {
                                        jSONLexer.nextToken(16);
                                        return objFluentPut;
                                    }
                                    throw new JSONException("syntax error, " + jSONLexer.info());
                                }
                                innerMap.put(objScanSymbolUnQuoted, strStringVal2);
                            }
                        } else {
                            jSONLexer.resetStringPosition();
                            jSONLexer.scanNumber();
                            try {
                                Object objIntegerValue = jSONLexer.token() == 2 ? jSONLexer.integerValue() : jSONLexer.decimalValue(true);
                                if (jSONLexer.isEnabled(Feature.NonStringKeyAsString) || z3) {
                                    objIntegerValue = objIntegerValue.toString();
                                }
                                objScanSymbolUnQuoted = objIntegerValue;
                                if (jSONLexer.getCurrent() != ':') {
                                    throw new JSONException("parse number key error" + jSONLexer.info());
                                }
                            } catch (NumberFormatException unused) {
                                throw new JSONException("parse number key error" + jSONLexer.info());
                            }
                        }
                    }
                }
                z = false;
                if (!z) {
                }
                current = jSONLexer.getCurrent();
                jSONLexer.resetStringPosition();
                if (objScanSymbolUnQuoted != JSON.DEFAULT_TYPE_KEY) {
                    if (objScanSymbolUnQuoted == "$ref") {
                    }
                    if (!z4) {
                    }
                    if (map.getClass() == JSONObject.class) {
                        objScanSymbolUnQuoted = "null";
                    }
                    if (current != '\"') {
                    }
                    jSONLexer.skipWhitespace();
                    current2 = jSONLexer.getCurrent();
                    if (current2 == ',') {
                    }
                }
            }
        } finally {
            setContext(parseContext);
        }
    }

    public void popContext() {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return;
        }
        this.context = this.context.parent;
        int i = this.contextArrayIndex;
        if (i <= 0) {
            return;
        }
        int i2 = i - 1;
        this.contextArrayIndex = i2;
        this.contextArray[i2] = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object resolveReference(String str) {
        if (this.contextArray == null) {
            return null;
        }
        int i = 0;
        while (true) {
            ParseContext[] parseContextArr = this.contextArray;
            if (i >= parseContextArr.length || i >= this.contextArrayIndex) {
                break;
            }
            ParseContext parseContext = parseContextArr[i];
            if (parseContext.toString().equals(str)) {
                return parseContext.object;
            }
            i++;
        }
    }

    public void setConfig(ParserConfig parserConfig) {
        this.config = parserConfig;
    }

    public void setContext(ParseContext parseContext) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return;
        }
        this.context = parseContext;
    }

    public void setDateFomrat(DateFormat dateFormat) {
        setDateFormat(dateFormat);
    }

    public void setDateFormat(String str) {
        this.dateFormatPattern = str;
        this.dateFormat = null;
    }

    public void setFieldTypeResolver(FieldTypeResolver fieldTypeResolver) {
        this.fieldTypeResolver = fieldTypeResolver;
    }

    public void setResolveStatus(int i) {
        this.resolveStatus = i;
    }

    public void throwException(int i) {
        StringBuilder sbA = ko4.a("syntax error, expect ");
        sbA.append(JSONToken.name(i));
        sbA.append(", actual ");
        sbA.append(JSONToken.name(this.lexer.token()));
        throw new JSONException(sbA.toString());
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig) {
        this(str, new JSONScanner(str, JSON.DEFAULT_PARSER_FEATURE), parserConfig);
    }

    public Object parse(Object obj) {
        JSONLexer jSONLexer = this.lexer;
        int i = jSONLexer.token();
        if (i == 2) {
            Number numberIntegerValue = jSONLexer.integerValue();
            jSONLexer.nextToken();
            return numberIntegerValue;
        }
        if (i == 3) {
            Number numberDecimalValue = jSONLexer.decimalValue(jSONLexer.isEnabled(Feature.UseBigDecimal));
            jSONLexer.nextToken();
            return numberDecimalValue;
        }
        if (i == 4) {
            String strStringVal = jSONLexer.stringVal();
            jSONLexer.nextToken(16);
            if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                JSONScanner jSONScanner = new JSONScanner(strStringVal);
                try {
                    if (jSONScanner.scanISO8601DateIfMatch()) {
                        return jSONScanner.getCalendar().getTime();
                    }
                } finally {
                    jSONScanner.close();
                }
            }
            return strStringVal;
        }
        if (i == 12) {
            return parseObject(new JSONObject(jSONLexer.isEnabled(Feature.OrderedField)), obj);
        }
        if (i == 14) {
            JSONArray jSONArray = new JSONArray();
            parseArray(jSONArray, obj);
            return jSONLexer.isEnabled(Feature.UseObjectArray) ? jSONArray.toArray() : jSONArray;
        }
        if (i == 18) {
            if ("NaN".equals(jSONLexer.stringVal())) {
                jSONLexer.nextToken();
                return null;
            }
            StringBuilder sbA = ko4.a("syntax error, ");
            sbA.append(jSONLexer.info());
            throw new JSONException(sbA.toString());
        }
        if (i == 26) {
            byte[] bArrBytesValue = jSONLexer.bytesValue();
            jSONLexer.nextToken();
            return bArrBytesValue;
        }
        switch (i) {
            case 6:
                jSONLexer.nextToken();
                return Boolean.TRUE;
            case 7:
                jSONLexer.nextToken();
                return Boolean.FALSE;
            case 8:
                jSONLexer.nextToken();
                return null;
            case 9:
                jSONLexer.nextToken(18);
                if (jSONLexer.token() != 18) {
                    throw new JSONException("syntax error");
                }
                jSONLexer.nextToken(10);
                accept(10);
                long jLongValue = jSONLexer.integerValue().longValue();
                accept(2);
                accept(11);
                return new Date(jLongValue);
            default:
                switch (i) {
                    case 20:
                        if (jSONLexer.isBlankInput()) {
                            return null;
                        }
                        StringBuilder sbA2 = ko4.a("unterminated json string, ");
                        sbA2.append(jSONLexer.info());
                        throw new JSONException(sbA2.toString());
                    case 21:
                        jSONLexer.nextToken();
                        HashSet hashSet = new HashSet();
                        parseArray(hashSet, obj);
                        return hashSet;
                    case 22:
                        jSONLexer.nextToken();
                        TreeSet treeSet = new TreeSet();
                        parseArray(treeSet, obj);
                        return treeSet;
                    case 23:
                        jSONLexer.nextToken();
                        return null;
                    default:
                        StringBuilder sbA3 = ko4.a("syntax error, ");
                        sbA3.append(jSONLexer.info());
                        throw new JSONException(sbA3.toString());
                }
        }
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig, int i) {
        this(str, new JSONScanner(str, i), parserConfig);
    }

    public void parseArray(Class<?> cls, Collection collection) {
        parseArray((Type) cls, collection);
    }

    public ParseContext setContext(Object obj, Object obj2) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        return setContext(this.context, obj, obj2);
    }

    public void setDateFormat(DateFormat dateFormat) {
        this.dateFormat = dateFormat;
    }

    public DefaultJSONParser(char[] cArr, int i, ParserConfig parserConfig, int i2) {
        this(cArr, new JSONScanner(cArr, i, i2), parserConfig);
    }

    public void parseArray(Type type, Collection collection) {
        parseArray(type, collection, null);
    }

    public DefaultJSONParser(JSONLexer jSONLexer) {
        this(jSONLexer, ParserConfig.getGlobalInstance());
    }

    public void parseArray(Type type, Collection collection, Object obj) {
        ObjectDeserializer deserializer;
        int i = this.lexer.token();
        if (i == 21 || i == 22) {
            this.lexer.nextToken();
            i = this.lexer.token();
        }
        if (i == 14) {
            if (Integer.TYPE == type) {
                deserializer = IntegerCodec.instance;
                this.lexer.nextToken(2);
            } else if (String.class == type) {
                deserializer = StringCodec.instance;
                this.lexer.nextToken(4);
            } else {
                deserializer = this.config.getDeserializer(type);
                this.lexer.nextToken(deserializer.getFastMatchToken());
            }
            ParseContext parseContext = this.context;
            setContext(collection, obj);
            int i2 = 0;
            while (true) {
                try {
                    if (this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                        while (this.lexer.token() == 16) {
                            this.lexer.nextToken();
                        }
                    }
                    if (this.lexer.token() == 15) {
                        setContext(parseContext);
                        this.lexer.nextToken(16);
                        return;
                    }
                    Object objDeserialze = null;
                    if (Integer.TYPE == type) {
                        collection.add(IntegerCodec.instance.deserialze(this, null, null));
                    } else if (String.class == type) {
                        if (this.lexer.token() == 4) {
                            objDeserialze = this.lexer.stringVal();
                            this.lexer.nextToken(16);
                        } else {
                            Object obj2 = parse();
                            if (obj2 != null) {
                                objDeserialze = obj2.toString();
                            }
                        }
                        collection.add(objDeserialze);
                    } else {
                        if (this.lexer.token() == 8) {
                            this.lexer.nextToken();
                        } else {
                            objDeserialze = deserializer.deserialze(this, type, Integer.valueOf(i2));
                        }
                        collection.add(objDeserialze);
                        checkListResolve(collection);
                    }
                    if (this.lexer.token() == 16) {
                        this.lexer.nextToken(deserializer.getFastMatchToken());
                    }
                    i2++;
                } catch (Throwable th) {
                    setContext(parseContext);
                    throw th;
                }
            }
        } else {
            StringBuilder sbA = ko4.a("expect '[', but ");
            sbA.append(JSONToken.name(i));
            sbA.append(", ");
            sbA.append(this.lexer.info());
            throw new JSONException(sbA.toString());
        }
    }

    public ParseContext setContext(ParseContext parseContext, Object obj, Object obj2) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        ParseContext parseContext2 = new ParseContext(parseContext, obj, obj2);
        this.context = parseContext2;
        addContext(parseContext2);
        return this.context;
    }

    public DefaultJSONParser(JSONLexer jSONLexer, ParserConfig parserConfig) {
        this((Object) null, jSONLexer, parserConfig);
    }

    public final void accept(int i, int i2) {
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == i) {
            jSONLexer.nextToken(i2);
        } else {
            throwException(i);
        }
    }

    public DefaultJSONParser(Object obj, JSONLexer jSONLexer, ParserConfig parserConfig) {
        this.dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
        this.contextArrayIndex = 0;
        this.resolveStatus = 0;
        this.extraTypeProviders = null;
        this.extraProcessors = null;
        this.fieldTypeResolver = null;
        this.objectKeyLevel = 0;
        this.autoTypeAccept = null;
        this.lexer = jSONLexer;
        this.input = obj;
        this.config = parserConfig;
        this.symbolTable = parserConfig.symbolTable;
        char current = jSONLexer.getCurrent();
        if (current == '{') {
            jSONLexer.next();
            ((JSONLexerBase) jSONLexer).token = 12;
        } else if (current == '[') {
            jSONLexer.next();
            ((JSONLexerBase) jSONLexer).token = 14;
        } else {
            jSONLexer.nextToken();
        }
    }

    public Object[] parseArray(Type[] typeArr) {
        Object objCast;
        Class<?> componentType;
        boolean zIsArray;
        Class cls;
        int i = 8;
        if (this.lexer.token() == 8) {
            this.lexer.nextToken(16);
            return null;
        }
        int i2 = 14;
        if (this.lexer.token() == 14) {
            Object[] objArr = new Object[typeArr.length];
            if (typeArr.length == 0) {
                this.lexer.nextToken(15);
                if (this.lexer.token() == 15) {
                    this.lexer.nextToken(16);
                    return new Object[0];
                }
                throw new JSONException("syntax error");
            }
            this.lexer.nextToken(2);
            int i3 = 0;
            while (i3 < typeArr.length) {
                if (this.lexer.token() == i) {
                    this.lexer.nextToken(16);
                    objCast = null;
                } else {
                    Type type = typeArr[i3];
                    if (type != Integer.TYPE && type != Integer.class) {
                        if (type == String.class) {
                            if (this.lexer.token() == 4) {
                                objCast = this.lexer.stringVal();
                                this.lexer.nextToken(16);
                            } else {
                                objCast = TypeUtils.cast(parse(), type, this.config);
                            }
                        } else {
                            if (i3 == typeArr.length - 1 && (type instanceof Class) && (((cls = (Class) type) != byte[].class && cls != char[].class) || this.lexer.token() != 4)) {
                                zIsArray = cls.isArray();
                                componentType = cls.getComponentType();
                            } else {
                                componentType = null;
                                zIsArray = false;
                            }
                            if (zIsArray && this.lexer.token() != i2) {
                                ArrayList arrayList = new ArrayList();
                                ObjectDeserializer deserializer = this.config.getDeserializer(componentType);
                                int fastMatchToken = deserializer.getFastMatchToken();
                                if (this.lexer.token() != 15) {
                                    while (true) {
                                        arrayList.add(deserializer.deserialze(this, type, null));
                                        if (this.lexer.token() != 16) {
                                            break;
                                        }
                                        this.lexer.nextToken(fastMatchToken);
                                    }
                                    if (this.lexer.token() != 15) {
                                        StringBuilder sbA = ko4.a("syntax error :");
                                        sbA.append(JSONToken.name(this.lexer.token()));
                                        throw new JSONException(sbA.toString());
                                    }
                                }
                                objCast = TypeUtils.cast(arrayList, type, this.config);
                            } else {
                                objCast = this.config.getDeserializer(type).deserialze(this, type, Integer.valueOf(i3));
                            }
                        }
                    } else if (this.lexer.token() == 2) {
                        objCast = Integer.valueOf(this.lexer.intValue());
                        this.lexer.nextToken(16);
                    } else {
                        objCast = TypeUtils.cast(parse(), type, this.config);
                    }
                }
                objArr[i3] = objCast;
                if (this.lexer.token() == 15) {
                    break;
                }
                if (this.lexer.token() == 16) {
                    if (i3 == typeArr.length - 1) {
                        this.lexer.nextToken(15);
                    } else {
                        this.lexer.nextToken(2);
                    }
                    i3++;
                    i = 8;
                    i2 = 14;
                } else {
                    StringBuilder sbA2 = ko4.a("syntax error :");
                    sbA2.append(JSONToken.name(this.lexer.token()));
                    throw new JSONException(sbA2.toString());
                }
            }
            if (this.lexer.token() == 15) {
                this.lexer.nextToken(16);
                return objArr;
            }
            throw new JSONException("syntax error");
        }
        StringBuilder sbA3 = ko4.a("syntax error : ");
        sbA3.append(this.lexer.tokenName());
        throw new JSONException(sbA3.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x020d, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object parse(PropertyProcessable propertyProcessable, Object obj) {
        String strScanSymbolUnQuoted;
        int i = 0;
        if (this.lexer.token() != 12) {
            StringBuilder sbA = ko4.a("syntax error, expect {, actual ");
            sbA.append(this.lexer.tokenName());
            String string = sbA.toString();
            if (obj instanceof String) {
                string = a.a(com.bouncycastle.util.a.a(string, ", fieldName "), obj);
            }
            StringBuilder sbA2 = ko4.a(com.bouncycastle.util.a.a(string, ", "));
            sbA2.append(this.lexer.info());
            String string2 = sbA2.toString();
            JSONArray jSONArray = new JSONArray();
            parseArray(jSONArray, obj);
            if (jSONArray.size() == 1) {
                Object obj2 = jSONArray.get(0);
                if (obj2 instanceof JSONObject) {
                    return (JSONObject) obj2;
                }
            }
            throw new JSONException(string2);
        }
        ParseContext parseContext = this.context;
        while (true) {
            try {
                this.lexer.skipWhitespace();
                char current = this.lexer.getCurrent();
                if (this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                    while (current == ',') {
                        this.lexer.next();
                        this.lexer.skipWhitespace();
                        current = this.lexer.getCurrent();
                    }
                }
                if (current == '\"') {
                    strScanSymbolUnQuoted = this.lexer.scanSymbol(this.symbolTable, '\"');
                    this.lexer.skipWhitespace();
                    if (this.lexer.getCurrent() != ':') {
                        throw new JSONException("expect ':' at " + this.lexer.pos());
                    }
                } else {
                    if (current == '}') {
                        this.lexer.next();
                        this.lexer.resetStringPosition();
                        this.lexer.nextToken(16);
                        return propertyProcessable;
                    }
                    if (current == '\'') {
                        if (this.lexer.isEnabled(Feature.AllowSingleQuotes)) {
                            strScanSymbolUnQuoted = this.lexer.scanSymbol(this.symbolTable, '\'');
                            this.lexer.skipWhitespace();
                            if (this.lexer.getCurrent() != ':') {
                                throw new JSONException("expect ':' at " + this.lexer.pos());
                            }
                        } else {
                            throw new JSONException("syntax error");
                        }
                    } else if (this.lexer.isEnabled(Feature.AllowUnQuotedFieldNames)) {
                        strScanSymbolUnQuoted = this.lexer.scanSymbolUnQuoted(this.symbolTable);
                        this.lexer.skipWhitespace();
                        char current2 = this.lexer.getCurrent();
                        if (current2 != ':') {
                            throw new JSONException("expect ':' at " + this.lexer.pos() + ", actual " + current2);
                        }
                    } else {
                        throw new JSONException("syntax error");
                    }
                }
                this.lexer.next();
                this.lexer.skipWhitespace();
                this.lexer.getCurrent();
                this.lexer.resetStringPosition();
                Object object = null;
                if (strScanSymbolUnQuoted == JSON.DEFAULT_TYPE_KEY && !this.lexer.isEnabled(Feature.DisableSpecialKeyDetect)) {
                    Class<?> clsCheckAutoType = this.config.checkAutoType(this.lexer.scanSymbol(this.symbolTable, '\"'), null, this.lexer.getFeatures());
                    if (Map.class.isAssignableFrom(clsCheckAutoType)) {
                        this.lexer.nextToken(16);
                        if (this.lexer.token() == 13) {
                            this.lexer.nextToken(16);
                            return propertyProcessable;
                        }
                    } else {
                        ObjectDeserializer deserializer = this.config.getDeserializer(clsCheckAutoType);
                        this.lexer.nextToken(16);
                        setResolveStatus(2);
                        if (parseContext != null && !(obj instanceof Integer)) {
                            popContext();
                        }
                        return (Map) deserializer.deserialze(this, clsCheckAutoType, obj);
                    }
                } else {
                    this.lexer.nextToken();
                    if (i != 0) {
                        setContext(parseContext);
                    }
                    Type type = propertyProcessable.getType(strScanSymbolUnQuoted);
                    if (this.lexer.token() == 8) {
                        this.lexer.nextToken();
                    } else {
                        object = parseObject(type, strScanSymbolUnQuoted);
                    }
                    propertyProcessable.apply(strScanSymbolUnQuoted, object);
                    setContext(parseContext, object, strScanSymbolUnQuoted);
                    setContext(parseContext);
                    int i2 = this.lexer.token();
                    if (i2 == 20 || i2 == 15) {
                        break;
                    }
                    if (i2 == 13) {
                        this.lexer.nextToken();
                        return propertyProcessable;
                    }
                }
                i++;
            } finally {
                setContext(parseContext);
            }
        }
    }

    public final void parseArray(Collection collection) {
        parseArray(collection, (Object) null);
    }

    public final void parseArray(Collection collection, Object obj) {
        Object array;
        Number numberDecimalValue;
        Object object;
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == 21 || jSONLexer.token() == 22) {
            jSONLexer.nextToken();
        }
        if (jSONLexer.token() == 14) {
            jSONLexer.nextToken(4);
            ParseContext parseContext = this.context;
            if (parseContext != null && parseContext.level > 512) {
                throw new JSONException("array level > 512");
            }
            setContext(collection, obj);
            int i = 0;
            while (true) {
                try {
                    if (jSONLexer.isEnabled(Feature.AllowArbitraryCommas)) {
                        while (jSONLexer.token() == 16) {
                            jSONLexer.nextToken();
                        }
                    }
                    int i2 = jSONLexer.token();
                    if (i2 == 2) {
                        Number numberIntegerValue = jSONLexer.integerValue();
                        jSONLexer.nextToken(16);
                        array = numberIntegerValue;
                    } else if (i2 == 3) {
                        if (jSONLexer.isEnabled(Feature.UseBigDecimal)) {
                            numberDecimalValue = jSONLexer.decimalValue(true);
                        } else {
                            numberDecimalValue = jSONLexer.decimalValue(false);
                        }
                        array = numberDecimalValue;
                        jSONLexer.nextToken(16);
                    } else if (i2 == 4) {
                        String strStringVal = jSONLexer.stringVal();
                        jSONLexer.nextToken(16);
                        array = strStringVal;
                        if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                            JSONScanner jSONScanner = new JSONScanner(strStringVal);
                            Object time = strStringVal;
                            if (jSONScanner.scanISO8601DateIfMatch()) {
                                time = jSONScanner.getCalendar().getTime();
                            }
                            jSONScanner.close();
                            array = time;
                        }
                    } else if (i2 == 6) {
                        Boolean bool = Boolean.TRUE;
                        jSONLexer.nextToken(16);
                        array = bool;
                    } else if (i2 != 7) {
                        array = null;
                        array = null;
                        if (i2 != 8) {
                            if (i2 == 12) {
                                object = parseObject(new JSONObject(jSONLexer.isEnabled(Feature.OrderedField)), Integer.valueOf(i));
                            } else {
                                if (i2 == 20) {
                                    throw new JSONException("unclosed jsonArray");
                                }
                                if (i2 == 23) {
                                    jSONLexer.nextToken(4);
                                } else if (i2 == 14) {
                                    JSONArray jSONArray = new JSONArray();
                                    parseArray(jSONArray, Integer.valueOf(i));
                                    array = jSONArray;
                                    if (jSONLexer.isEnabled(Feature.UseObjectArray)) {
                                        array = jSONArray.toArray();
                                    }
                                } else if (i2 != 15) {
                                    object = parse();
                                } else {
                                    jSONLexer.nextToken(16);
                                    return;
                                }
                            }
                            array = object;
                        } else {
                            jSONLexer.nextToken(4);
                        }
                    } else {
                        Boolean bool2 = Boolean.FALSE;
                        jSONLexer.nextToken(16);
                        array = bool2;
                    }
                    collection.add(array);
                    checkListResolve(collection);
                    if (jSONLexer.token() == 16) {
                        jSONLexer.nextToken(4);
                    }
                    i++;
                } finally {
                    setContext(parseContext);
                }
            }
        } else {
            StringBuilder sbA = ko4.a("syntax error, expect [, actual ");
            sbA.append(JSONToken.name(jSONLexer.token()));
            sbA.append(", pos ");
            sbA.append(jSONLexer.pos());
            sbA.append(", fieldName ");
            sbA.append(obj);
            throw new JSONException(sbA.toString());
        }
    }

    public <T> T parseObject(Class<T> cls) {
        return (T) parseObject(cls, (Object) null);
    }

    public <T> T parseObject(Type type) {
        return (T) parseObject(type, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T parseObject(Type type, Object obj) {
        int i = this.lexer.token();
        if (i == 8) {
            this.lexer.nextToken();
            return null;
        }
        if (i == 4) {
            if (type == byte[].class) {
                T t = (T) this.lexer.bytesValue();
                this.lexer.nextToken();
                return t;
            }
            if (type == char[].class) {
                String strStringVal = this.lexer.stringVal();
                this.lexer.nextToken();
                return (T) strStringVal.toCharArray();
            }
        }
        ObjectDeserializer deserializer = this.config.getDeserializer(type);
        try {
            if (deserializer.getClass() == JavaBeanDeserializer.class) {
                if (this.lexer.token() != 12 && this.lexer.token() != 14) {
                    throw new JSONException("syntax error,except start with { or [,but actually start with " + this.lexer.tokenName());
                }
                return (T) ((JavaBeanDeserializer) deserializer).deserialze(this, type, obj, 0);
            }
            return (T) deserializer.deserialze(this, type, obj);
        } catch (JSONException e) {
            throw e;
        } catch (Throwable th) {
            throw new JSONException(th.getMessage(), th);
        }
    }

    public void parseObject(Object obj) {
        Object objDeserialze;
        Class<?> cls = obj.getClass();
        ObjectDeserializer deserializer = this.config.getDeserializer(cls);
        JavaBeanDeserializer javaBeanDeserializer = deserializer instanceof JavaBeanDeserializer ? (JavaBeanDeserializer) deserializer : null;
        if (this.lexer.token() != 12 && this.lexer.token() != 16) {
            StringBuilder sbA = ko4.a("syntax error, expect {, actual ");
            sbA.append(this.lexer.tokenName());
            throw new JSONException(sbA.toString());
        }
        while (true) {
            String strScanSymbol = this.lexer.scanSymbol(this.symbolTable);
            if (strScanSymbol == null) {
                if (this.lexer.token() == 13) {
                    this.lexer.nextToken(16);
                    return;
                } else if (this.lexer.token() != 16 || !this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                }
            }
            FieldDeserializer fieldDeserializer = javaBeanDeserializer != null ? javaBeanDeserializer.getFieldDeserializer(strScanSymbol) : null;
            if (fieldDeserializer == null) {
                if (this.lexer.isEnabled(Feature.IgnoreNotMatch)) {
                    this.lexer.nextTokenWithColon();
                    parse();
                    if (this.lexer.token() == 13) {
                        this.lexer.nextToken();
                        return;
                    }
                } else {
                    StringBuilder sbA2 = ko4.a("setter not found, class ");
                    sbA2.append(cls.getName());
                    sbA2.append(", property ");
                    sbA2.append(strScanSymbol);
                    throw new JSONException(sbA2.toString());
                }
            } else {
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                Class<?> cls2 = fieldInfo.fieldClass;
                Type type = fieldInfo.fieldType;
                if (cls2 == Integer.TYPE) {
                    this.lexer.nextTokenWithColon(2);
                    objDeserialze = IntegerCodec.instance.deserialze(this, type, null);
                } else if (cls2 == String.class) {
                    this.lexer.nextTokenWithColon(4);
                    objDeserialze = StringCodec.deserialze(this);
                } else if (cls2 == Long.TYPE) {
                    this.lexer.nextTokenWithColon(2);
                    objDeserialze = LongCodec.instance.deserialze(this, type, null);
                } else {
                    ObjectDeserializer deserializer2 = this.config.getDeserializer(cls2, type);
                    this.lexer.nextTokenWithColon(deserializer2.getFastMatchToken());
                    objDeserialze = deserializer2.deserialze(this, type, null);
                }
                fieldDeserializer.setValue(obj, objDeserialze);
                if (this.lexer.token() != 16 && this.lexer.token() == 13) {
                    this.lexer.nextToken(16);
                    return;
                }
            }
        }
    }

    public Object parseObject(Map map) {
        return parseObject(map, (Object) null);
    }

    public JSONObject parseObject() {
        Object object = parseObject((Map) new JSONObject(this.lexer.isEnabled(Feature.OrderedField)));
        if (object instanceof JSONObject) {
            return (JSONObject) object;
        }
        if (object == null) {
            return null;
        }
        return new JSONObject((Map<String, Object>) object);
    }
}
