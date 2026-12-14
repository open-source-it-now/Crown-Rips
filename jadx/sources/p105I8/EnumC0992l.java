package p105I8;

import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.AbstractC7953V;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7919c;
import p449k9.C7922f;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;
import p524q8.AbstractC8800a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 I8.l, still in use, count: 1, list:
  (r4v0 I8.l) from 0x0074: FILLED_NEW_ARRAY (r4v0 I8.l), (r5v0 I8.l), (r6v0 I8.l), (r7v0 I8.l), (r8v0 I8.l), (r9v0 I8.l), (r10v0 I8.l) A[WRAPPED] (LINE:117) elemType: I8.l
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: I8.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC0992l {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");


    /* JADX INFO: renamed from: a */
    private final C7922f f3084a;

    /* JADX INFO: renamed from: b */
    private final C7922f f3085b;

    /* JADX INFO: renamed from: c */
    private final Lazy f3086c;

    /* JADX INFO: renamed from: d */
    private final Lazy f3087d;

    /* JADX INFO: renamed from: v */
    private static final /* synthetic */ EnumEntries f3083v = AbstractC8800a.m37687a(m3802a());

    /* JADX INFO: renamed from: e */
    public static final a f3072e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final Set f3073f = AbstractC7953V.m34369j(new EnumC0992l("Char"), new EnumC0992l("Byte"), new EnumC0992l("Short"), new EnumC0992l("Int"), new EnumC0992l("Float"), new EnumC0992l("Long"), new EnumC0992l("Double"));

    /* JADX INFO: renamed from: I8.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
    }

    private EnumC0992l(String str) {
        super(str, i);
        C7922f c7922fM34180f = C7922f.m34180f(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        this.f3084a = c7922fM34180f;
        C7922f c7922fM34180f2 = C7922f.m34180f(str + "Array");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f2, "identifier(...)");
        this.f3085b = c7922fM34180f2;
        EnumC8205j enumC8205j = EnumC8205j.PUBLICATION;
        this.f3086c = AbstractC8202g.m35229b(enumC8205j, new C0990j(this));
        this.f3087d = AbstractC8202g.m35229b(enumC8205j, new C0991k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final C7919c m3805d(EnumC0992l enumC0992l) {
        return C0995o.f3102A.m34148b(enumC0992l.f3085b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final C7919c m3806k(EnumC0992l enumC0992l) {
        return C0995o.f3102A.m34148b(enumC0992l.f3084a);
    }

    public static EnumC0992l valueOf(String str) {
        return (EnumC0992l) Enum.valueOf(EnumC0992l.class, str);
    }

    public static EnumC0992l[] values() {
        return (EnumC0992l[]) f3082u.clone();
    }

    /* JADX INFO: renamed from: e */
    public final C7919c m3807e() {
        return (C7919c) this.f3087d.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final C7922f m3808f() {
        return this.f3085b;
    }

    /* JADX INFO: renamed from: h */
    public final C7919c m3809h() {
        return (C7919c) this.f3086c.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final C7922f m3810j() {
        return this.f3084a;
    }
}
