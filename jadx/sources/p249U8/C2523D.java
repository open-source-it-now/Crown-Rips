package p249U8;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7919c;

/* JADX INFO: renamed from: U8.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2523D {

    /* JADX INFO: renamed from: d */
    public static final b f8974d = new b(null);

    /* JADX INFO: renamed from: e */
    private static final C2523D f8975e = new C2523D(AbstractC2521B.m9793b(null, 1, null), a.f8979a);

    /* JADX INFO: renamed from: a */
    private final C2526G f8976a;

    /* JADX INFO: renamed from: b */
    private final Function1 f8977b;

    /* JADX INFO: renamed from: c */
    private final boolean f8978c;

    /* JADX INFO: renamed from: U8.D$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f8979a = new a();

        a() {
            super(1, AbstractC2521B.class, "getDefaultReportLevelForAnnotation", "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final EnumC2534O invoke(C7919c p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return AbstractC2521B.m9795d(p10);
        }
    }

    /* JADX INFO: renamed from: U8.D$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2523D m9810a() {
            return C2523D.f8975e;
        }

        private b() {
        }
    }

    public C2523D(C2526G jsr305, Function1 getReportLevelForAnnotation) {
        Intrinsics.checkNotNullParameter(jsr305, "jsr305");
        Intrinsics.checkNotNullParameter(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f8976a = jsr305;
        this.f8977b = getReportLevelForAnnotation;
        this.f8978c = jsr305.m9818f() || getReportLevelForAnnotation.invoke(AbstractC2521B.m9796e()) == EnumC2534O.IGNORE;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9806b() {
        return this.f8978c;
    }

    /* JADX INFO: renamed from: c */
    public final Function1 m9807c() {
        return this.f8977b;
    }

    /* JADX INFO: renamed from: d */
    public final C2526G m9808d() {
        return this.f8976a;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f8976a + ", getReportLevelForAnnotation=" + this.f8977b + ')';
    }
}
