package p069F8;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8005A;
import kotlin.jvm.internal.AbstractC8028j;
import kotlin.jvm.internal.InterfaceC8012H;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.EnumC8078r;
import kotlin.reflect.InterfaceC8063c;
import kotlin.reflect.InterfaceC8075o;
import kotlin.text.StringsKt;
import p034C9.AbstractC0367S;
import p034C9.InterfaceC0338B0;
import p081G8.AbstractC0812f;
import p105I8.AbstractC0989i;
import p105I8.EnumC0992l;
import p129K8.C1249c;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1541a;
import p153M8.InterfaceC1543c;
import p153M8.InterfaceC1548h;
import p201Q8.AbstractC2084e;
import p201Q8.C2081b;
import p201Q8.C2085f;
import p201Q8.C2090k;
import p201Q8.C2091l;
import p213R8.AbstractC2182f;
import p213R8.AbstractC2197u;
import p213R8.C2183g;
import p213R8.C2193q;
import p359d9.C6082z;
import p359d9.InterfaceC6080x;
import p386f9.C6515j;
import p386f9.C6520o;
import p410h9.AbstractC6766a;
import p410h9.C6773h;
import p410h9.C6774i;
import p410h9.InterfaceC6769d;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p462l8.C8206k;
import p474m9.InterfaceC8303p;
import p498o9.AbstractC8500k;
import p525q9.AbstractC8814g;
import p525q9.AbstractC8819l;
import p525q9.C8808a;
import p525q9.C8809b;
import p525q9.C8818k;
import p525q9.C8826s;
import p525q9.C8828u;
import p525q9.C8833z;
import p550s9.AbstractC9005e;
import p597w8.AbstractC9303a;
import p624y9.C9425K;
import p624y9.C9453n;
import p624y9.C9455p;

