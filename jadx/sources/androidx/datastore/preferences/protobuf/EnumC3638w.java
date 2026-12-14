package androidx.datastore.preferences.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3638w {

    /* JADX INFO: renamed from: d */
    public static final EnumC3638w f14380d;

    /* JADX INFO: renamed from: e */
    public static final EnumC3638w f14381e;

    /* JADX INFO: renamed from: f */
    public static final EnumC3638w f14382f;

    /* JADX INFO: renamed from: i */
    public static final EnumC3638w f14383i;

    /* JADX INFO: renamed from: n */
    public static final EnumC3638w f14384n;

    /* JADX INFO: renamed from: o */
    public static final EnumC3638w f14385o;

    /* JADX INFO: renamed from: p */
    public static final EnumC3638w f14386p;

    /* JADX INFO: renamed from: q */
    public static final EnumC3638w f14387q;

    /* JADX INFO: renamed from: r */
    public static final EnumC3638w f14388r;

    /* JADX INFO: renamed from: s */
    public static final EnumC3638w f14389s;

    /* JADX INFO: renamed from: t */
    private static final /* synthetic */ EnumC3638w[] f14390t;

    /* JADX INFO: renamed from: a */
    private final Class f14391a;

    /* JADX INFO: renamed from: b */
    private final Class f14392b;

    /* JADX INFO: renamed from: c */
    private final Object f14393c;

    static {
        EnumC3638w enumC3638w = new EnumC3638w("VOID", 0, Void.class, Void.class, null);
        f14380d = enumC3638w;
        Class cls = Integer.TYPE;
        EnumC3638w enumC3638w2 = new EnumC3638w("INT", 1, cls, Integer.class, 0);
        f14381e = enumC3638w2;
        EnumC3638w enumC3638w3 = new EnumC3638w("LONG", 2, Long.TYPE, Long.class, 0L);
        f14382f = enumC3638w3;
        EnumC3638w enumC3638w4 = new EnumC3638w("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f14383i = enumC3638w4;
        EnumC3638w enumC3638w5 = new EnumC3638w("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f14384n = enumC3638w5;
        EnumC3638w enumC3638w6 = new EnumC3638w("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f14385o = enumC3638w6;
        EnumC3638w enumC3638w7 = new EnumC3638w("STRING", 6, String.class, String.class, "");
        f14386p = enumC3638w7;
        EnumC3638w enumC3638w8 = new EnumC3638w("BYTE_STRING", 7, AbstractC3614f.class, AbstractC3614f.class, AbstractC3614f.f14159b);
        f14387q = enumC3638w8;
        EnumC3638w enumC3638w9 = new EnumC3638w("ENUM", 8, cls, Integer.class, null);
        f14388r = enumC3638w9;
        EnumC3638w enumC3638w10 = new EnumC3638w("MESSAGE", 9, Object.class, Object.class, null);
        f14389s = enumC3638w10;
        f14390t = new EnumC3638w[]{enumC3638w, enumC3638w2, enumC3638w3, enumC3638w4, enumC3638w5, enumC3638w6, enumC3638w7, enumC3638w8, enumC3638w9, enumC3638w10};
    }

    private EnumC3638w(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f14391a = cls;
        this.f14392b = cls2;
        this.f14393c = obj;
    }

    public static EnumC3638w valueOf(String str) {
        return (EnumC3638w) Enum.valueOf(EnumC3638w.class, str);
    }

    public static EnumC3638w[] values() {
        return (EnumC3638w[]) f14390t.clone();
    }

    /* JADX INFO: renamed from: a */
    public Class m15601a() {
        return this.f14392b;
    }
}
