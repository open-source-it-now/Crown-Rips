package p117J8;

import kotlin.jvm.internal.Intrinsics;
import p105I8.C0995o;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;

/* JADX INFO: renamed from: J8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1103f {

    /* JADX INFO: renamed from: a */
    private final C7919c f3542a;

    /* JADX INFO: renamed from: b */
    private final String f3543b;

    /* JADX INFO: renamed from: c */
    private final boolean f3544c;

    /* JADX INFO: renamed from: d */
    private final C7918b f3545d;

    /* JADX INFO: renamed from: e */
    private final boolean f3546e;

    /* JADX INFO: renamed from: J8.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1103f {

        /* JADX INFO: renamed from: f */
        public static final a f3547f = new a();

        private a() {
            super(C0995o.f3102A, "Function", false, null, true);
        }
    }

    /* JADX INFO: renamed from: J8.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1103f {

        /* JADX INFO: renamed from: f */
        public static final b f3548f = new b();

        private b() {
            super(C0995o.f3135x, "KFunction", true, null, false);
        }
    }

    /* JADX INFO: renamed from: J8.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC1103f {

        /* JADX INFO: renamed from: f */
        public static final c f3549f = new c();

        private c() {
            super(C0995o.f3135x, "KSuspendFunction", true, null, false);
        }
    }

    /* JADX INFO: renamed from: J8.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC1103f {

        /* JADX INFO: renamed from: f */
        public static final d f3550f = new d();

        private d() {
            super(C0995o.f3130s, "SuspendFunction", false, null, true);
        }
    }

    public AbstractC1103f(C7919c packageFqName, String classNamePrefix, boolean z10, C7918b c7918b, boolean z11) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(classNamePrefix, "classNamePrefix");
        this.f3542a = packageFqName;
        this.f3543b = classNamePrefix;
        this.f3544c = z10;
        this.f3545d = c7918b;
        this.f3546e = z11;
    }

    /* JADX INFO: renamed from: a */
    public final String m4199a() {
        return this.f3543b;
    }

    /* JADX INFO: renamed from: b */
    public final C7919c m4200b() {
        return this.f3542a;
    }

    /* JADX INFO: renamed from: c */
    public final C7922f m4201c(int i10) {
        C7922f c7922fM34180f = C7922f.m34180f(this.f3543b + i10);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return c7922fM34180f;
    }

    public String toString() {
        return this.f3542a + '.' + this.f3543b + 'N';
    }
}
