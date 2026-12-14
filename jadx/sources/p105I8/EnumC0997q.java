package p105I8;

import kotlin.enums.EnumEntries;
import p449k9.C7918b;
import p449k9.C7922f;
import p524q8.AbstractC8800a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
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
/* JADX INFO: renamed from: I8.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC0997q {

    /* JADX INFO: renamed from: c */
    public static final EnumC0997q f3239c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0997q f3240d;

    /* JADX INFO: renamed from: e */
    public static final EnumC0997q f3241e;

    /* JADX INFO: renamed from: f */
    public static final EnumC0997q f3242f;

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ EnumC0997q[] f3243i;

    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ EnumEntries f3244n;

    /* JADX INFO: renamed from: a */
    private final C7918b f3245a;

    /* JADX INFO: renamed from: b */
    private final C7922f f3246b;

    static {
        C7918b.a aVar = C7918b.f30495d;
        f3239c = new EnumC0997q("UBYTEARRAY", 0, C7918b.a.m34144b(aVar, "kotlin/UByteArray", false, 2, null));
        f3240d = new EnumC0997q("USHORTARRAY", 1, C7918b.a.m34144b(aVar, "kotlin/UShortArray", false, 2, null));
        f3241e = new EnumC0997q("UINTARRAY", 2, C7918b.a.m34144b(aVar, "kotlin/UIntArray", false, 2, null));
        f3242f = new EnumC0997q("ULONGARRAY", 3, C7918b.a.m34144b(aVar, "kotlin/ULongArray", false, 2, null));
        EnumC0997q[] enumC0997qArrM3833a = m3833a();
        f3243i = enumC0997qArrM3833a;
        f3244n = AbstractC8800a.m37687a(enumC0997qArrM3833a);
    }

    private EnumC0997q(String str, int i10, C7918b c7918b) {
        super(str, i10);
        this.f3245a = c7918b;
        this.f3246b = c7918b.m34141h();
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ EnumC0997q[] m3833a() {
        return new EnumC0997q[]{f3239c, f3240d, f3241e, f3242f};
    }

    public static EnumC0997q valueOf(String str) {
        return (EnumC0997q) Enum.valueOf(EnumC0997q.class, str);
    }

    public static EnumC0997q[] values() {
        return (EnumC0997q[]) f3243i.clone();
    }

    /* JADX INFO: renamed from: b */
    public final C7922f m3834b() {
        return this.f3246b;
    }
}
