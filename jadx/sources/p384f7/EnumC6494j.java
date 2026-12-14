package p384f7;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p524q8.AbstractC8800a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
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
/* JADX INFO: renamed from: f7.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6494j {

    /* JADX INFO: renamed from: C */
    private static final /* synthetic */ EnumC6494j[] f25068C;

    /* JADX INFO: renamed from: D */
    private static final /* synthetic */ EnumEntries f25069D;

    /* JADX INFO: renamed from: f */
    public static final EnumC6494j f25074f;

    /* JADX INFO: renamed from: s */
    public static final EnumC6494j f25081s;

    /* JADX INFO: renamed from: z */
    public static final EnumC6494j f25088z;

    /* JADX INFO: renamed from: a */
    private final int f25089a;

    /* JADX INFO: renamed from: b */
    public static final EnumC6494j f25070b = new EnumC6494j("UNKNOWN", 0, 0);

    /* JADX INFO: renamed from: c */
    public static final EnumC6494j f25071c = new EnumC6494j("DOUBLE", 1, 0, 1, null);

    /* JADX INFO: renamed from: d */
    public static final EnumC6494j f25072d = new EnumC6494j("INT", 2, 0, 1, null);

    /* JADX INFO: renamed from: e */
    public static final EnumC6494j f25073e = new EnumC6494j("LONG", 3, 0, 1, null);

    /* JADX INFO: renamed from: i */
    public static final EnumC6494j f25075i = new EnumC6494j("BOOLEAN", 5, 0, 1, null);

    /* JADX INFO: renamed from: n */
    public static final EnumC6494j f25076n = new EnumC6494j("FLOAT", 6, 0, 1, null);

    /* JADX INFO: renamed from: o */
    public static final EnumC6494j f25077o = new EnumC6494j("WRITEABLE_ARRAY", 7, 0, 1, null);

    /* JADX INFO: renamed from: p */
    public static final EnumC6494j f25078p = new EnumC6494j("WRITEABLE_MAP", 8, 0, 1, null);

    /* JADX INFO: renamed from: q */
    public static final EnumC6494j f25079q = new EnumC6494j("JS_MODULE", 9, 0, 1, null);

    /* JADX INFO: renamed from: r */
    public static final EnumC6494j f25080r = new EnumC6494j("SHARED_OBJECT", 10, 0, 1, null);

    /* JADX INFO: renamed from: t */
    public static final EnumC6494j f25082t = new EnumC6494j("JS_ARRAY_BUFFER", 12, 0, 1, null);

    /* JADX INFO: renamed from: u */
    public static final EnumC6494j f25083u = new EnumC6494j("NATIVE_ARRAY_BUFFER", 13, 0, 1, null);

    /* JADX INFO: renamed from: v */
    public static final EnumC6494j f25084v = new EnumC6494j("MAP", 14, 0, 1, null);

    /* JADX INFO: renamed from: w */
    public static final EnumC6494j f25085w = new EnumC6494j("COLLECTION", 15, 0, 1, null);

    /* JADX INFO: renamed from: x */
    public static final EnumC6494j f25086x = new EnumC6494j("DOUBLE_ARRAY", 16, 0, 1, null);

    /* JADX INFO: renamed from: y */
    public static final EnumC6494j f25087y = new EnumC6494j("INT_ARRAY", 17, 0, 1, null);

    /* JADX INFO: renamed from: A */
    public static final EnumC6494j f25066A = new EnumC6494j("FLOAT_ARRAY", 19, 0, 1, null);

    /* JADX INFO: renamed from: B */
    public static final EnumC6494j f25067B = new EnumC6494j("BOOLEAN_ARRAY", 20, 0, 1, null);

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f25074f = new EnumC6494j("STRING", 4, 0, 1, defaultConstructorMarker);
        f25081s = new EnumC6494j("JS_TYPED_ARRAY", 11, 0, 1, defaultConstructorMarker);
        f25088z = new EnumC6494j("LONG_ARRAY", 18, 0, 1, defaultConstructorMarker);
        EnumC6494j[] enumC6494jArrM27604a = m27604a();
        f25068C = enumC6494jArrM27604a;
        f25069D = AbstractC8800a.m37687a(enumC6494jArrM27604a);
    }

    private EnumC6494j(String str, int i10, int i11) {
        super(str, i10);
        this.f25089a = i11;
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ EnumC6494j[] m27604a() {
        return new EnumC6494j[]{f25070b, f25071c, f25072d, f25073e, f25074f, f25075i, f25076n, f25077o, f25078p, f25079q, f25080r, f25081s, f25082t, f25083u, f25084v, f25085w, f25086x, f25087y, f25088z, f25066A, f25067B};
    }

    public static EnumC6494j valueOf(String str) {
        return (EnumC6494j) Enum.valueOf(EnumC6494j.class, str);
    }

    public static EnumC6494j[] values() {
        return (EnumC6494j[]) f25068C.clone();
    }

    /* JADX INFO: renamed from: b */
    public final int m27605b() {
        return this.f25089a;
    }

    /* synthetic */ EnumC6494j(String str, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, (i12 & 1) != 0 ? AbstractC6495k.m27607b() : i11);
    }
}
