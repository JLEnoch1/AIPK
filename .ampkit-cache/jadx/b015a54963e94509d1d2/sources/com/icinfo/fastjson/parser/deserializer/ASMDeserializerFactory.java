package com.icinfo.fastjson.parser.deserializer;

import com.icinfo.fastjson.asm.ClassWriter;
import com.icinfo.fastjson.asm.FieldWriter;
import com.icinfo.fastjson.asm.Label;
import com.icinfo.fastjson.asm.MethodVisitor;
import com.icinfo.fastjson.asm.MethodWriter;
import com.icinfo.fastjson.asm.Opcodes;
import com.icinfo.fastjson.asm.Type;
import com.icinfo.fastjson.parser.DefaultJSONParser;
import com.icinfo.fastjson.parser.Feature;
import com.icinfo.fastjson.parser.JSONLexer;
import com.icinfo.fastjson.parser.JSONLexerBase;
import com.icinfo.fastjson.parser.ParseContext;
import com.icinfo.fastjson.parser.ParserConfig;
import com.icinfo.fastjson.parser.SymbolTable;
import com.icinfo.fastjson.util.ASMClassLoader;
import com.icinfo.fastjson.util.ASMUtils;
import com.icinfo.fastjson.util.FieldInfo;
import com.icinfo.fastjson.util.JavaBeanInfo;
import com.icinfo.fastjson.util.TypeUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.f;
import defpackage.ko4;
import defpackage.xo4;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class ASMDeserializerFactory implements Opcodes {
    public static final String DefaultJSONParser = ASMUtils.type(DefaultJSONParser.class);
    public static final String JSONLexerBase = ASMUtils.type(JSONLexerBase.class);
    public final ASMClassLoader classLoader;
    public final AtomicLong seed = new AtomicLong();

    public ASMDeserializerFactory(ClassLoader classLoader) {
        this.classLoader = classLoader instanceof ASMClassLoader ? (ASMClassLoader) classLoader : new ASMClassLoader(classLoader);
    }

    private void _batchSet(Context context, MethodVisitor methodVisitor) {
        _batchSet(context, methodVisitor, true);
    }

    private void _createInstance(Context context, MethodVisitor methodVisitor) {
        Constructor<?> constructor = context.beanInfo.defaultConstructor;
        if (Modifier.isPublic(constructor.getModifiers())) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(context.getInstClass()));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(constructor.getDeclaringClass()), "<init>", "()V");
            methodVisitor.visitVarInsn(58, context.var("instance"));
            return;
        }
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(180, ASMUtils.type(JavaBeanDeserializer.class), "clazz", "Ljava/lang/Class;");
        methodVisitor.visitMethodInsn(183, ASMUtils.type(JavaBeanDeserializer.class), "createInstance", a.a(ko4.a("(L"), DefaultJSONParser, ";Ljava/lang/reflect/Type;)Ljava/lang/Object;"));
        methodVisitor.visitTypeInsn(192, ASMUtils.type(context.getInstClass()));
        methodVisitor.visitVarInsn(58, context.var("instance"));
    }

    private void _deserObject(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo, Class<?> cls, int i) {
        _getFieldDeser(context, methodVisitor, fieldInfo);
        Label label = new Label();
        Label label2 = new Label();
        if ((fieldInfo.parserFeatures & Feature.SupportArrayToBean.mask) != 0) {
            methodVisitor.visitInsn(89);
            methodVisitor.visitTypeInsn(193, ASMUtils.type(JavaBeanDeserializer.class));
            methodVisitor.visitJumpInsn(153, label);
            methodVisitor.visitTypeInsn(192, ASMUtils.type(JavaBeanDeserializer.class));
            methodVisitor.visitVarInsn(25, 1);
            if (fieldInfo.fieldType instanceof Class) {
                methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
            } else {
                methodVisitor.visitVarInsn(25, 0);
                methodVisitor.visitLdcInsn(Integer.valueOf(i));
                methodVisitor.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            }
            methodVisitor.visitLdcInsn(fieldInfo.name);
            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.parserFeatures));
            methodVisitor.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "deserialze", a.a(ko4.a("(L"), DefaultJSONParser, ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;"));
            methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
            methodVisitor.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
            methodVisitor.visitJumpInsn(167, label2);
            methodVisitor.visitLabel(label);
        }
        methodVisitor.visitVarInsn(25, 1);
        if (fieldInfo.fieldType instanceof Class) {
            methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
        } else {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitLdcInsn(Integer.valueOf(i));
            methodVisitor.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
        }
        methodVisitor.visitLdcInsn(fieldInfo.name);
        methodVisitor.visitMethodInsn(185, ASMUtils.type(ObjectDeserializer.class), "deserialze", a.a(ko4.a("(L"), DefaultJSONParser, ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;"));
        methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
        methodVisitor.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
        methodVisitor.visitLabel(label2);
    }

    private void _deserialize_endCheck(Context context, MethodVisitor methodVisitor, Label label) {
        methodVisitor.visitIntInsn(21, context.var("matchedCount"));
        methodVisitor.visitJumpInsn(158, label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, JSONLexerBase, "token", "()I");
        methodVisitor.visitLdcInsn(13);
        methodVisitor.visitJumpInsn(160, label);
        _quickNextTokenComma(context, methodVisitor);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0c67  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void _deserialze(ClassWriter classWriter, Context context) {
        String str;
        int i;
        Label label;
        int i2;
        ASMDeserializerFactory aSMDeserializerFactory;
        String str2;
        MethodWriter methodWriter;
        String str3;
        Label label2;
        Label label3;
        int i3;
        int i4;
        String str4;
        Label label4;
        Label label5;
        Label label6;
        Label label7;
        ASMDeserializerFactory aSMDeserializerFactory2 = this;
        if (context.fieldInfoList.length == 0) {
            return;
        }
        for (FieldInfo fieldInfo : context.fieldInfoList) {
            Class<?> cls = fieldInfo.fieldClass;
            java.lang.reflect.Type type = fieldInfo.fieldType;
            if (cls == Character.TYPE) {
                return;
            }
            if (Collection.class.isAssignableFrom(cls) && (!(type instanceof ParameterizedType) || !(((ParameterizedType) type).getActualTypeArguments()[0] instanceof Class))) {
                return;
            }
        }
        JavaBeanInfo javaBeanInfo = context.beanInfo;
        context.fieldInfoList = javaBeanInfo.sortedFields;
        StringBuilder sbA = ko4.a("(L");
        String str5 = DefaultJSONParser;
        MethodWriter methodWriter2 = new MethodWriter(classWriter, 1, "deserialze", a.a(sbA, str5, ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;"), null, null);
        Label label8 = new Label();
        Label label9 = new Label();
        Label label10 = new Label();
        Label label11 = new Label();
        aSMDeserializerFactory2.defineVarLexer(context, methodWriter2);
        Label label12 = new Label();
        methodWriter2.visitVarInsn(25, context.var("lexer"));
        String str6 = JSONLexerBase;
        methodWriter2.visitMethodInsn(182, str6, "token", "()I");
        methodWriter2.visitLdcInsn(14);
        methodWriter2.visitJumpInsn(160, label12);
        int i5 = javaBeanInfo.parserFeatures;
        Feature feature = Feature.SupportArrayToBean;
        if ((i5 & feature.mask) == 0) {
            methodWriter2.visitVarInsn(25, context.var("lexer"));
            methodWriter2.visitVarInsn(21, 4);
            methodWriter2.visitLdcInsn(Integer.valueOf(feature.mask));
            methodWriter2.visitMethodInsn(182, str6, "isEnabled", "(II)Z");
            methodWriter2.visitJumpInsn(153, label12);
        }
        methodWriter2.visitVarInsn(25, 0);
        methodWriter2.visitVarInsn(25, 1);
        methodWriter2.visitVarInsn(25, 2);
        methodWriter2.visitVarInsn(25, 3);
        methodWriter2.visitInsn(1);
        methodWriter2.visitMethodInsn(183, context.className, "deserialzeArrayMapping", com.bouncycastle.math.a.a("(L", str5, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
        methodWriter2.visitInsn(176);
        methodWriter2.visitLabel(label12);
        methodWriter2.visitVarInsn(25, context.var("lexer"));
        methodWriter2.visitLdcInsn(Integer.valueOf(Feature.SortFeidFastMatch.mask));
        methodWriter2.visitMethodInsn(182, str6, "isEnabled", "(I)Z");
        Label label13 = new Label();
        methodWriter2.visitJumpInsn(154, label13);
        methodWriter2.visitJumpInsn(200, label9);
        methodWriter2.visitLabel(label13);
        methodWriter2.visitVarInsn(25, context.var("lexer"));
        methodWriter2.visitLdcInsn(context.clazz.getName());
        methodWriter2.visitMethodInsn(182, str6, "scanType", "(Ljava/lang/String;)I");
        methodWriter2.visitLdcInsn(-1);
        Label label14 = new Label();
        methodWriter2.visitJumpInsn(160, label14);
        methodWriter2.visitJumpInsn(200, label9);
        methodWriter2.visitLabel(label14);
        methodWriter2.visitVarInsn(25, 1);
        methodWriter2.visitMethodInsn(182, str5, "getContext", "()" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodWriter2.visitVarInsn(58, context.var("mark_context"));
        methodWriter2.visitInsn(3);
        methodWriter2.visitVarInsn(54, context.var("matchedCount"));
        aSMDeserializerFactory2._createInstance(context, methodWriter2);
        methodWriter2.visitVarInsn(25, 1);
        methodWriter2.visitMethodInsn(182, str5, "getContext", "()" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodWriter2.visitVarInsn(58, context.var(f.X));
        methodWriter2.visitVarInsn(25, 1);
        methodWriter2.visitVarInsn(25, context.var(f.X));
        methodWriter2.visitVarInsn(25, context.var("instance"));
        methodWriter2.visitVarInsn(25, 3);
        methodWriter2.visitMethodInsn(182, str5, "setContext", "(" + ASMUtils.desc((Class<?>) ParseContext.class) + "Ljava/lang/Object;Ljava/lang/Object;)" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodWriter2.visitVarInsn(58, context.var("childContext"));
        methodWriter2.visitVarInsn(25, context.var("lexer"));
        String str7 = "matchStat";
        String str8 = "I";
        methodWriter2.visitFieldInsn(180, str6, "matchStat", "I");
        methodWriter2.visitLdcInsn(4);
        methodWriter2.visitJumpInsn(159, label10);
        int i6 = 3;
        methodWriter2.visitInsn(3);
        methodWriter2.visitIntInsn(54, context.var("matchStat"));
        int length = context.fieldInfoList.length;
        int i7 = 0;
        while (i7 < length) {
            methodWriter2.visitInsn(i6);
            methodWriter2.visitVarInsn(54, context.var("_asm_flag_" + (i7 / 32)));
            i7 += 32;
            i6 = 3;
        }
        methodWriter2.visitVarInsn(25, context.var("lexer"));
        methodWriter2.visitLdcInsn(Integer.valueOf(Feature.InitStringFieldAsEmpty.mask));
        methodWriter2.visitMethodInsn(182, JSONLexerBase, "isEnabled", "(I)Z");
        methodWriter2.visitIntInsn(54, context.var("initStringFieldAsEmpty"));
        int i8 = 0;
        while (true) {
            str = "_asm";
            if (i8 >= length) {
                break;
            }
            FieldInfo fieldInfo2 = context.fieldInfoList[i8];
            Class<?> cls2 = fieldInfo2.fieldClass;
            if (cls2 == Boolean.TYPE || cls2 == Byte.TYPE || cls2 == Short.TYPE || cls2 == Integer.TYPE) {
                label4 = label8;
                label5 = label9;
                label6 = label10;
                label7 = label11;
                methodWriter2.visitInsn(3);
                methodWriter2.visitVarInsn(54, context.var(a.a(new StringBuilder(), fieldInfo2.name, "_asm")));
            } else {
                if (cls2 == Long.TYPE) {
                    methodWriter2.visitInsn(9);
                    methodWriter2.visitVarInsn(55, context.var(a.a(new StringBuilder(), fieldInfo2.name, "_asm"), 2));
                } else if (cls2 == Float.TYPE) {
                    methodWriter2.visitInsn(11);
                    methodWriter2.visitVarInsn(56, context.var(a.a(new StringBuilder(), fieldInfo2.name, "_asm")));
                } else if (cls2 == Double.TYPE) {
                    methodWriter2.visitInsn(14);
                    methodWriter2.visitVarInsn(57, context.var(a.a(new StringBuilder(), fieldInfo2.name, "_asm"), 2));
                } else {
                    if (cls2 == String.class) {
                        Label label15 = new Label();
                        label5 = label9;
                        Label label16 = new Label();
                        label6 = label10;
                        label7 = label11;
                        methodWriter2.visitVarInsn(21, context.var("initStringFieldAsEmpty"));
                        methodWriter2.visitJumpInsn(153, label16);
                        aSMDeserializerFactory2._setFlag(methodWriter2, context, i8);
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        label4 = label8;
                        methodWriter2.visitMethodInsn(182, JSONLexerBase, "stringDefaultValue", "()Ljava/lang/String;");
                        methodWriter2.visitJumpInsn(167, label15);
                        methodWriter2.visitLabel(label16);
                        methodWriter2.visitInsn(1);
                        methodWriter2.visitLabel(label15);
                    } else {
                        label4 = label8;
                        label5 = label9;
                        label6 = label10;
                        label7 = label11;
                        methodWriter2.visitInsn(1);
                    }
                    methodWriter2.visitTypeInsn(192, ASMUtils.type(cls2));
                    methodWriter2.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo2.name, "_asm")));
                }
                label4 = label8;
                label5 = label9;
                label6 = label10;
                label7 = label11;
            }
            i8++;
            aSMDeserializerFactory2 = this;
            label9 = label5;
            label10 = label6;
            label11 = label7;
            label8 = label4;
        }
        Label label17 = label8;
        Label label18 = label9;
        Label label19 = label10;
        Label label20 = label11;
        int i9 = 0;
        while (i9 < length) {
            FieldInfo fieldInfo3 = context.fieldInfoList[i9];
            Class<?> cls3 = fieldInfo3.fieldClass;
            java.lang.reflect.Type type2 = fieldInfo3.fieldType;
            Label label21 = new Label();
            if (cls3 == Boolean.TYPE) {
                methodWriter2.visitVarInsn(25, context.var("lexer"));
                methodWriter2.visitVarInsn(25, 0);
                methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                methodWriter2.visitVarInsn(54, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldBoolean", "([C)Z"), fieldInfo3.name, str)));
                i = length;
            } else {
                i = length;
                if (cls3 == Byte.TYPE) {
                    methodWriter2.visitVarInsn(25, context.var("lexer"));
                    methodWriter2.visitVarInsn(25, 0);
                    methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                    methodWriter2.visitVarInsn(54, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldInt", "([C)I"), fieldInfo3.name, str)));
                } else {
                    label = label21;
                    i2 = i9;
                    if (cls3 == Byte.class) {
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitVarInsn(25, 0);
                        methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                        String str9 = JSONLexerBase;
                        methodWriter2.visitMethodInsn(182, str9, "scanFieldInt", "([C)I");
                        methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;"), fieldInfo3.name, str)));
                        Label label22 = new Label();
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitFieldInsn(180, str9, str7, str8);
                        methodWriter2.visitLdcInsn(5);
                        methodWriter2.visitJumpInsn(160, label22);
                        methodWriter2.visitInsn(1);
                        methodWriter2.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo3.name, str)));
                        methodWriter2.visitLabel(label22);
                    } else if (cls3 == Short.TYPE) {
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitVarInsn(25, 0);
                        methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                        methodWriter2.visitVarInsn(54, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldInt", "([C)I"), fieldInfo3.name, str)));
                    } else if (cls3 == Short.class) {
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitVarInsn(25, 0);
                        methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                        String str10 = JSONLexerBase;
                        methodWriter2.visitMethodInsn(182, str10, "scanFieldInt", "([C)I");
                        methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;"), fieldInfo3.name, str)));
                        Label label23 = new Label();
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitFieldInsn(180, str10, str7, str8);
                        methodWriter2.visitLdcInsn(5);
                        methodWriter2.visitJumpInsn(160, label23);
                        methodWriter2.visitInsn(1);
                        methodWriter2.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo3.name, str)));
                        methodWriter2.visitLabel(label23);
                    } else if (cls3 == Integer.TYPE) {
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitVarInsn(25, 0);
                        methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                        methodWriter2.visitVarInsn(54, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldInt", "([C)I"), fieldInfo3.name, str)));
                    } else if (cls3 == Integer.class) {
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitVarInsn(25, 0);
                        methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                        String str11 = JSONLexerBase;
                        methodWriter2.visitMethodInsn(182, str11, "scanFieldInt", "([C)I");
                        methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"), fieldInfo3.name, str)));
                        Label label24 = new Label();
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitFieldInsn(180, str11, str7, str8);
                        methodWriter2.visitLdcInsn(5);
                        methodWriter2.visitJumpInsn(160, label24);
                        methodWriter2.visitInsn(1);
                        methodWriter2.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo3.name, str)));
                        methodWriter2.visitLabel(label24);
                    } else if (cls3 == Long.TYPE) {
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitVarInsn(25, 0);
                        methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                        methodWriter2.visitVarInsn(55, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldLong", "([C)J"), fieldInfo3.name, str), 2));
                    } else if (cls3 == Long.class) {
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitVarInsn(25, 0);
                        methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                        String str12 = JSONLexerBase;
                        methodWriter2.visitMethodInsn(182, str12, "scanFieldLong", "([C)J");
                        methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;"), fieldInfo3.name, str)));
                        Label label25 = new Label();
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitFieldInsn(180, str12, str7, str8);
                        methodWriter2.visitLdcInsn(5);
                        methodWriter2.visitJumpInsn(160, label25);
                        methodWriter2.visitInsn(1);
                        methodWriter2.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo3.name, str)));
                        methodWriter2.visitLabel(label25);
                    } else if (cls3 == Float.TYPE) {
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitVarInsn(25, 0);
                        methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                        methodWriter2.visitVarInsn(56, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldFloat", "([C)F"), fieldInfo3.name, str)));
                    } else if (cls3 == Float.class) {
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitVarInsn(25, 0);
                        methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                        String str13 = JSONLexerBase;
                        methodWriter2.visitMethodInsn(182, str13, "scanFieldFloat", "([C)F");
                        methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;"), fieldInfo3.name, str)));
                        Label label26 = new Label();
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitFieldInsn(180, str13, str7, str8);
                        methodWriter2.visitLdcInsn(5);
                        methodWriter2.visitJumpInsn(160, label26);
                        methodWriter2.visitInsn(1);
                        methodWriter2.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo3.name, str)));
                        methodWriter2.visitLabel(label26);
                    } else if (cls3 == Double.TYPE) {
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitVarInsn(25, 0);
                        methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                        methodWriter2.visitVarInsn(57, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldDouble", "([C)D"), fieldInfo3.name, str), 2));
                    } else {
                        if (cls3 == Double.class) {
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                            String str14 = JSONLexerBase;
                            methodWriter2.visitMethodInsn(182, str14, "scanFieldDouble", "([C)D");
                            methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;"), fieldInfo3.name, str)));
                            Label label27 = new Label();
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitFieldInsn(180, str14, str7, str8);
                            methodWriter2.visitLdcInsn(5);
                            methodWriter2.visitJumpInsn(160, label27);
                            methodWriter2.visitInsn(1);
                            methodWriter2.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo3.name, str)));
                            methodWriter2.visitLabel(label27);
                        } else if (cls3 == String.class) {
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                            methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldString", "([C)Ljava/lang/String;"), fieldInfo3.name, str)));
                        } else if (cls3 == Date.class) {
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                            methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldDate", "([C)Ljava/util/Date;"), fieldInfo3.name, str)));
                        } else if (cls3 == UUID.class) {
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                            methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldUUID", "([C)Ljava/util/UUID;"), fieldInfo3.name, str)));
                        } else if (cls3 == BigDecimal.class) {
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                            methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldDecimal", "([C)Ljava/math/BigDecimal;"), fieldInfo3.name, str)));
                        } else if (cls3 == BigInteger.class) {
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                            methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldBigInteger", "([C)Ljava/math/BigInteger;"), fieldInfo3.name, str)));
                        } else if (cls3 == int[].class) {
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                            methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldIntArray", "([C)[I"), fieldInfo3.name, str)));
                        } else if (cls3 == float[].class) {
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                            methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldFloatArray", "([C)[F"), fieldInfo3.name, str)));
                        } else if (cls3 == float[][].class) {
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                            methodWriter2.visitVarInsn(58, context.var(a.a(b.a(methodWriter2, 182, JSONLexerBase, "scanFieldFloatArray2", "([C)[[F"), fieldInfo3.name, str)));
                        } else if (cls3.isEnum()) {
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitVarInsn(25, 0);
                            methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                            aSMDeserializerFactory = this;
                            aSMDeserializerFactory._getFieldDeser(context, methodWriter2, fieldInfo3);
                            String strType = ASMUtils.type(JavaBeanDeserializer.class);
                            StringBuilder sbA2 = ko4.a("(L");
                            sbA2.append(JSONLexerBase);
                            sbA2.append(";[C");
                            sbA2.append(ASMUtils.desc((Class<?>) ObjectDeserializer.class));
                            sbA2.append(")Ljava/lang/Enum;");
                            methodWriter2.visitMethodInsn(182, strType, "scanEnum", sbA2.toString());
                            methodWriter2.visitTypeInsn(192, ASMUtils.type(cls3));
                            methodWriter2.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo3.name, str)));
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            String str15 = JSONLexerBase;
                            methodWriter2.visitFieldInsn(180, str15, str7, str8);
                            Label label28 = new Label();
                            methodWriter2.visitJumpInsn(158, label28);
                            i4 = i2;
                            aSMDeserializerFactory._setFlag(methodWriter2, context, i4);
                            methodWriter2.visitLabel(label28);
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitFieldInsn(180, str15, str7, str8);
                            methodWriter2.visitInsn(89);
                            methodWriter2.visitVarInsn(54, context.var(str7));
                            methodWriter2.visitLdcInsn(-1);
                            Label label29 = label17;
                            methodWriter2.visitJumpInsn(159, label29);
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitFieldInsn(180, str15, str7, str8);
                            Label label30 = label;
                            methodWriter2.visitJumpInsn(158, label30);
                            methodWriter2.visitVarInsn(21, context.var("matchedCount"));
                            methodWriter2.visitInsn(4);
                            methodWriter2.visitInsn(96);
                            methodWriter2.visitVarInsn(54, context.var("matchedCount"));
                            methodWriter2.visitVarInsn(25, context.var("lexer"));
                            methodWriter2.visitFieldInsn(180, str15, str7, str8);
                            methodWriter2.visitLdcInsn(4);
                            label2 = label20;
                            methodWriter2.visitJumpInsn(159, label2);
                            methodWriter2.visitLabel(label30);
                            if (i4 == i - 1) {
                                methodWriter2.visitVarInsn(25, context.var("lexer"));
                                methodWriter2.visitFieldInsn(180, str15, str7, str8);
                                methodWriter2.visitLdcInsn(4);
                                methodWriter2.visitJumpInsn(160, label29);
                            }
                            str2 = str8;
                            str4 = str7;
                            label3 = label29;
                            methodWriter = methodWriter2;
                            str3 = str;
                            i3 = i;
                            str = str3;
                            methodWriter2 = methodWriter;
                            str8 = str2;
                            str7 = str4;
                            length = i3;
                            label17 = label3;
                            label20 = label2;
                            i9 = i4 + 1;
                        } else {
                            aSMDeserializerFactory = this;
                            if (Collection.class.isAssignableFrom(cls3)) {
                                methodWriter2.visitVarInsn(25, context.var("lexer"));
                                methodWriter2.visitVarInsn(25, 0);
                                methodWriter2.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo3.name, "_asm_prefix__"), "[C");
                                Class<?> collectionItemClass = TypeUtils.getCollectionItemClass(type2);
                                if (collectionItemClass == String.class) {
                                    methodWriter2.visitLdcInsn(Type.getType(ASMUtils.desc(cls3)));
                                    String str16 = JSONLexerBase;
                                    StringBuilder sbA3 = ko4.a("([CLjava/lang/Class;)");
                                    sbA3.append(ASMUtils.desc((Class<?>) Collection.class));
                                    methodWriter2.visitMethodInsn(182, str16, "scanFieldStringArray", sbA3.toString());
                                    methodWriter2.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo3.name, str)));
                                    methodWriter2.visitVarInsn(25, context.var("lexer"));
                                    String str152 = JSONLexerBase;
                                    methodWriter2.visitFieldInsn(180, str152, str7, str8);
                                    Label label282 = new Label();
                                    methodWriter2.visitJumpInsn(158, label282);
                                    i4 = i2;
                                    aSMDeserializerFactory._setFlag(methodWriter2, context, i4);
                                    methodWriter2.visitLabel(label282);
                                    methodWriter2.visitVarInsn(25, context.var("lexer"));
                                    methodWriter2.visitFieldInsn(180, str152, str7, str8);
                                    methodWriter2.visitInsn(89);
                                    methodWriter2.visitVarInsn(54, context.var(str7));
                                    methodWriter2.visitLdcInsn(-1);
                                    Label label292 = label17;
                                    methodWriter2.visitJumpInsn(159, label292);
                                    methodWriter2.visitVarInsn(25, context.var("lexer"));
                                    methodWriter2.visitFieldInsn(180, str152, str7, str8);
                                    Label label302 = label;
                                    methodWriter2.visitJumpInsn(158, label302);
                                    methodWriter2.visitVarInsn(21, context.var("matchedCount"));
                                    methodWriter2.visitInsn(4);
                                    methodWriter2.visitInsn(96);
                                    methodWriter2.visitVarInsn(54, context.var("matchedCount"));
                                    methodWriter2.visitVarInsn(25, context.var("lexer"));
                                    methodWriter2.visitFieldInsn(180, str152, str7, str8);
                                    methodWriter2.visitLdcInsn(4);
                                    label2 = label20;
                                    methodWriter2.visitJumpInsn(159, label2);
                                    methodWriter2.visitLabel(label302);
                                    if (i4 == i - 1) {
                                    }
                                    str2 = str8;
                                    str4 = str7;
                                    label3 = label292;
                                    methodWriter = methodWriter2;
                                    str3 = str;
                                    i3 = i;
                                } else {
                                    label2 = label20;
                                    Label label31 = label17;
                                    i4 = i2;
                                    str2 = str8;
                                    str4 = str7;
                                    i3 = i;
                                    label3 = label31;
                                    str3 = str;
                                    methodWriter = methodWriter2;
                                    _deserialze_list_obj(context, methodWriter2, label31, fieldInfo3, cls3, collectionItemClass, i4);
                                    if (i4 == i3 - 1) {
                                        aSMDeserializerFactory._deserialize_endCheck(context, methodWriter, label3);
                                    }
                                }
                            } else {
                                str2 = str8;
                                methodWriter = methodWriter2;
                                str3 = str;
                                label2 = label20;
                                label3 = label17;
                                i3 = i;
                                i4 = i2;
                                str4 = str7;
                                _deserialze_obj(context, methodWriter, label3, fieldInfo3, cls3, i4);
                                if (i4 == i3 - 1) {
                                    aSMDeserializerFactory._deserialize_endCheck(context, methodWriter, label3);
                                }
                            }
                            str = str3;
                            methodWriter2 = methodWriter;
                            str8 = str2;
                            str7 = str4;
                            length = i3;
                            label17 = label3;
                            label20 = label2;
                            i9 = i4 + 1;
                        }
                        aSMDeserializerFactory = this;
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        String str1522 = JSONLexerBase;
                        methodWriter2.visitFieldInsn(180, str1522, str7, str8);
                        Label label2822 = new Label();
                        methodWriter2.visitJumpInsn(158, label2822);
                        i4 = i2;
                        aSMDeserializerFactory._setFlag(methodWriter2, context, i4);
                        methodWriter2.visitLabel(label2822);
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitFieldInsn(180, str1522, str7, str8);
                        methodWriter2.visitInsn(89);
                        methodWriter2.visitVarInsn(54, context.var(str7));
                        methodWriter2.visitLdcInsn(-1);
                        Label label2922 = label17;
                        methodWriter2.visitJumpInsn(159, label2922);
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitFieldInsn(180, str1522, str7, str8);
                        Label label3022 = label;
                        methodWriter2.visitJumpInsn(158, label3022);
                        methodWriter2.visitVarInsn(21, context.var("matchedCount"));
                        methodWriter2.visitInsn(4);
                        methodWriter2.visitInsn(96);
                        methodWriter2.visitVarInsn(54, context.var("matchedCount"));
                        methodWriter2.visitVarInsn(25, context.var("lexer"));
                        methodWriter2.visitFieldInsn(180, str1522, str7, str8);
                        methodWriter2.visitLdcInsn(4);
                        label2 = label20;
                        methodWriter2.visitJumpInsn(159, label2);
                        methodWriter2.visitLabel(label3022);
                        if (i4 == i - 1) {
                        }
                        str2 = str8;
                        str4 = str7;
                        label3 = label2922;
                        methodWriter = methodWriter2;
                        str3 = str;
                        i3 = i;
                        str = str3;
                        methodWriter2 = methodWriter;
                        str8 = str2;
                        str7 = str4;
                        length = i3;
                        label17 = label3;
                        label20 = label2;
                        i9 = i4 + 1;
                    }
                    aSMDeserializerFactory = this;
                    methodWriter2.visitVarInsn(25, context.var("lexer"));
                    String str15222 = JSONLexerBase;
                    methodWriter2.visitFieldInsn(180, str15222, str7, str8);
                    Label label28222 = new Label();
                    methodWriter2.visitJumpInsn(158, label28222);
                    i4 = i2;
                    aSMDeserializerFactory._setFlag(methodWriter2, context, i4);
                    methodWriter2.visitLabel(label28222);
                    methodWriter2.visitVarInsn(25, context.var("lexer"));
                    methodWriter2.visitFieldInsn(180, str15222, str7, str8);
                    methodWriter2.visitInsn(89);
                    methodWriter2.visitVarInsn(54, context.var(str7));
                    methodWriter2.visitLdcInsn(-1);
                    Label label29222 = label17;
                    methodWriter2.visitJumpInsn(159, label29222);
                    methodWriter2.visitVarInsn(25, context.var("lexer"));
                    methodWriter2.visitFieldInsn(180, str15222, str7, str8);
                    Label label30222 = label;
                    methodWriter2.visitJumpInsn(158, label30222);
                    methodWriter2.visitVarInsn(21, context.var("matchedCount"));
                    methodWriter2.visitInsn(4);
                    methodWriter2.visitInsn(96);
                    methodWriter2.visitVarInsn(54, context.var("matchedCount"));
                    methodWriter2.visitVarInsn(25, context.var("lexer"));
                    methodWriter2.visitFieldInsn(180, str15222, str7, str8);
                    methodWriter2.visitLdcInsn(4);
                    label2 = label20;
                    methodWriter2.visitJumpInsn(159, label2);
                    methodWriter2.visitLabel(label30222);
                    if (i4 == i - 1) {
                    }
                    str2 = str8;
                    str4 = str7;
                    label3 = label29222;
                    methodWriter = methodWriter2;
                    str3 = str;
                    i3 = i;
                    str = str3;
                    methodWriter2 = methodWriter;
                    str8 = str2;
                    str7 = str4;
                    length = i3;
                    label17 = label3;
                    label20 = label2;
                    i9 = i4 + 1;
                }
            }
            i2 = i9;
            label = label21;
            aSMDeserializerFactory = this;
            methodWriter2.visitVarInsn(25, context.var("lexer"));
            String str152222 = JSONLexerBase;
            methodWriter2.visitFieldInsn(180, str152222, str7, str8);
            Label label282222 = new Label();
            methodWriter2.visitJumpInsn(158, label282222);
            i4 = i2;
            aSMDeserializerFactory._setFlag(methodWriter2, context, i4);
            methodWriter2.visitLabel(label282222);
            methodWriter2.visitVarInsn(25, context.var("lexer"));
            methodWriter2.visitFieldInsn(180, str152222, str7, str8);
            methodWriter2.visitInsn(89);
            methodWriter2.visitVarInsn(54, context.var(str7));
            methodWriter2.visitLdcInsn(-1);
            Label label292222 = label17;
            methodWriter2.visitJumpInsn(159, label292222);
            methodWriter2.visitVarInsn(25, context.var("lexer"));
            methodWriter2.visitFieldInsn(180, str152222, str7, str8);
            Label label302222 = label;
            methodWriter2.visitJumpInsn(158, label302222);
            methodWriter2.visitVarInsn(21, context.var("matchedCount"));
            methodWriter2.visitInsn(4);
            methodWriter2.visitInsn(96);
            methodWriter2.visitVarInsn(54, context.var("matchedCount"));
            methodWriter2.visitVarInsn(25, context.var("lexer"));
            methodWriter2.visitFieldInsn(180, str152222, str7, str8);
            methodWriter2.visitLdcInsn(4);
            label2 = label20;
            methodWriter2.visitJumpInsn(159, label2);
            methodWriter2.visitLabel(label302222);
            if (i4 == i - 1) {
            }
            str2 = str8;
            str4 = str7;
            label3 = label292222;
            methodWriter = methodWriter2;
            str3 = str;
            i3 = i;
            str = str3;
            methodWriter2 = methodWriter;
            str8 = str2;
            str7 = str4;
            length = i3;
            label17 = label3;
            label20 = label2;
            i9 = i4 + 1;
        }
        MethodWriter methodWriter3 = methodWriter2;
        Label label32 = label17;
        int i10 = length;
        methodWriter3.visitLabel(label20);
        if (!context.clazz.isInterface() && !Modifier.isAbstract(context.clazz.getModifiers())) {
            _batchSet(context, methodWriter3);
        }
        methodWriter3.visitLabel(label19);
        _setContext(context, methodWriter3);
        methodWriter3.visitVarInsn(25, context.var("instance"));
        Method method = context.beanInfo.buildMethod;
        if (method != null) {
            String strType2 = ASMUtils.type(context.getInstClass());
            String name = method.getName();
            StringBuilder sbA4 = ko4.a("()");
            sbA4.append(ASMUtils.desc(method.getReturnType()));
            methodWriter3.visitMethodInsn(182, strType2, name, sbA4.toString());
        }
        methodWriter3.visitInsn(176);
        methodWriter3.visitLabel(label32);
        _batchSet(context, methodWriter3);
        methodWriter3.visitVarInsn(25, 0);
        methodWriter3.visitVarInsn(25, 1);
        methodWriter3.visitVarInsn(25, 2);
        methodWriter3.visitVarInsn(25, 3);
        methodWriter3.visitVarInsn(25, context.var("instance"));
        methodWriter3.visitVarInsn(21, 4);
        int i11 = i10 / 32;
        if (i10 != 0 && i10 % 32 != 0) {
            i11++;
        }
        if (i11 == 1) {
            methodWriter3.visitInsn(4);
        } else {
            methodWriter3.visitIntInsn(16, i11);
        }
        methodWriter3.visitIntInsn(188, 10);
        for (int i12 = 0; i12 < i11; i12++) {
            methodWriter3.visitInsn(89);
            if (i12 == 0) {
                methodWriter3.visitInsn(3);
            } else if (i12 == 1) {
                methodWriter3.visitInsn(4);
            } else {
                methodWriter3.visitIntInsn(16, i12);
            }
            methodWriter3.visitVarInsn(21, context.var(xo4.a("_asm_flag_", i12)));
            methodWriter3.visitInsn(79);
        }
        String strType3 = ASMUtils.type(JavaBeanDeserializer.class);
        StringBuilder sbA5 = ko4.a("(L");
        String str17 = DefaultJSONParser;
        methodWriter3.visitMethodInsn(182, strType3, "parseRest", a.a(sbA5, str17, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;I[I)Ljava/lang/Object;"));
        methodWriter3.visitTypeInsn(192, ASMUtils.type(context.clazz));
        methodWriter3.visitInsn(176);
        methodWriter3.visitLabel(label18);
        methodWriter3.visitVarInsn(25, 0);
        methodWriter3.visitVarInsn(25, 1);
        methodWriter3.visitVarInsn(25, 2);
        methodWriter3.visitVarInsn(25, 3);
        methodWriter3.visitVarInsn(21, 4);
        methodWriter3.visitMethodInsn(183, ASMUtils.type(JavaBeanDeserializer.class), "deserialze", com.bouncycastle.math.a.a("(L", str17, ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;"));
        methodWriter3.visitInsn(176);
        methodWriter3.visitMaxs(10, context.variantIndex);
        methodWriter3.visitEnd();
    }

    private void _deserialzeArrayMapping(ClassWriter classWriter, Context context) {
        int i;
        Class<JavaBeanDeserializer> cls;
        int i2;
        FieldInfo[] fieldInfoArr;
        int i3;
        StringBuilder sbA = ko4.a("(L");
        String str = DefaultJSONParser;
        MethodWriter methodWriter = new MethodWriter(classWriter, 1, "deserialzeArrayMapping", a.a(sbA, str, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), null, null);
        defineVarLexer(context, methodWriter);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitMethodInsn(182, str, "getSymbolTable", "()" + ASMUtils.desc((Class<?>) SymbolTable.class));
        String str2 = JSONLexerBase;
        StringBuilder sbA2 = ko4.a("(");
        sbA2.append(ASMUtils.desc((Class<?>) SymbolTable.class));
        sbA2.append(")Ljava/lang/String;");
        methodWriter.visitMethodInsn(182, str2, "scanTypeName", sbA2.toString());
        methodWriter.visitVarInsn(58, context.var("typeName"));
        Label label = new Label();
        methodWriter.visitVarInsn(25, context.var("typeName"));
        methodWriter.visitJumpInsn(198, label);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitMethodInsn(182, str, "getConfig", "()" + ASMUtils.desc((Class<?>) ParserConfig.class));
        methodWriter.visitVarInsn(25, 0);
        Class<JavaBeanDeserializer> cls2 = JavaBeanDeserializer.class;
        methodWriter.visitFieldInsn(180, ASMUtils.type(cls2), "beanInfo", ASMUtils.desc((Class<?>) JavaBeanInfo.class));
        methodWriter.visitVarInsn(25, context.var("typeName"));
        String strType = ASMUtils.type(cls2);
        StringBuilder sbA3 = ko4.a("(");
        sbA3.append(ASMUtils.desc((Class<?>) ParserConfig.class));
        sbA3.append(ASMUtils.desc((Class<?>) JavaBeanInfo.class));
        sbA3.append("Ljava/lang/String;)");
        sbA3.append(ASMUtils.desc(cls2));
        methodWriter.visitMethodInsn(184, strType, "getSeeAlso", sbA3.toString());
        methodWriter.visitVarInsn(58, context.var("userTypeDeser"));
        methodWriter.visitVarInsn(25, context.var("userTypeDeser"));
        methodWriter.visitTypeInsn(193, ASMUtils.type(cls2));
        methodWriter.visitJumpInsn(153, label);
        methodWriter.visitVarInsn(25, context.var("userTypeDeser"));
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, 2);
        methodWriter.visitVarInsn(25, 3);
        methodWriter.visitVarInsn(25, 4);
        methodWriter.visitMethodInsn(182, ASMUtils.type(cls2), "deserialzeArrayMapping", com.bouncycastle.math.a.a("(L", str, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
        methodWriter.visitInsn(176);
        methodWriter.visitLabel(label);
        _createInstance(context, methodWriter);
        FieldInfo[] fieldInfoArr2 = context.beanInfo.sortedFields;
        int length = fieldInfoArr2.length;
        int i4 = 0;
        while (i4 < length) {
            boolean z = i4 == length + (-1);
            int i5 = z ? 93 : 44;
            FieldInfo fieldInfo = fieldInfoArr2[i4];
            Class<?> cls3 = fieldInfo.fieldClass;
            java.lang.reflect.Type type = fieldInfo.fieldType;
            int i6 = length;
            FieldInfo[] fieldInfoArr3 = fieldInfoArr2;
            if (cls3 == Byte.TYPE || cls3 == Short.TYPE || cls3 == Integer.TYPE) {
                i = i4;
                cls = cls2;
                i2 = i6;
                fieldInfoArr = fieldInfoArr3;
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(16, i5);
                methodWriter.visitVarInsn(54, context.var(a.a(b.a(methodWriter, 182, JSONLexerBase, "scanInt", "(C)I"), fieldInfo.name, "_asm")));
            } else {
                boolean z2 = z;
                int i7 = i4;
                if (cls3 == Byte.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    String str3 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str3, "scanInt", "(C)I");
                    methodWriter.visitVarInsn(58, context.var(a.a(b.a(methodWriter, 184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;"), fieldInfo.name, "_asm")));
                    Label label2 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str3, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(160, label2);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                    methodWriter.visitLabel(label2);
                } else if (cls3 == Short.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    String str4 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str4, "scanInt", "(C)I");
                    methodWriter.visitVarInsn(58, context.var(a.a(b.a(methodWriter, 184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;"), fieldInfo.name, "_asm")));
                    Label label3 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str4, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(160, label3);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                    methodWriter.visitLabel(label3);
                } else if (cls3 == Integer.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    String str5 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str5, "scanInt", "(C)I");
                    methodWriter.visitVarInsn(58, context.var(a.a(b.a(methodWriter, 184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"), fieldInfo.name, "_asm")));
                    Label label4 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str5, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(160, label4);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                    methodWriter.visitLabel(label4);
                } else if (cls3 == Long.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    methodWriter.visitVarInsn(55, context.var(a.a(b.a(methodWriter, 182, JSONLexerBase, "scanLong", "(C)J"), fieldInfo.name, "_asm"), 2));
                } else if (cls3 == Long.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    String str6 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str6, "scanLong", "(C)J");
                    methodWriter.visitVarInsn(58, context.var(a.a(b.a(methodWriter, 184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;"), fieldInfo.name, "_asm")));
                    Label label5 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str6, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(160, label5);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                    methodWriter.visitLabel(label5);
                } else if (cls3 == Boolean.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    methodWriter.visitVarInsn(54, context.var(a.a(b.a(methodWriter, 182, JSONLexerBase, "scanBoolean", "(C)Z"), fieldInfo.name, "_asm")));
                } else if (cls3 == Float.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    methodWriter.visitVarInsn(56, context.var(a.a(b.a(methodWriter, 182, JSONLexerBase, "scanFloat", "(C)F"), fieldInfo.name, "_asm")));
                } else if (cls3 == Float.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    String str7 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str7, "scanFloat", "(C)F");
                    methodWriter.visitVarInsn(58, context.var(a.a(b.a(methodWriter, 184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;"), fieldInfo.name, "_asm")));
                    Label label6 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str7, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(160, label6);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                    methodWriter.visitLabel(label6);
                } else if (cls3 == Double.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    methodWriter.visitVarInsn(57, context.var(a.a(b.a(methodWriter, 182, JSONLexerBase, "scanDouble", "(C)D"), fieldInfo.name, "_asm"), 2));
                } else if (cls3 == Double.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    String str8 = JSONLexerBase;
                    methodWriter.visitMethodInsn(182, str8, "scanDouble", "(C)D");
                    methodWriter.visitVarInsn(58, context.var(a.a(b.a(methodWriter, 184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;"), fieldInfo.name, "_asm")));
                    Label label7 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(180, str8, "matchStat", "I");
                    methodWriter.visitLdcInsn(5);
                    methodWriter.visitJumpInsn(160, label7);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                    methodWriter.visitLabel(label7);
                } else if (cls3 == Character.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    methodWriter.visitMethodInsn(182, JSONLexerBase, "scanString", "(C)Ljava/lang/String;");
                    methodWriter.visitInsn(3);
                    methodWriter.visitVarInsn(54, context.var(a.a(b.a(methodWriter, 182, "java/lang/String", "charAt", "(I)C"), fieldInfo.name, "_asm")));
                } else if (cls3 == String.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    methodWriter.visitVarInsn(58, context.var(a.a(b.a(methodWriter, 182, JSONLexerBase, "scanString", "(C)Ljava/lang/String;"), fieldInfo.name, "_asm")));
                } else if (cls3 == BigDecimal.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    methodWriter.visitVarInsn(58, context.var(a.a(b.a(methodWriter, 182, JSONLexerBase, "scanDecimal", "(C)Ljava/math/BigDecimal;"), fieldInfo.name, "_asm")));
                } else if (cls3 == Date.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    methodWriter.visitVarInsn(58, context.var(a.a(b.a(methodWriter, 182, JSONLexerBase, "scanDate", "(C)Ljava/util/Date;"), fieldInfo.name, "_asm")));
                } else if (cls3 == UUID.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i5);
                    methodWriter.visitVarInsn(58, context.var(a.a(b.a(methodWriter, 182, JSONLexerBase, "scanUUID", "(C)Ljava/util/UUID;"), fieldInfo.name, "_asm")));
                } else {
                    if (cls3.isEnum()) {
                        Label label8 = new Label();
                        Label label9 = new Label();
                        Label label10 = new Label();
                        Label label11 = new Label();
                        cls = cls2;
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        String str9 = JSONLexerBase;
                        methodWriter.visitMethodInsn(182, str9, "getCurrent", "()C");
                        methodWriter.visitInsn(89);
                        methodWriter.visitVarInsn(54, context.var("ch"));
                        methodWriter.visitLdcInsn(110);
                        methodWriter.visitJumpInsn(159, label11);
                        methodWriter.visitVarInsn(21, context.var("ch"));
                        methodWriter.visitLdcInsn(34);
                        methodWriter.visitJumpInsn(160, label8);
                        methodWriter.visitLabel(label11);
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitLdcInsn(Type.getType(ASMUtils.desc(cls3)));
                        methodWriter.visitVarInsn(25, 1);
                        String str10 = DefaultJSONParser;
                        StringBuilder sbA4 = ko4.a("()");
                        sbA4.append(ASMUtils.desc((Class<?>) SymbolTable.class));
                        methodWriter.visitMethodInsn(182, str10, "getSymbolTable", sbA4.toString());
                        methodWriter.visitVarInsn(16, i5);
                        methodWriter.visitMethodInsn(182, str9, "scanEnum", "(Ljava/lang/Class;" + ASMUtils.desc((Class<?>) SymbolTable.class) + "C)Ljava/lang/Enum;");
                        methodWriter.visitJumpInsn(167, label10);
                        methodWriter.visitLabel(label8);
                        methodWriter.visitVarInsn(21, context.var("ch"));
                        methodWriter.visitLdcInsn(48);
                        methodWriter.visitJumpInsn(161, label9);
                        methodWriter.visitVarInsn(21, context.var("ch"));
                        methodWriter.visitLdcInsn(57);
                        methodWriter.visitJumpInsn(163, label9);
                        _getFieldDeser(context, methodWriter, fieldInfo);
                        methodWriter.visitTypeInsn(192, ASMUtils.type(EnumDeserializer.class));
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitVarInsn(16, i5);
                        methodWriter.visitMethodInsn(182, str9, "scanInt", "(C)I");
                        methodWriter.visitMethodInsn(182, ASMUtils.type(EnumDeserializer.class), "valueOf", "(I)Ljava/lang/Enum;");
                        methodWriter.visitJumpInsn(167, label10);
                        methodWriter.visitLabel(label9);
                        methodWriter.visitVarInsn(25, 0);
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitVarInsn(16, i5);
                        methodWriter.visitMethodInsn(182, ASMUtils.type(cls), "scanEnum", com.bouncycastle.math.a.a("(L", str9, ";C)Ljava/lang/Enum;"));
                        methodWriter.visitLabel(label10);
                        methodWriter.visitTypeInsn(192, ASMUtils.type(cls3));
                        methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                    } else {
                        cls = cls2;
                        if (Collection.class.isAssignableFrom(cls3)) {
                            Class<?> collectionItemClass = TypeUtils.getCollectionItemClass(type);
                            if (collectionItemClass == String.class) {
                                if (cls3 == List.class || cls3 == Collections.class || cls3 == ArrayList.class) {
                                    methodWriter.visitTypeInsn(187, ASMUtils.type(ArrayList.class));
                                    methodWriter.visitInsn(89);
                                    methodWriter.visitMethodInsn(183, ASMUtils.type(ArrayList.class), "<init>", "()V");
                                } else {
                                    methodWriter.visitLdcInsn(Type.getType(ASMUtils.desc(cls3)));
                                    methodWriter.visitMethodInsn(184, ASMUtils.type(TypeUtils.class), "createCollection", "(Ljava/lang/Class;)Ljava/util/Collection;");
                                }
                                methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitVarInsn(25, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                                methodWriter.visitVarInsn(16, i5);
                                String str11 = JSONLexerBase;
                                methodWriter.visitMethodInsn(182, str11, "scanStringArray", "(Ljava/util/Collection;C)V");
                                Label label12 = new Label();
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitFieldInsn(180, str11, "matchStat", "I");
                                methodWriter.visitLdcInsn(5);
                                methodWriter.visitJumpInsn(160, label12);
                                methodWriter.visitInsn(1);
                                methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                                methodWriter.visitLabel(label12);
                            } else {
                                Label label13 = new Label();
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                String str12 = JSONLexerBase;
                                methodWriter.visitMethodInsn(182, str12, "token", "()I");
                                methodWriter.visitVarInsn(54, context.var("token"));
                                methodWriter.visitVarInsn(21, context.var("token"));
                                int i8 = i7 == 0 ? 14 : 16;
                                methodWriter.visitLdcInsn(Integer.valueOf(i8));
                                methodWriter.visitJumpInsn(159, label13);
                                methodWriter.visitVarInsn(25, 1);
                                methodWriter.visitLdcInsn(Integer.valueOf(i8));
                                String str13 = DefaultJSONParser;
                                methodWriter.visitMethodInsn(182, str13, "throwException", "(I)V");
                                methodWriter.visitLabel(label13);
                                Label label14 = new Label();
                                Label label15 = new Label();
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitMethodInsn(182, str12, "getCurrent", "()C");
                                methodWriter.visitVarInsn(16, 91);
                                methodWriter.visitJumpInsn(160, label14);
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitMethodInsn(182, str12, "next", "()C");
                                methodWriter.visitInsn(87);
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitLdcInsn(14);
                                methodWriter.visitMethodInsn(182, str12, "setToken", "(I)V");
                                methodWriter.visitJumpInsn(167, label15);
                                methodWriter.visitLabel(label14);
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitLdcInsn(14);
                                methodWriter.visitMethodInsn(182, str12, "nextToken", "(I)V");
                                methodWriter.visitLabel(label15);
                                _newCollection(methodWriter, cls3, i7, false);
                                methodWriter.visitInsn(89);
                                methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                                _getCollectionFieldItemDeser(context, methodWriter, fieldInfo, collectionItemClass);
                                methodWriter.visitVarInsn(25, 1);
                                methodWriter.visitLdcInsn(Type.getType(ASMUtils.desc(collectionItemClass)));
                                methodWriter.visitVarInsn(25, 3);
                                String strType2 = ASMUtils.type(cls);
                                StringBuilder sbA5 = ko4.a("(Ljava/util/Collection;");
                                sbA5.append(ASMUtils.desc((Class<?>) ObjectDeserializer.class));
                                sbA5.append("L");
                                sbA5.append(str13);
                                sbA5.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)V");
                                methodWriter.visitMethodInsn(184, strType2, "parseArray", sbA5.toString());
                                i = i7;
                                i2 = i6;
                                fieldInfoArr = fieldInfoArr3;
                            }
                        } else if (cls3.isArray()) {
                            methodWriter.visitVarInsn(25, context.var("lexer"));
                            methodWriter.visitLdcInsn(14);
                            methodWriter.visitMethodInsn(182, JSONLexerBase, "nextToken", "(I)V");
                            methodWriter.visitVarInsn(25, 1);
                            methodWriter.visitVarInsn(25, 0);
                            methodWriter.visitLdcInsn(Integer.valueOf(i7));
                            methodWriter.visitMethodInsn(182, ASMUtils.type(cls), "getFieldType", "(I)Ljava/lang/reflect/Type;");
                            methodWriter.visitMethodInsn(182, DefaultJSONParser, "parseObject", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;");
                            methodWriter.visitTypeInsn(192, ASMUtils.type(cls3));
                            methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                            i = i7;
                            i2 = i6;
                            fieldInfoArr = fieldInfoArr3;
                        } else {
                            Label label16 = new Label();
                            Label label17 = new Label();
                            if (cls3 == Date.class) {
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                String str14 = JSONLexerBase;
                                methodWriter.visitMethodInsn(182, str14, "getCurrent", "()C");
                                methodWriter.visitLdcInsn(49);
                                methodWriter.visitJumpInsn(160, label16);
                                methodWriter.visitTypeInsn(187, ASMUtils.type(Date.class));
                                methodWriter.visitInsn(89);
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                i3 = 16;
                                methodWriter.visitVarInsn(16, i5);
                                methodWriter.visitMethodInsn(182, str14, "scanLong", "(C)J");
                                methodWriter.visitMethodInsn(183, ASMUtils.type(Date.class), "<init>", "(J)V");
                                methodWriter.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                                methodWriter.visitJumpInsn(167, label17);
                            } else {
                                i3 = 16;
                            }
                            methodWriter.visitLabel(label16);
                            _quickNextToken(context, methodWriter, 14);
                            i = i7;
                            i2 = i6;
                            fieldInfoArr = fieldInfoArr3;
                            _deserObject(context, methodWriter, fieldInfo, cls3, i);
                            methodWriter.visitVarInsn(25, context.var("lexer"));
                            methodWriter.visitMethodInsn(182, JSONLexerBase, "token", "()I");
                            methodWriter.visitLdcInsn(15);
                            methodWriter.visitJumpInsn(159, label17);
                            methodWriter.visitVarInsn(25, 0);
                            methodWriter.visitVarInsn(25, context.var("lexer"));
                            if (z2) {
                                methodWriter.visitLdcInsn(15);
                            } else {
                                methodWriter.visitLdcInsn(Integer.valueOf(i3));
                            }
                            String strType3 = ASMUtils.type(cls);
                            StringBuilder sbA6 = ko4.a("(");
                            sbA6.append(ASMUtils.desc((Class<?>) JSONLexer.class));
                            sbA6.append("I)V");
                            methodWriter.visitMethodInsn(183, strType3, "check", sbA6.toString());
                            methodWriter.visitLabel(label17);
                        }
                    }
                    i2 = i6;
                    fieldInfoArr = fieldInfoArr3;
                    i = i7;
                }
                cls = cls2;
                i2 = i6;
                fieldInfoArr = fieldInfoArr3;
                i = i7;
            }
            i4 = i + 1;
            length = i2;
            fieldInfoArr2 = fieldInfoArr;
            cls2 = cls;
        }
        _batchSet(context, methodWriter, false);
        Label label18 = new Label();
        Label label19 = new Label();
        Label label20 = new Label();
        Label label21 = new Label();
        methodWriter.visitVarInsn(25, context.var("lexer"));
        String str15 = JSONLexerBase;
        methodWriter.visitMethodInsn(182, str15, "getCurrent", "()C");
        methodWriter.visitInsn(89);
        methodWriter.visitVarInsn(54, context.var("ch"));
        methodWriter.visitVarInsn(16, 44);
        methodWriter.visitJumpInsn(160, label19);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitMethodInsn(182, str15, "next", "()C");
        methodWriter.visitInsn(87);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(16);
        methodWriter.visitMethodInsn(182, str15, "setToken", "(I)V");
        methodWriter.visitJumpInsn(167, label21);
        methodWriter.visitLabel(label19);
        methodWriter.visitVarInsn(21, context.var("ch"));
        methodWriter.visitVarInsn(16, 93);
        methodWriter.visitJumpInsn(160, label20);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitMethodInsn(182, str15, "next", "()C");
        methodWriter.visitInsn(87);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(15);
        methodWriter.visitMethodInsn(182, str15, "setToken", "(I)V");
        methodWriter.visitJumpInsn(167, label21);
        methodWriter.visitLabel(label20);
        methodWriter.visitVarInsn(21, context.var("ch"));
        methodWriter.visitVarInsn(16, 26);
        methodWriter.visitJumpInsn(160, label18);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitMethodInsn(182, str15, "next", "()C");
        methodWriter.visitInsn(87);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(20);
        methodWriter.visitMethodInsn(182, str15, "setToken", "(I)V");
        methodWriter.visitJumpInsn(167, label21);
        methodWriter.visitLabel(label18);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(16);
        methodWriter.visitMethodInsn(182, str15, "nextToken", "(I)V");
        methodWriter.visitLabel(label21);
        methodWriter.visitVarInsn(25, context.var("instance"));
        methodWriter.visitInsn(176);
        methodWriter.visitMaxs(5, context.variantIndex);
        methodWriter.visitEnd();
    }

    private void _deserialze_list_obj(Context context, MethodVisitor methodVisitor, Label label, FieldInfo fieldInfo, Class<?> cls, Class<?> cls2, int i) {
        String str;
        String str2;
        String str3;
        Label label2;
        String str4;
        String str5;
        int i2;
        Label label3 = new Label();
        String str6 = JSONLexerBase;
        methodVisitor.visitMethodInsn(182, str6, "matchField", "([C)Z");
        methodVisitor.visitJumpInsn(153, label3);
        _setFlag(methodVisitor, context, i);
        Label label4 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str6, "token", "()I");
        methodVisitor.visitLdcInsn(8);
        methodVisitor.visitJumpInsn(160, label4);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(16);
        methodVisitor.visitMethodInsn(182, str6, "nextToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label3);
        methodVisitor.visitLabel(label4);
        Label label5 = new Label();
        Label label6 = new Label();
        Label label7 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str6, "token", "()I");
        methodVisitor.visitLdcInsn(21);
        methodVisitor.visitJumpInsn(160, label6);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(14);
        methodVisitor.visitMethodInsn(182, str6, "nextToken", "(I)V");
        _newCollection(methodVisitor, cls, i, true);
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label6);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str6, "token", "()I");
        methodVisitor.visitLdcInsn(14);
        methodVisitor.visitJumpInsn(159, label7);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str6, "token", "()I");
        methodVisitor.visitLdcInsn(12);
        methodVisitor.visitJumpInsn(160, label);
        _newCollection(methodVisitor, cls, i, false);
        methodVisitor.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
        _getCollectionFieldItemDeser(context, methodVisitor, fieldInfo, cls2);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls2)));
        methodVisitor.visitInsn(3);
        methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        String strType = ASMUtils.type(ObjectDeserializer.class);
        StringBuilder sbA = ko4.a("(L");
        String str7 = DefaultJSONParser;
        methodVisitor.visitMethodInsn(185, strType, "deserialze", a.a(sbA, str7, ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;"));
        methodVisitor.visitVarInsn(58, context.var("list_item_value"));
        methodVisitor.visitVarInsn(25, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
        methodVisitor.visitVarInsn(25, context.var("list_item_value"));
        if (cls.isInterface()) {
            str = "list_item_value";
            methodVisitor.visitMethodInsn(185, ASMUtils.type(cls), "add", "(Ljava/lang/Object;)Z");
        } else {
            str = "list_item_value";
            methodVisitor.visitMethodInsn(182, ASMUtils.type(cls), "add", "(Ljava/lang/Object;)Z");
        }
        methodVisitor.visitInsn(87);
        methodVisitor.visitJumpInsn(167, label3);
        methodVisitor.visitLabel(label7);
        _newCollection(methodVisitor, cls, i, false);
        methodVisitor.visitLabel(label5);
        methodVisitor.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
        boolean zIsPrimitive2 = ParserConfig.isPrimitive2(fieldInfo.fieldClass);
        _getCollectionFieldItemDeser(context, methodVisitor, fieldInfo, cls2);
        if (zIsPrimitive2) {
            methodVisitor.visitMethodInsn(185, ASMUtils.type(ObjectDeserializer.class), "getFastMatchToken", "()I");
            methodVisitor.visitVarInsn(54, context.var("fastMatchToken"));
            str3 = "lexer";
            methodVisitor.visitVarInsn(25, context.var(str3));
            methodVisitor.visitVarInsn(21, context.var("fastMatchToken"));
            str2 = str6;
            label2 = label3;
            str4 = "(I)V";
            methodVisitor.visitMethodInsn(182, str2, "nextToken", str4);
        } else {
            str2 = str6;
            str3 = "lexer";
            label2 = label3;
            str4 = "(I)V";
            methodVisitor.visitInsn(87);
            methodVisitor.visitLdcInsn(12);
            methodVisitor.visitVarInsn(54, context.var("fastMatchToken"));
            _quickNextToken(context, methodVisitor, 12);
        }
        methodVisitor.visitVarInsn(25, 1);
        String str8 = str4;
        methodVisitor.visitMethodInsn(182, str7, "getContext", "()" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitVarInsn(58, context.var("listContext"));
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
        methodVisitor.visitLdcInsn(fieldInfo.name);
        methodVisitor.visitMethodInsn(182, str7, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitInsn(87);
        Label label8 = new Label();
        Label label9 = new Label();
        methodVisitor.visitInsn(3);
        methodVisitor.visitVarInsn(54, context.var(bt.aA));
        methodVisitor.visitLabel(label8);
        methodVisitor.visitVarInsn(25, context.var(str3));
        methodVisitor.visitMethodInsn(182, str2, "token", "()I");
        methodVisitor.visitLdcInsn(15);
        methodVisitor.visitJumpInsn(159, label9);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo.name, "_asm_list_item_deser__"), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls2)));
        methodVisitor.visitVarInsn(21, context.var(bt.aA));
        methodVisitor.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        methodVisitor.visitMethodInsn(185, ASMUtils.type(ObjectDeserializer.class), "deserialze", com.bouncycastle.math.a.a("(L", str7, ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;"));
        String str9 = str;
        methodVisitor.visitVarInsn(58, context.var(str9));
        methodVisitor.visitIincInsn(context.var(bt.aA), 1);
        methodVisitor.visitVarInsn(25, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
        methodVisitor.visitVarInsn(25, context.var(str9));
        if (cls.isInterface()) {
            methodVisitor.visitMethodInsn(185, ASMUtils.type(cls), "add", "(Ljava/lang/Object;)Z");
        } else {
            methodVisitor.visitMethodInsn(182, ASMUtils.type(cls), "add", "(Ljava/lang/Object;)Z");
        }
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
        methodVisitor.visitMethodInsn(182, str7, "checkListResolve", "(Ljava/util/Collection;)V");
        methodVisitor.visitVarInsn(25, context.var(str3));
        methodVisitor.visitMethodInsn(182, str2, "token", "()I");
        methodVisitor.visitLdcInsn(16);
        methodVisitor.visitJumpInsn(160, label8);
        if (zIsPrimitive2) {
            methodVisitor.visitVarInsn(25, context.var(str3));
            methodVisitor.visitVarInsn(21, context.var("fastMatchToken"));
            methodVisitor.visitMethodInsn(182, str2, "nextToken", str8);
            i2 = 167;
            str5 = str7;
        } else {
            str5 = str7;
            _quickNextToken(context, methodVisitor, 12);
            i2 = 167;
        }
        methodVisitor.visitJumpInsn(i2, label8);
        methodVisitor.visitLabel(label9);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, context.var("listContext"));
        methodVisitor.visitMethodInsn(182, str5, "setContext", "(" + ASMUtils.desc((Class<?>) ParseContext.class) + ")V");
        methodVisitor.visitVarInsn(25, context.var(str3));
        methodVisitor.visitMethodInsn(182, str2, "token", "()I");
        methodVisitor.visitLdcInsn(15);
        methodVisitor.visitJumpInsn(160, label);
        _quickNextTokenComma(context, methodVisitor);
        methodVisitor.visitLabel(label2);
    }

    private void _deserialze_obj(Context context, MethodVisitor methodVisitor, Label label, FieldInfo fieldInfo, Class<?> cls, int i) {
        Label label2 = new Label();
        Label label3 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo.name, "_asm_prefix__"), "[C");
        methodVisitor.visitMethodInsn(182, JSONLexerBase, "matchField", "([C)Z");
        methodVisitor.visitJumpInsn(154, label2);
        methodVisitor.visitInsn(1);
        methodVisitor.visitVarInsn(58, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
        methodVisitor.visitJumpInsn(167, label3);
        methodVisitor.visitLabel(label2);
        _setFlag(methodVisitor, context, i);
        methodVisitor.visitVarInsn(21, context.var("matchedCount"));
        methodVisitor.visitInsn(4);
        methodVisitor.visitInsn(96);
        methodVisitor.visitVarInsn(54, context.var("matchedCount"));
        _deserObject(context, methodVisitor, fieldInfo, cls, i);
        methodVisitor.visitVarInsn(25, 1);
        String str = DefaultJSONParser;
        methodVisitor.visitMethodInsn(182, str, "getResolveStatus", "()I");
        methodVisitor.visitLdcInsn(1);
        methodVisitor.visitJumpInsn(160, label3);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitMethodInsn(182, str, "getLastResolveTask", "()" + ASMUtils.desc((Class<?>) DefaultJSONParser.ResolveTask.class));
        methodVisitor.visitVarInsn(58, context.var("resolveTask"));
        methodVisitor.visitVarInsn(25, context.var("resolveTask"));
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitMethodInsn(182, str, "getContext", "()" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitFieldInsn(181, ASMUtils.type(DefaultJSONParser.ResolveTask.class), "ownerContext", ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitVarInsn(25, context.var("resolveTask"));
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitLdcInsn(fieldInfo.name);
        String strType = ASMUtils.type(JavaBeanDeserializer.class);
        StringBuilder sbA = ko4.a("(Ljava/lang/String;)");
        sbA.append(ASMUtils.desc((Class<?>) FieldDeserializer.class));
        methodVisitor.visitMethodInsn(182, strType, "getFieldDeserializer", sbA.toString());
        methodVisitor.visitFieldInsn(181, ASMUtils.type(DefaultJSONParser.ResolveTask.class), "fieldDeserializer", ASMUtils.desc((Class<?>) FieldDeserializer.class));
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(0);
        methodVisitor.visitMethodInsn(182, str, "setResolveStatus", "(I)V");
        methodVisitor.visitLabel(label3);
    }

    private void _getCollectionFieldItemDeser(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo, Class<?> cls) {
        Label label = new Label();
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo.name, "_asm_list_item_deser__"), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitJumpInsn(199, label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        String str = DefaultJSONParser;
        StringBuilder sbA = ko4.a("()");
        sbA.append(ASMUtils.desc((Class<?>) ParserConfig.class));
        methodVisitor.visitMethodInsn(182, str, "getConfig", sbA.toString());
        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls)));
        String strType = ASMUtils.type(ParserConfig.class);
        StringBuilder sbA2 = ko4.a("(Ljava/lang/reflect/Type;)");
        sbA2.append(ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitMethodInsn(182, strType, "getDeserializer", sbA2.toString());
        methodVisitor.visitFieldInsn(181, context.className, a.a(new StringBuilder(), fieldInfo.name, "_asm_list_item_deser__"), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo.name, "_asm_list_item_deser__"), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
    }

    private void _getFieldDeser(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
        Label label = new Label();
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo.name, "_asm_deser__"), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitJumpInsn(199, label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        String str = DefaultJSONParser;
        StringBuilder sbA = ko4.a("()");
        sbA.append(ASMUtils.desc((Class<?>) ParserConfig.class));
        methodVisitor.visitMethodInsn(182, str, "getConfig", sbA.toString());
        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
        String strType = ASMUtils.type(ParserConfig.class);
        StringBuilder sbA2 = ko4.a("(Ljava/lang/reflect/Type;)");
        sbA2.append(ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitMethodInsn(182, strType, "getDeserializer", sbA2.toString());
        methodVisitor.visitFieldInsn(181, context.className, a.a(new StringBuilder(), fieldInfo.name, "_asm_deser__"), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(180, context.className, a.a(new StringBuilder(), fieldInfo.name, "_asm_deser__"), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
    }

    private void _init(ClassWriter classWriter, Context context) {
        int length = context.fieldInfoList.length;
        for (int i = 0; i < length; i++) {
            new FieldWriter(classWriter, 1, a.a(new StringBuilder(), context.fieldInfoList[i].name, "_asm_prefix__"), "[C").visitEnd();
        }
        int length2 = context.fieldInfoList.length;
        for (int i2 = 0; i2 < length2; i2++) {
            FieldInfo fieldInfo = context.fieldInfoList[i2];
            Class<?> cls = fieldInfo.fieldClass;
            if (!cls.isPrimitive()) {
                if (Collection.class.isAssignableFrom(cls)) {
                    new FieldWriter(classWriter, 1, a.a(new StringBuilder(), fieldInfo.name, "_asm_list_item_deser__"), ASMUtils.desc((Class<?>) ObjectDeserializer.class)).visitEnd();
                } else {
                    new FieldWriter(classWriter, 1, a.a(new StringBuilder(), fieldInfo.name, "_asm_deser__"), ASMUtils.desc((Class<?>) ObjectDeserializer.class)).visitEnd();
                }
            }
        }
        StringBuilder sbA = ko4.a("(");
        sbA.append(ASMUtils.desc((Class<?>) ParserConfig.class));
        sbA.append(ASMUtils.desc((Class<?>) JavaBeanInfo.class));
        sbA.append(")V");
        MethodWriter methodWriter = new MethodWriter(classWriter, 1, "<init>", sbA.toString(), null, null);
        methodWriter.visitVarInsn(25, 0);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, 2);
        String strType = ASMUtils.type(JavaBeanDeserializer.class);
        StringBuilder sbA2 = ko4.a("(");
        sbA2.append(ASMUtils.desc((Class<?>) ParserConfig.class));
        sbA2.append(ASMUtils.desc((Class<?>) JavaBeanInfo.class));
        sbA2.append(")V");
        methodWriter.visitMethodInsn(183, strType, "<init>", sbA2.toString());
        int length3 = context.fieldInfoList.length;
        for (int i3 = 0; i3 < length3; i3++) {
            FieldInfo fieldInfo2 = context.fieldInfoList[i3];
            methodWriter.visitVarInsn(25, 0);
            methodWriter.visitLdcInsn("\"" + fieldInfo2.name + "\":");
            methodWriter.visitMethodInsn(182, "java/lang/String", "toCharArray", "()[C");
            methodWriter.visitFieldInsn(181, context.className, a.a(new StringBuilder(), fieldInfo2.name, "_asm_prefix__"), "[C");
        }
        methodWriter.visitInsn(177);
        methodWriter.visitMaxs(4, 4);
        methodWriter.visitEnd();
    }

    private void _isFlag(MethodVisitor methodVisitor, Context context, int i, Label label) {
        StringBuilder sbA = ko4.a("_asm_flag_");
        sbA.append(i / 32);
        methodVisitor.visitVarInsn(21, context.var(sbA.toString()));
        methodVisitor.visitLdcInsn(Integer.valueOf(1 << i));
        methodVisitor.visitInsn(126);
        methodVisitor.visitJumpInsn(153, label);
    }

    private void _loadAndSet(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
        Class<?> cls = fieldInfo.fieldClass;
        java.lang.reflect.Type type = fieldInfo.fieldType;
        if (cls == Boolean.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(21, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE || cls == Character.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(21, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls == Long.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(22, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm"), 2));
            if (fieldInfo.method == null) {
                methodVisitor.visitFieldInsn(181, ASMUtils.type(fieldInfo.declaringClass), fieldInfo.field.getName(), ASMUtils.desc(fieldInfo.fieldClass));
                return;
            }
            methodVisitor.visitMethodInsn(182, ASMUtils.type(context.getInstClass()), fieldInfo.method.getName(), ASMUtils.desc(fieldInfo.method));
            if (fieldInfo.method.getReturnType().equals(Void.TYPE)) {
                return;
            }
            methodVisitor.visitInsn(87);
            return;
        }
        if (cls == Float.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(23, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls == Double.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(24, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm"), 2));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls == String.class) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(25, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls.isEnum()) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(25, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
            _set(context, methodVisitor, fieldInfo);
        } else if (!Collection.class.isAssignableFrom(cls)) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(25, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
            _set(context, methodVisitor, fieldInfo);
        } else {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            if (TypeUtils.getCollectionItemClass(type) == String.class) {
                methodVisitor.visitVarInsn(25, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
                methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
            } else {
                methodVisitor.visitVarInsn(25, context.var(a.a(new StringBuilder(), fieldInfo.name, "_asm")));
            }
            _set(context, methodVisitor, fieldInfo);
        }
    }

    private void _newCollection(MethodVisitor methodVisitor, Class<?> cls, int i, boolean z) {
        if (cls.isAssignableFrom(ArrayList.class) && !z) {
            methodVisitor.visitTypeInsn(187, "java/util/ArrayList");
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, "java/util/ArrayList", "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedList.class) && !z) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(LinkedList.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(LinkedList.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(HashSet.class)) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(HashSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(HashSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(TreeSet.class)) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(TreeSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(TreeSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedHashSet.class)) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(LinkedHashSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(LinkedHashSet.class), "<init>", "()V");
        } else if (z) {
            methodVisitor.visitTypeInsn(187, ASMUtils.type(HashSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ASMUtils.type(HashSet.class), "<init>", "()V");
        } else {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitLdcInsn(Integer.valueOf(i));
            methodVisitor.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            methodVisitor.visitMethodInsn(184, ASMUtils.type(TypeUtils.class), "createCollection", "(Ljava/lang/reflect/Type;)Ljava/util/Collection;");
        }
        methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
    }

    private void _quickNextToken(Context context, MethodVisitor methodVisitor, int i) {
        Label label = new Label();
        Label label2 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        String str = JSONLexerBase;
        methodVisitor.visitMethodInsn(182, str, "getCurrent", "()C");
        if (i == 12) {
            methodVisitor.visitVarInsn(16, 123);
        } else {
            if (i != 14) {
                throw new IllegalStateException();
            }
            methodVisitor.visitVarInsn(16, 91);
        }
        methodVisitor.visitJumpInsn(160, label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(Integer.valueOf(i));
        methodVisitor.visitMethodInsn(182, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label2);
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(Integer.valueOf(i));
        methodVisitor.visitMethodInsn(182, str, "nextToken", "(I)V");
        methodVisitor.visitLabel(label2);
    }

    private void _quickNextTokenComma(Context context, MethodVisitor methodVisitor) {
        Label label = new Label();
        Label label2 = new Label();
        Label label3 = new Label();
        Label label4 = new Label();
        Label label5 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        String str = JSONLexerBase;
        methodVisitor.visitMethodInsn(182, str, "getCurrent", "()C");
        methodVisitor.visitInsn(89);
        methodVisitor.visitVarInsn(54, context.var("ch"));
        methodVisitor.visitVarInsn(16, 44);
        methodVisitor.visitJumpInsn(160, label2);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(16);
        methodVisitor.visitMethodInsn(182, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label2);
        methodVisitor.visitVarInsn(21, context.var("ch"));
        methodVisitor.visitVarInsn(16, 125);
        methodVisitor.visitJumpInsn(160, label3);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(13);
        methodVisitor.visitMethodInsn(182, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label3);
        methodVisitor.visitVarInsn(21, context.var("ch"));
        methodVisitor.visitVarInsn(16, 93);
        methodVisitor.visitJumpInsn(160, label4);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(15);
        methodVisitor.visitMethodInsn(182, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label4);
        methodVisitor.visitVarInsn(21, context.var("ch"));
        methodVisitor.visitVarInsn(16, 26);
        methodVisitor.visitJumpInsn(160, label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(20);
        methodVisitor.visitMethodInsn(182, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(182, str, "nextToken", "()V");
        methodVisitor.visitLabel(label5);
    }

    private void _set(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
        Method method = fieldInfo.method;
        if (method == null) {
            methodVisitor.visitFieldInsn(181, ASMUtils.type(fieldInfo.declaringClass), fieldInfo.field.getName(), ASMUtils.desc(fieldInfo.fieldClass));
            return;
        }
        methodVisitor.visitMethodInsn(method.getDeclaringClass().isInterface() ? 185 : 182, ASMUtils.type(fieldInfo.declaringClass), method.getName(), ASMUtils.desc(method));
        if (fieldInfo.method.getReturnType().equals(Void.TYPE)) {
            return;
        }
        methodVisitor.visitInsn(87);
    }

    private void _setContext(Context context, MethodVisitor methodVisitor) {
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, context.var(f.X));
        String str = DefaultJSONParser;
        StringBuilder sbA = ko4.a("(");
        sbA.append(ASMUtils.desc((Class<?>) ParseContext.class));
        sbA.append(")V");
        methodVisitor.visitMethodInsn(182, str, "setContext", sbA.toString());
        Label label = new Label();
        methodVisitor.visitVarInsn(25, context.var("childContext"));
        methodVisitor.visitJumpInsn(198, label);
        methodVisitor.visitVarInsn(25, context.var("childContext"));
        methodVisitor.visitVarInsn(25, context.var("instance"));
        methodVisitor.visitFieldInsn(181, ASMUtils.type(ParseContext.class), "object", "Ljava/lang/Object;");
        methodVisitor.visitLabel(label);
    }

    private void _setFlag(MethodVisitor methodVisitor, Context context, int i) {
        StringBuilder sbA = ko4.a("_asm_flag_");
        sbA.append(i / 32);
        String string = sbA.toString();
        methodVisitor.visitVarInsn(21, context.var(string));
        methodVisitor.visitLdcInsn(Integer.valueOf(1 << i));
        methodVisitor.visitInsn(128);
        methodVisitor.visitVarInsn(54, context.var(string));
    }

    private void defineVarLexer(Context context, MethodVisitor methodVisitor) {
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitFieldInsn(180, DefaultJSONParser, "lexer", ASMUtils.desc((Class<?>) JSONLexer.class));
        methodVisitor.visitTypeInsn(192, JSONLexerBase);
        methodVisitor.visitVarInsn(58, context.var("lexer"));
    }

    public ObjectDeserializer createJavaBeanDeserializer(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo) {
        String strA;
        Class<?> cls = javaBeanInfo.clazz;
        if (cls.isPrimitive()) {
            StringBuilder sbA = ko4.a("not support type :");
            sbA.append(cls.getName());
            throw new IllegalArgumentException(sbA.toString());
        }
        StringBuilder sbA2 = ko4.a("FastjsonASMDeserializer_");
        sbA2.append(this.seed.incrementAndGet());
        sbA2.append(HXBridgeUtil.UNDERLINE_STR);
        sbA2.append(cls.getSimpleName());
        String string = sbA2.toString();
        Package r1 = ASMDeserializerFactory.class.getPackage();
        if (r1 != null) {
            String name = r1.getName();
            String str = name.replace('.', '/') + HXBridgeUtil.SPLIT_MARK + string;
            strA = com.bouncycastle.math.a.a(name, ".", string);
            string = str;
        } else {
            strA = string;
        }
        ClassWriter classWriter = new ClassWriter();
        classWriter.visit(49, 33, string, ASMUtils.type(JavaBeanDeserializer.class), null);
        _init(classWriter, new Context(string, parserConfig, javaBeanInfo, 3));
        _createInstance(classWriter, new Context(string, parserConfig, javaBeanInfo, 3));
        _deserialze(classWriter, new Context(string, parserConfig, javaBeanInfo, 5));
        _deserialzeArrayMapping(classWriter, new Context(string, parserConfig, javaBeanInfo, 4));
        byte[] byteArray = classWriter.toByteArray();
        return (ObjectDeserializer) this.classLoader.defineClassPublic(strA, byteArray, 0, byteArray.length).getConstructor(ParserConfig.class, JavaBeanInfo.class).newInstance(parserConfig, javaBeanInfo);
    }

    private void _batchSet(Context context, MethodVisitor methodVisitor, boolean z) {
        int length = context.fieldInfoList.length;
        for (int i = 0; i < length; i++) {
            Label label = new Label();
            if (z) {
                _isFlag(methodVisitor, context, i, label);
            }
            _loadAndSet(context, methodVisitor, context.fieldInfoList[i]);
            if (z) {
                methodVisitor.visitLabel(label);
            }
        }
    }

    public static class Context {
        public static final int fieldName = 3;
        public static final int parser = 1;
        public static final int type = 2;
        private final JavaBeanInfo beanInfo;
        private final String className;
        private final Class<?> clazz;
        private FieldInfo[] fieldInfoList;
        private int variantIndex;
        private final Map<String, Integer> variants = new HashMap();

        public Context(String str, ParserConfig parserConfig, JavaBeanInfo javaBeanInfo, int i) {
            this.variantIndex = -1;
            this.className = str;
            this.clazz = javaBeanInfo.clazz;
            this.variantIndex = i;
            this.beanInfo = javaBeanInfo;
            this.fieldInfoList = javaBeanInfo.fields;
        }

        public Class<?> getInstClass() {
            Class<?> cls = this.beanInfo.builderClass;
            return cls == null ? this.clazz : cls;
        }

        public int var(String str, int i) {
            if (this.variants.get(str) == null) {
                this.variants.put(str, Integer.valueOf(this.variantIndex));
                this.variantIndex += i;
            }
            return this.variants.get(str).intValue();
        }

        public int var(String str) {
            if (this.variants.get(str) == null) {
                Map<String, Integer> map = this.variants;
                int i = this.variantIndex;
                this.variantIndex = i + 1;
                map.put(str, Integer.valueOf(i));
            }
            return this.variants.get(str).intValue();
        }
    }

    private void _createInstance(ClassWriter classWriter, Context context) {
        if (Modifier.isPublic(context.beanInfo.defaultConstructor.getModifiers())) {
            MethodWriter methodWriter = new MethodWriter(classWriter, 1, "createInstance", a.a(ko4.a("(L"), DefaultJSONParser, ";Ljava/lang/reflect/Type;)Ljava/lang/Object;"), null, null);
            methodWriter.visitTypeInsn(187, ASMUtils.type(context.getInstClass()));
            methodWriter.visitInsn(89);
            methodWriter.visitMethodInsn(183, ASMUtils.type(context.getInstClass()), "<init>", "()V");
            methodWriter.visitInsn(176);
            methodWriter.visitMaxs(3, 3);
            methodWriter.visitEnd();
        }
    }
}
