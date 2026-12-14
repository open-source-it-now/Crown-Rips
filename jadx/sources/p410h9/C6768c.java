package p410h9;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6768c extends AbstractC6766a {

    /* JADX INFO: renamed from: h */
    public static final a f26843h = new a(null);

    /* JADX INFO: renamed from: i */
    public static final C6768c f26844i;

    /* JADX INFO: renamed from: j */
    public static final C6768c f26845j;

    /* JADX INFO: renamed from: k */
    public static final C6768c f26846k;

    /* JADX INFO: renamed from: g */
    private final boolean f26847g;

    /* JADX INFO: renamed from: h9.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        C6768c c6768c = new C6768c(2, 1, 0);
        f26844i = c6768c;
        f26845j = c6768c.m29642m();
        f26846k = new C6768c(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6768c(int[] versionArray, boolean z10) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        Intrinsics.checkNotNullParameter(versionArray, "versionArray");
        this.f26847g = z10;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m29637i(C6768c c6768c) {
        if ((m29617a() == 1 && m29618b() == 0) || m29617a() == 0) {
            return false;
        }
        return !m29638l(c6768c);
    }

    /* JADX INFO: renamed from: l */
    private final boolean m29638l(C6768c c6768c) {
        if (m29617a() > c6768c.m29617a()) {
            return true;
        }
        return m29617a() >= c6768c.m29617a() && m29618b() > c6768c.m29618b();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m29639h(C6768c metadataVersionFromLanguageVersion) {
        Intrinsics.checkNotNullParameter(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        return m29637i(metadataVersionFromLanguageVersion.m29641k(this.f26847g));
    }

    /* JADX INFO: renamed from: j */
    public final boolean m29640j() {
        return this.f26847g;
    }

    /* JADX INFO: renamed from: k */
    public final C6768c m29641k(boolean z10) {
        C6768c c6768c = z10 ? f26844i : f26845j;
        return c6768c.m29638l(this) ? c6768c : this;
    }

    /* JADX INFO: renamed from: m */
    public final C6768c m29642m() {
        return (m29617a() == 1 && m29618b() == 9) ? new C6768c(2, 0, 0) : new C6768c(m29617a(), m29618b() + 1, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6768c(int... numbers) {
        this(numbers, false);
        Intrinsics.checkNotNullParameter(numbers, "numbers");
    }
}