/* JADX INFO: renamed from: F8.j1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0719j1 {

    /* JADX INFO: renamed from: a */
    private static final C7919c f2332a = new C7919c("kotlin.jvm.JvmStatic");

    /* JADX INFO: renamed from: F8.j1$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2333a;

        static {
            int[] iArr = new int[EnumC0992l.values().length];
            try {
                iArr[EnumC0992l.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0992l.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0992l.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0992l.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0992l.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC0992l.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC0992l.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC0992l.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f2333a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private static final Object m2890a(C8809b c8809b, ClassLoader classLoader) {
        AbstractC0367S abstractC0367SM37745e;
        Class clsM2904o;
        C8833z c8833z = c8809b instanceof C8833z ? (C8833z) c8809b : null;
        if (c8833z == null || (abstractC0367SM37745e = c8833z.m37745e()) == null) {
            return null;
        }
        Iterable iterable = (Iterable) c8809b.mo37702b();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(m2908s((AbstractC8814g) it.next(), classLoader));
        }
        EnumC0992l enumC0992lM3719O = AbstractC0989i.m3719O(abstractC0367SM37745e);
        int i10 = 0;
        switch (enumC0992lM3719O == null ? -1 : a.f2333a[enumC0992lM3719O.ordinal()]) {
            case -1:
                if (!AbstractC0989i.m3729d0(abstractC0367SM37745e)) {
                    throw new IllegalStateException(("Not an array type: " + abstractC0367SM37745e).toString());
                }
                AbstractC0367S type = ((InterfaceC0338B0) CollectionsKt.m34248F0(abstractC0367SM37745e.mo1240J0())).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                InterfaceC1399h interfaceC1399hMo267q = type.mo1242L0().mo267q();
                InterfaceC1393e interfaceC1393e = interfaceC1399hMo267q instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo267q : null;
                if (interfaceC1393e == null) {
                    throw new IllegalStateException(("Not a class type: " + type).toString());
                }
                if (AbstractC0989i.m3751w0(type)) {
                    int size = ((List) c8809b.mo37702b()).size();
                    String[] strArr = new String[size];
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.String");
                        strArr[i10] = obj;
                        i10++;
                    }
                    return strArr;
                }
                if (AbstractC0989i.m3739m0(interfaceC1393e)) {
                    int size2 = ((List) c8809b.mo37702b()).size();
                    Class[] clsArr = new Class[size2];
                    while (i10 < size2) {
                        Object obj2 = arrayList.get(i10);
                        Intrinsics.m34620e(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                        clsArr[i10] = obj2;
                        i10++;
                    }
                    return clsArr;
                }
                C7918b c7918bM38596n = AbstractC9005e.m38596n(interfaceC1393e);
                if (c7918bM38596n == null || (clsM2904o = m2904o(classLoader, c7918bM38596n, 0, 4, null)) == null) {
                    return null;
                }
                Object objNewInstance = Array.newInstance((Class<?>) clsM2904o, ((List) c8809b.mo37702b()).size());
                Intrinsics.m34620e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                Object[] objArr = (Object[]) objNewInstance;
                int size3 = arrayList.size();
                while (i10 < size3) {
                    objArr[i10] = arrayList.get(i10);
                    i10++;
                }
                return objArr;
            case 0:
            default:
                throw new C8206k();
            case 1:
                int size4 = ((List) c8809b.mo37702b()).size();
                boolean[] zArr = new boolean[size4];
                while (i10 < size4) {
                    Object obj3 = arrayList.get(i10);
                    Intrinsics.m34620e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    zArr[i10] = ((Boolean) obj3).booleanValue();
                    i10++;
                }
                return zArr;
            case 2:
                int size5 = ((List) c8809b.mo37702b()).size();
                char[] cArr = new char[size5];
                while (i10 < size5) {
                    Object obj4 = arrayList.get(i10);
                    Intrinsics.m34620e(obj4, "null cannot be cast to non-null type kotlin.Char");
                    cArr[i10] = ((Character) obj4).charValue();
                    i10++;
                }
                return cArr;
            case 3:
                int size6 = ((List) c8809b.mo37702b()).size();
                byte[] bArr = new byte[size6];
                while (i10 < size6) {
                    Object obj5 = arrayList.get(i10);
                    Intrinsics.m34620e(obj5, "null cannot be cast to non-null type kotlin.Byte");
                    bArr[i10] = ((Byte) obj5).byteValue();
                    i10++;
                }
                return bArr;
            case 4:
                int size7 = ((List) c8809b.mo37702b()).size();
                short[] sArr = new short[size7];
                while (i10 < size7) {
                    Object obj6 = arrayList.get(i10);
                    Intrinsics.m34620e(obj6, "null cannot be cast to non-null type kotlin.Short");
                    sArr[i10] = ((Short) obj6).shortValue();
                    i10++;
                }
                return sArr;
            case 5:
                int size8 = ((List) c8809b.mo37702b()).size();
                int[] iArr = new int[size8];
                while (i10 < size8) {
                    Object obj7 = arrayList.get(i10);
                    Intrinsics.m34620e(obj7, "null cannot be cast to non-null type kotlin.Int");
                    iArr[i10] = ((Integer) obj7).intValue();
                    i10++;
                }
                return iArr;
            case 6:
                int size9 = ((List) c8809b.mo37702b()).size();
                float[] fArr = new float[size9];
                while (i10 < size9) {
                    Object obj8 = arrayList.get(i10);
                    Intrinsics.m34620e(obj8, "null cannot be cast to non-null type kotlin.Float");
                    fArr[i10] = ((Float) obj8).floatValue();
                    i10++;
                }
                return fArr;
            case 7:
                int size10 = ((List) c8809b.mo37702b()).size();
                long[] jArr = new long[size10];
                while (i10 < size10) {
                    Object obj9 = arrayList.get(i10);
                    Intrinsics.m34620e(obj9, "null cannot be cast to non-null type kotlin.Long");
                    jArr[i10] = ((Long) obj9).longValue();
                    i10++;
                }
                return jArr;
            case 8:
                int size11 = ((List) c8809b.mo37702b()).size();
                double[] dArr = new double[size11];
                while (i10 < size11) {
                    Object obj10 = arrayList.get(i10);
                    Intrinsics.m34620e(obj10, "null cannot be cast to non-null type kotlin.Double");
                    dArr[i10] = ((Double) obj10).doubleValue();
                    i10++;
                }
                return dArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC0639A m2891b(Object obj) {
        AbstractC0639A abstractC0639A = obj instanceof AbstractC0639A ? (AbstractC0639A) obj : null;
        if (abstractC0639A != null) {
            return abstractC0639A;
        }
        C0715i0 c0715i0M2892c = m2892c(obj);
        return c0715i0M2892c != null ? c0715i0M2892c : m2893d(obj);
    }

    /* JADX INFO: renamed from: c */
    public static final C0715i0 m2892c(Object obj) {
        C0715i0 c0715i0 = obj instanceof C0715i0 ? (C0715i0) obj : null;
        if (c0715i0 != null) {
            return c0715i0;
        }
        AbstractC8028j abstractC8028j = obj instanceof AbstractC8028j ? (AbstractC8028j) obj : null;
        InterfaceC8063c interfaceC8063cCompute = abstractC8028j != null ? abstractC8028j.compute() : null;
        if (interfaceC8063cCompute instanceof C0715i0) {
            return (C0715i0) interfaceC8063cCompute;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC0660K0 m2893d(Object obj) {
        AbstractC0660K0 abstractC0660K0 = obj instanceof AbstractC0660K0 ? (AbstractC0660K0) obj : null;
        if (abstractC0660K0 != null) {
            return abstractC0660K0;
        }
        AbstractC8005A abstractC8005A = obj instanceof AbstractC8005A ? (AbstractC8005A) obj : null;
        InterfaceC8063c interfaceC8063cCompute = abstractC8005A != null ? abstractC8005A.compute() : null;
        if (interfaceC8063cCompute instanceof AbstractC0660K0) {
            return (AbstractC0660K0) interfaceC8063cCompute;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final List m2894e(InterfaceC1541a interfaceC1541a) {
        Annotation annotationM2905p;
        Intrinsics.checkNotNullParameter(interfaceC1541a, "<this>");
        InterfaceC1548h<InterfaceC1543c> annotations = interfaceC1541a.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1543c interfaceC1543c : annotations) {
            InterfaceC1400h0 interfaceC1400h0Mo5826j = interfaceC1543c.mo5826j();
            if (interfaceC1400h0Mo5826j instanceof C2081b) {
                annotationM2905p = ((C2081b) interfaceC1400h0Mo5826j).m8065d();
            } else if (interfaceC1400h0Mo5826j instanceof C2091l.a) {
                AbstractC2197u abstractC2197uMo8100b = ((C2091l.a) interfaceC1400h0Mo5826j).mo8100b();
                C2183g c2183g = abstractC2197uMo8100b instanceof C2183g ? (C2183g) abstractC2197uMo8100b : null;
                annotationM2905p = c2183g != null ? c2183g.m8284Q() : null;
            } else {
                annotationM2905p = m2905p(interfaceC1543c);
            }
            if (annotationM2905p != null) {
                arrayList.add(annotationM2905p);
            }
        }
        return m2909t(arrayList);
    }

    /* JADX INFO: renamed from: f */
    public static final Class m2895f(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    /* JADX INFO: renamed from: g */
    public static final Object m2896g(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return null;
        }
        if (Intrinsics.m34617b(cls, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (Intrinsics.m34617b(cls, Character.TYPE)) {
            return (char) 0;
        }
        if (Intrinsics.m34617b(cls, Byte.TYPE)) {
            return (byte) 0;
        }
        if (Intrinsics.m34617b(cls, Short.TYPE)) {
            return (short) 0;
        }
        if (Intrinsics.m34617b(cls, Integer.TYPE)) {
            return 0;
        }
        if (Intrinsics.m34617b(cls, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (Intrinsics.m34617b(cls, Long.TYPE)) {
            return 0L;
        }
        if (Intrinsics.m34617b(cls, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (Intrinsics.m34617b(cls, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC1385a m2897h(Class moduleAnchor, InterfaceC8303p proto, InterfaceC6769d nameResolver, C6773h typeTable, AbstractC6766a metadataVersion, Function2 createDescriptor) {
        List listM28335r0;
        Intrinsics.checkNotNullParameter(moduleAnchor, "moduleAnchor");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(createDescriptor, "createDescriptor");
        C2090k c2090kM2779a = AbstractC0689Z0.m2779a(moduleAnchor);
        if (proto instanceof C6515j) {
            listM28335r0 = ((C6515j) proto).m28165q0();
        } else {
            if (!(proto instanceof C6520o)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            listM28335r0 = ((C6520o) proto).m28335r0();
        }
        List list = listM28335r0;
        C9453n c9453nM8095a = c2090kM2779a.m8095a();
        InterfaceC1367H interfaceC1367HM8096b = c2090kM2779a.m8096b();
        C6774i c6774iM29671b = C6774i.f26852b.m29671b();
        Intrinsics.m34619d(list);
        return (InterfaceC1385a) createDescriptor.invoke(new C9425K(new C9455p(c9453nM8095a, nameResolver, interfaceC1367HM8096b, typeTable, c6774iM29671b, metadataVersion, null, null, list)), proto);
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC1390c0 m2898i(InterfaceC1385a interfaceC1385a) {
        Intrinsics.checkNotNullParameter(interfaceC1385a, "<this>");
        if (interfaceC1385a.mo2274b0() == null) {
            return null;
        }
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1385a.mo230b();
        Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC1393e) interfaceC1409mMo230b).mo5207H0();
    }

    /* JADX INFO: renamed from: j */
    public static final C7919c m2899j() {
        return f2332a;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m2900k(InterfaceC8075o interfaceC8075o) {
        AbstractC0367S abstractC0367SM2696y;
        Intrinsics.checkNotNullParameter(interfaceC8075o, "<this>");
        C0679U0 c0679u0 = interfaceC8075o instanceof C0679U0 ? (C0679U0) interfaceC8075o : null;
        return (c0679u0 == null || (abstractC0367SM2696y = c0679u0.m2696y()) == null || !AbstractC8500k.m36761i(abstractC0367SM2696y)) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m2901l(InterfaceC8075o interfaceC8075o) {
        AbstractC0367S abstractC0367SM2696y;
        Intrinsics.checkNotNullParameter(interfaceC8075o, "<this>");
        C0679U0 c0679u0 = interfaceC8075o instanceof C0679U0 ? (C0679U0) interfaceC8075o : null;
        return (c0679u0 == null || (abstractC0367SM2696y = c0679u0.m2696y()) == null || !AbstractC8500k.m36755c(abstractC0367SM2696y)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: m */
    private static final Class m2902m(ClassLoader classLoader, String str, String str2, int i10) {
        if (Intrinsics.m34617b(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (str.length() > 0) {
            sb2.append(str + '.');
        }
        sb2.append(StringsKt.m35008D(str2, '.', '$', false, 4, null));
        if (i10 > 0) {
            sb2.append(";");
        }
        return AbstractC2084e.m8078a(classLoader, sb2.toString());
    }

    /* JADX INFO: renamed from: n */
    private static final Class m2903n(ClassLoader classLoader, C7918b c7918b, int i10) {
        C7918b c7918bM4689n = C1249c.f4098a.m4689n(c7918b.m34135a().m34155i());
        if (c7918bM4689n != null) {
            c7918b = c7918bM4689n;
        }
        return m2902m(classLoader, c7918b.m34139f().m34147a(), c7918b.m34140g().m34147a(), i10);
    }

    /* JADX INFO: renamed from: o */
    static /* synthetic */ Class m2904o(ClassLoader classLoader, C7918b c7918b, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m2903n(classLoader, c7918b, i10);
    }

    /* JADX INFO: renamed from: p */
    private static final Annotation m2905p(InterfaceC1543c interfaceC1543c) {
        InterfaceC1393e interfaceC1393eM38594l = AbstractC9005e.m38594l(interfaceC1543c);
        Class clsM2906q = interfaceC1393eM38594l != null ? m2906q(interfaceC1393eM38594l) : null;
        if (clsM2906q == null) {
            clsM2906q = null;
        }
        if (clsM2906q == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = interfaceC1543c.mo5824a().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            C7922f c7922f = (C7922f) entry.getKey();
            AbstractC8814g abstractC8814g = (AbstractC8814g) entry.getValue();
            ClassLoader classLoader = clsM2906q.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
            Object objM2908s = m2908s(abstractC8814g, classLoader);
            Pair pairM35247a = objM2908s != null ? AbstractC8213r.m35247a(c7922f.m34183b(), objM2908s) : null;
            if (pairM35247a != null) {
                arrayList.add(pairM35247a);
            }
        }
        return (Annotation) AbstractC0812f.m3220h(clsM2906q, AbstractC7944L.m34342r(arrayList), null, 4, null);
    }

    /* JADX INFO: renamed from: q */
    public static final Class m2906q(InterfaceC1393e interfaceC1393e) {
        Intrinsics.checkNotNullParameter(interfaceC1393e, "<this>");
        InterfaceC1400h0 interfaceC1400h0Mo239j = interfaceC1393e.mo239j();
        Intrinsics.checkNotNullExpressionValue(interfaceC1400h0Mo239j, "getSource(...)");
        if (interfaceC1400h0Mo239j instanceof C6082z) {
            InterfaceC6080x interfaceC6080xM25805d = ((C6082z) interfaceC1400h0Mo239j).m25805d();
            Intrinsics.m34620e(interfaceC6080xM25805d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((C2085f) interfaceC6080xM25805d).m8083e();
        }
        if (interfaceC1400h0Mo239j instanceof C2091l.a) {
            AbstractC2197u abstractC2197uMo8100b = ((C2091l.a) interfaceC1400h0Mo239j).mo8100b();
            Intrinsics.m34620e(abstractC2197uMo8100b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((C2193q) abstractC2197uMo8100b).mo8245x();
        }
        C7918b c7918bM38596n = AbstractC9005e.m38596n(interfaceC1393e);
        if (c7918bM38596n == null) {
            return null;
        }
        return m2903n(AbstractC2182f.m8281j(interfaceC1393e.getClass()), c7918bM38596n, 0);
    }

    /* JADX INFO: renamed from: r */
    public static final EnumC8078r m2907r(AbstractC1425u abstractC1425u) {
        Intrinsics.checkNotNullParameter(abstractC1425u, "<this>");
        if (Intrinsics.m34617b(abstractC1425u, AbstractC1423t.f4623e)) {
            return EnumC8078r.PUBLIC;
        }
        if (Intrinsics.m34617b(abstractC1425u, AbstractC1423t.f4621c)) {
            return EnumC8078r.PROTECTED;
        }
        if (Intrinsics.m34617b(abstractC1425u, AbstractC1423t.f4622d)) {
            return EnumC8078r.INTERNAL;
        }
        if (Intrinsics.m34617b(abstractC1425u, AbstractC1423t.f4619a) || Intrinsics.m34617b(abstractC1425u, AbstractC1423t.f4620b)) {
            return EnumC8078r.PRIVATE;
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private static final Object m2908s(AbstractC8814g abstractC8814g, ClassLoader classLoader) {
        if (abstractC8814g instanceof C8808a) {
            return m2905p((InterfaceC1543c) ((C8808a) abstractC8814g).mo37702b());
        }
        if (abstractC8814g instanceof C8809b) {
            return m2890a((C8809b) abstractC8814g, classLoader);
        }
        if (abstractC8814g instanceof C8818k) {
            Pair pair = (Pair) ((C8818k) abstractC8814g).mo37702b();
            C7918b c7918b = (C7918b) pair.getFirst();
            C7922f c7922f = (C7922f) pair.getSecond();
            Class clsM2904o = m2904o(classLoader, c7918b, 0, 4, null);
            if (clsM2904o != null) {
                return AbstractC0716i1.m2885a(clsM2904o, c7922f.m34183b());
            }
            return null;
        }
        if (!(abstractC8814g instanceof C8826s)) {
            if ((abstractC8814g instanceof AbstractC8819l) || (abstractC8814g instanceof C8828u)) {
                return null;
            }
            return abstractC8814g.mo37702b();
        }
        C8826s.b bVar = (C8826s.b) ((C8826s) abstractC8814g).mo37702b();
        if (bVar instanceof C8826s.b.C9638b) {
            C8826s.b.C9638b c9638b = (C8826s.b.C9638b) bVar;
            return m2903n(classLoader, c9638b.m37736b(), c9638b.m37735a());
        }
        if (!(bVar instanceof C8826s.b.a)) {
            throw new C8206k();
        }
        InterfaceC1399h interfaceC1399hMo267q = ((C8826s.b.a) bVar).m37734a().mo1242L0().mo267q();
        InterfaceC1393e interfaceC1393e = interfaceC1399hMo267q instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo267q : null;
        if (interfaceC1393e != null) {
            return m2906q(interfaceC1393e);
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private static final List m2909t(List list) throws IllegalAccessException, InvocationTargetException {
        List listE;
        if (list != null && list.isEmpty()) {
            return list;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m34617b(AbstractC9303a.m39842b(AbstractC9303a.m39841a((Annotation) it.next())).getSimpleName(), "Container")) {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Annotation annotation = (Annotation) it2.next();
                    Class clsM39842b = AbstractC9303a.m39842b(AbstractC9303a.m39841a(annotation));
                    if (!Intrinsics.m34617b(clsM39842b.getSimpleName(), "Container") || clsM39842b.getAnnotation(InterfaceC8012H.class) == null) {
                        listE = CollectionsKt.m34519e(annotation);
                    } else {
                        Object objInvoke = clsM39842b.getDeclaredMethod("value", null).invoke(annotation, null);
                        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listE = AbstractC7967j.m34408d((Annotation[]) objInvoke);
                    }
                    CollectionsKt.m34543C(arrayList, listE);
                }
                return arrayList;
            }
        }
        return list;
    }
}
