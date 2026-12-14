package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3590L {

    /* JADX INFO: renamed from: a */
    private static final char[] f14090a;

    static {
        char[] cArr = new char[80];
        f14090a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    private static void m14845a(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            char[] cArr = f14090a;
            int length = i10 > cArr.length ? cArr.length : i10;
            sb2.append(cArr, 0, length);
            i10 -= length;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m14846b(Object obj) {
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
        if (obj instanceof AbstractC3614f) {
            return obj.equals(AbstractC3614f.f14159b);
        }
        if (obj instanceof InterfaceC3588J) {
            return obj == ((InterfaceC3588J) obj).mo14844a();
        }
        return (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* JADX INFO: renamed from: c */
    private static String m14847c(String str) {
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
    static void m14848d(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m14848d(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m14848d(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m14845a(i10, sb2);
        sb2.append(m14847c(str));
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(AbstractC3611d0.m15077c((String) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC3614f) {
            sb2.append(": \"");
            sb2.append(AbstractC3611d0.m15075a((AbstractC3614f) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC3635t) {
            sb2.append(" {");
            m14849e((AbstractC3635t) obj, sb2, i10 + 2);
            sb2.append("\n");
            m14845a(i10, sb2);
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
        m14848d(sb2, i11, "key", entry.getKey());
        m14848d(sb2, i11, "value", entry.getValue());
        sb2.append("\n");
        m14845a(i10, sb2);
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
    private static void m14849e(InterfaceC3588J interfaceC3588J, StringBuilder sb2, int i10) {
        int i11;
        int i12;
        Method method;
        Method method2;
        Object objM15552z;
        boolean zBooleanValue;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC3588J.getClass().getDeclaredMethods();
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
                    m14848d(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), AbstractC3635t.m15552z(method4, interfaceC3588J, new Object[0]));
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
                                objM15552z = AbstractC3635t.m15552z(method, interfaceC3588J, new Object[0]);
                                if (method2 == null) {
                                    zBooleanValue = ((Boolean) AbstractC3635t.m15552z(method2, interfaceC3588J, new Object[0])).booleanValue();
                                } else if (m14846b(objM15552z)) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = true;
                                }
                                if (zBooleanValue) {
                                    m14848d(sb2, i10, strSubstring, objM15552z);
                                }
                            }
                        }
                    } else {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has" + strSubstring);
                        if (method != null) {
                            objM15552z = AbstractC3635t.m15552z(method, interfaceC3588J, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = ((Boolean) AbstractC3635t.m15552z(method2, interfaceC3588J, new Object[0])).booleanValue();
                            } else if (m14846b(objM15552z)) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                            if (zBooleanValue) {
                                m14848d(sb2, i10, strSubstring, objM15552z);
                            }
                        }
                    }
                }
            } else {
                m14848d(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), AbstractC3635t.m15552z(method3, interfaceC3588J, new Object[0]));
            }
            i11 = i12;
        }
        C3617g0 c3617g0 = ((AbstractC3635t) interfaceC3588J).unknownFields;
        if (c3617g0 != null) {
            c3617g0.m15206m(sb2, i10);
        }
    }

    /* JADX INFO: renamed from: f */
    static String m14850f(InterfaceC3588J interfaceC3588J, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        m14849e(interfaceC3588J, sb2, 0);
        return sb2.toString();
    }
}
