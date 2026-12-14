package p105I8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p524q8.AbstractC8800a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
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
/* JADX INFO: renamed from: I8.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC0998r {

    /* JADX INFO: renamed from: d */
    public static final EnumC0998r f3247d;

    /* JADX INFO: renamed from: e */
    public static final EnumC0998r f3248e;

    /* JADX INFO: renamed from: f */
    public static final EnumC0998r f3249f;

    /* JADX INFO: renamed from: i */
    public static final EnumC0998r f3250i;

    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ EnumC0998r[] f3251n;

    /* JADX INFO: renamed from: o */
    private static final /* synthetic */ EnumEntries f3252o;

    /* JADX INFO: renamed from: a */
    private final C7918b f3253a;

    /* JADX INFO: renamed from: b */
    private final C7922f f3254b;

    /* JADX INFO: renamed from: c */
    private final C7918b f3255c;

    static {
        C7918b.a aVar = C7918b.f30495d;
        f3247d = new EnumC0998r("UBYTE", 0, C7918b.a.m34144b(aVar, "kotlin/UByte", false, 2, null));
        f3248e = new EnumC0998r("USHORT", 1, C7918b.a.m34144b(aVar, "kotlin/UShort", false, 2, null));
        f3249f = new EnumC0998r("UINT", 2, C7918b.a.m34144b(aVar, "kotlin/UInt", false, 2, null));
        f3250i = new EnumC0998r("ULONG", 3, C7918b.a.m34144b(aVar, "kotlin/ULong", false, 2, null));
        EnumC0998r[] enumC0998rArrM3835a = m3835a();
        f3251n = enumC0998rArrM3835a;
        f3252o = AbstractC8800a.m37687a(enumC0998rArrM3835a);
    }

    private EnumC0998r(String str, int i10, C7918b c7918b) {
        super(str, i10);
        this.f3253a = c7918b;
        C7922f c7922fM34141h = c7918b.m34141h();
        this.f3254b = c7922fM34141h;
        C7919c c7919cM34139f = c7918b.m34139f();
        C7922f c7922fM34180f = C7922f.m34180f(c7922fM34141h.m34183b() + "Array");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        this.f3255c = new C7918b(c7919cM34139f, c7922fM34180f);
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ EnumC0998r[] m3835a() {
        return new EnumC0998r[]{f3247d, f3248e, f3249f, f3250i};
    }

    public static EnumC0998r valueOf(String str) {
        return (EnumC0998r) Enum.valueOf(EnumC0998r.class, str);
    }

    public static EnumC0998r[] values() {
        return (EnumC0998r[]) f3251n.clone();
    }

    /* JADX INFO: renamed from: b */
    public final C7918b m3836b() {
        return this.f3255c;
    }

    /* JADX INFO: renamed from: c */
    public final C7918b m3837c() {
        return this.f3253a;
    }

    /* JADX INFO: renamed from: d */
    public final C7922f m3838d() {
        return this.f3254b;
    }
}
