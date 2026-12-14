package p384f7;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.jni.JavaScriptArrayBuffer;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.jni.worklets.Worklet;
import expo.modules.kotlin.types.ValueOrUndefined;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.InterfaceC8064d;
import p511p7.InterfaceC8631j;
import p524q8.AbstractC8800a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: f7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6485a {

    /* JADX INFO: renamed from: A */
    public static final EnumC6485a f25029A;

    /* JADX INFO: renamed from: B */
    public static final EnumC6485a f25030B;

    /* JADX INFO: renamed from: C */
    public static final EnumC6485a f25031C;

    /* JADX INFO: renamed from: D */
    public static final EnumC6485a f25032D;

    /* JADX INFO: renamed from: E */
    public static final EnumC6485a f25033E;

    /* JADX INFO: renamed from: F */
    public static final EnumC6485a f25034F;

    /* JADX INFO: renamed from: G */
    public static final EnumC6485a f25035G;

    /* JADX INFO: renamed from: H */
    public static final EnumC6485a f25036H;

    /* JADX INFO: renamed from: I */
    private static final /* synthetic */ EnumC6485a[] f25037I;

    /* JADX INFO: renamed from: J */
    private static final /* synthetic */ EnumEntries f25038J;

    /* JADX INFO: renamed from: c */
    public static final EnumC6485a f25039c = new EnumC6485a("NONE", 0, C8010F.m34599b(Void.class), 0);

    /* JADX INFO: renamed from: d */
    public static final EnumC6485a f25040d = new EnumC6485a("DOUBLE", 1, C8010F.m34599b(Double.TYPE), 0, 2, null);

    /* JADX INFO: renamed from: e */
    public static final EnumC6485a f25041e;

    /* JADX INFO: renamed from: f */
    public static final EnumC6485a f25042f;

    /* JADX INFO: renamed from: i */
    public static final EnumC6485a f25043i;

    /* JADX INFO: renamed from: n */
    public static final EnumC6485a f25044n;

    /* JADX INFO: renamed from: o */
    public static final EnumC6485a f25045o;

    /* JADX INFO: renamed from: p */
    public static final EnumC6485a f25046p;

    /* JADX INFO: renamed from: q */
    public static final EnumC6485a f25047q;

    /* JADX INFO: renamed from: r */
    public static final EnumC6485a f25048r;

    /* JADX INFO: renamed from: s */
    public static final EnumC6485a f25049s;

    /* JADX INFO: renamed from: t */
    public static final EnumC6485a f25050t;

    /* JADX INFO: renamed from: u */
    public static final EnumC6485a f25051u;

    /* JADX INFO: renamed from: v */
    public static final EnumC6485a f25052v;

    /* JADX INFO: renamed from: w */
    public static final EnumC6485a f25053w;

    /* JADX INFO: renamed from: x */
    public static final EnumC6485a f25054x;

    /* JADX INFO: renamed from: y */
    public static final EnumC6485a f25055y;

    /* JADX INFO: renamed from: z */
    public static final EnumC6485a f25056z;

    /* JADX INFO: renamed from: a */
    private final InterfaceC8064d f25057a;

    /* JADX INFO: renamed from: b */
    private final int f25058b;

    static {
        Class cls = Integer.TYPE;
        f25041e = new EnumC6485a("INT", 2, C8010F.m34599b(cls), 0, 2, null);
        f25042f = new EnumC6485a("LONG", 3, C8010F.m34599b(Long.TYPE), 0, 2, null);
        f25043i = new EnumC6485a("FLOAT", 4, C8010F.m34599b(Float.TYPE), 0, 2, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        f25044n = new EnumC6485a("BOOLEAN", 5, C8010F.m34599b(Boolean.TYPE), 0, 2, defaultConstructorMarker);
        f25045o = new EnumC6485a("STRING", 6, C8010F.m34599b(String.class), 0, 2, null);
        f25046p = new EnumC6485a("JS_OBJECT", 7, C8010F.m34599b(JavaScriptObject.class), 0, 2, null);
        f25047q = new EnumC6485a("JS_VALUE", 8, C8010F.m34599b(JavaScriptValue.class), 0, 2, null);
        f25048r = new EnumC6485a("READABLE_ARRAY", 9, C8010F.m34599b(ReadableArray.class), 0, 2, null);
        f25049s = new EnumC6485a("READABLE_MAP", 10, C8010F.m34599b(ReadableMap.class), 0, 2, null);
        f25050t = new EnumC6485a("UINT8_TYPED_ARRAY", 11, C8010F.m34599b(byte[].class), 0, 2, null);
        f25051u = new EnumC6485a("TYPED_ARRAY", 12, C8010F.m34599b(InterfaceC8631j.class), 0, 2, null);
        f25052v = new EnumC6485a("PRIMITIVE_ARRAY", 13, C8010F.m34599b(Object[].class), 0, 2, defaultConstructorMarker);
        f25053w = new EnumC6485a("ARRAY", 14, C8010F.m34599b(Object[].class), 0, 2, null);
        f25054x = new EnumC6485a("LIST", 15, C8010F.m34599b(List.class), 0, 2, null);
        f25055y = new EnumC6485a("MAP", 16, C8010F.m34599b(Map.class), 0, 2, null);
        f25056z = new EnumC6485a("VIEW_TAG", 17, C8010F.m34599b(cls), 0, 2, null);
        f25029A = new EnumC6485a("SHARED_OBJECT_ID", 18, C8010F.m34599b(cls), 0, 2, null);
        f25030B = new EnumC6485a("JS_FUNCTION", 19, C8010F.m34599b(JavaScriptFunction.class), 0, 2, null);
        f25031C = new EnumC6485a("ANY", 20, C8010F.m34599b(Object.class), 0, 2, null);
        f25032D = new EnumC6485a("NULLABLE", 21, C8010F.m34599b(Object.class), 0, 2, null);
        f25033E = new EnumC6485a("VALUE_OR_UNDEFINED", 22, C8010F.m34599b(ValueOrUndefined.class), 0, 2, null);
        f25034F = new EnumC6485a("JS_ARRAY_BUFFER", 23, C8010F.m34599b(JavaScriptArrayBuffer.class), 0, 2, null);
        f25035G = new EnumC6485a("NATIVE_ARRAY_BUFFER", 24, C8010F.m34599b(NativeArrayBuffer.class), 0, 2, null);
        f25036H = new EnumC6485a("SERIALIZABLE", 25, C8010F.m34599b(Worklet.class), 0, 2, null);
        EnumC6485a[] enumC6485aArrM27597a = m27597a();
        f25037I = enumC6485aArrM27597a;
        f25038J = AbstractC8800a.m37687a(enumC6485aArrM27597a);
    }

    private EnumC6485a(String str, int i10, InterfaceC8064d interfaceC8064d, int i11) {
        super(str, i10);
        this.f25057a = interfaceC8064d;
        this.f25058b = i11;
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ EnumC6485a[] m27597a() {
        return new EnumC6485a[]{f25039c, f25040d, f25041e, f25042f, f25043i, f25044n, f25045o, f25046p, f25047q, f25048r, f25049s, f25050t, f25051u, f25052v, f25053w, f25054x, f25055y, f25056z, f25029A, f25030B, f25031C, f25032D, f25033E, f25034F, f25035G, f25036H};
    }

    public static EnumC6485a valueOf(String str) {
        return (EnumC6485a) Enum.valueOf(EnumC6485a.class, str);
    }

    public static EnumC6485a[] values() {
        return (EnumC6485a[]) f25037I.clone();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC8064d m27598b() {
        return this.f25057a;
    }

    /* JADX INFO: renamed from: c */
    public final int m27599c() {
        return this.f25058b;
    }

    /* synthetic */ EnumC6485a(String str, int i10, InterfaceC8064d interfaceC8064d, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, interfaceC8064d, (i12 & 2) != 0 ? AbstractC6486b.m27601b() : i11);
    }
}
