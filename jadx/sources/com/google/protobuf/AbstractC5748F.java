package com.google.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.protobuf.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5748F {

    /* JADX INFO: renamed from: a */
    private static final char[] f22201a;

    static {
        char[] cArr = new char[80];
        f22201a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    private static void m24496a(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            char[] cArr = f22201a;
            int length = i10 > cArr.length ? cArr.length : i10;
            sb2.append(cArr, 0, length);
            i10 -= length;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m24497b(Object obj) {
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == 0;
        }
        if (obj instanceof Float) {
            return Float.floatToRawIntBits(((Float) obj).floatValue()) == 0;
        }
        if (obj instanceof Double) {
            return Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0;
        }
        if (obj instanceof String) {
            return obj.equals("");
        }
        if (obj instanceof AbstractC5776e) {
            return obj.equals(AbstractC5776e.f22290b);
        }
        if (obj instanceof InterfaceC5746D) {
            return obj == ((InterfaceC5746D) obj).mo24495a();
        }
        return (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* JADX INFO: renamed from: c */
    private static String m24498c(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Character.toLowerCase(str.charAt(0)));
        for (int i10 = 1; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    static void m24499d(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m24499d(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m24499d(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m24496a(i10, sb2);
        sb2.append(m24498c(str));
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(AbstractC5764W.m24631c((String) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC5776e) {
            sb2.append(": \"");
            sb2.append(AbstractC5764W.m24629a((AbstractC5776e) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC5788p) {
            sb2.append(" {");
            m24500e((AbstractC5788p) obj, sb2, i10 + 2);
            sb2.append("\n");
            m24496a(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i11 = i10 + 2;
        m24499d(sb2, i11, "key", entry.getKey());
        m24499d(sb2, i11, "value", entry.getValue());
        sb2.append("\n");
        m24496a(i10, sb2);
        sb2.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0174  */
    /* JADX WARN: Code duplicated, block: B:66:0x0191  */
    /* JADX WARN: Code duplicated, block: B:68:0x0199  */
    /* JADX WARN: Code duplicated, block: B:70:0x019f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0174, please report this as an issue */
    /* JADX INFO: renamed from: e */
    private static void m24500e(InterfaceC5746D interfaceC5746D, StringBuilder sb2, int i10) {
        int i11;
        int i12;
        Method method;
        Method method2;
        Object objM24929r;
        boolean zBooleanValue;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC5746D.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i13 = 0;
        while (true) {
            i11 = 3;
            if (i13 >= length) {
                break;
            }
            Method method5 = declaredMethods[i13];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i13++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null) {
                i12 = i11;
            } else {
                i12 = i11;
                if (method4.getReturnType().equals(List.class)) {
                    m24499d(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), AbstractC5788p.m24929r(method4, interfaceC5746D, new Object[0]));
                }
                i11 = i12;
            }
            if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method3 = (Method) entry.getValue()) == null || !method3.getReturnType().equals(Map.class) || method3.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method3.getModifiers())) {
                if (hashSet.contains("set" + strSubstring)) {
                    if (strSubstring.endsWith("Bytes")) {
                        if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has" + strSubstring);
                            if (method != null) {
                                objM24929r = AbstractC5788p.m24929r(method, interfaceC5746D, new Object[0]);
                                if (method2 == null) {
                                    zBooleanValue = ((Boolean) AbstractC5788p.m24929r(method2, interfaceC5746D, new Object[0])).booleanValue();
                                } else if (m24497b(objM24929r)) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = true;
                                }
                                if (zBooleanValue) {
                                    m24499d(sb2, i10, strSubstring, objM24929r);
                                }
                            }
                        }
                    } else {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has" + strSubstring);
                        if (method != null) {
                            objM24929r = AbstractC5788p.m24929r(method, interfaceC5746D, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = ((Boolean) AbstractC5788p.m24929r(method2, interfaceC5746D, new Object[0])).booleanValue();
                            } else if (m24497b(objM24929r)) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                            if (zBooleanValue) {
                                m24499d(sb2, i10, strSubstring, objM24929r);
                            }
                        }
                    }
                }
            } else {
                m24499d(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), AbstractC5788p.m24929r(method3, interfaceC5746D, new Object[0]));
            }
            i11 = i12;
        }
        C5767Z c5767z = ((AbstractC5788p) interfaceC5746D).f22376c;
        if (c5767z != null) {
            c5767z.m24661k(sb2, i10);
        }
    }

    /* JADX INFO: renamed from: f */
    static String m24501f(InterfaceC5746D interfaceC5746D, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        m24500e(interfaceC5746D, sb2, 0);
        return sb2.toString();
    }
}
