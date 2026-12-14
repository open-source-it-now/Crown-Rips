package p359d9;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.EnumC0362N0;

/* JADX INFO: renamed from: d9.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6055I {

    /* JADX INFO: renamed from: k */
    public static final a f22912k = new a(null);

    /* JADX INFO: renamed from: l */
    public static final C6055I f22913l;

    /* JADX INFO: renamed from: m */
    public static final C6055I f22914m;

    /* JADX INFO: renamed from: n */
    public static final C6055I f22915n;

    /* JADX INFO: renamed from: o */
    public static final C6055I f22916o;

    /* JADX INFO: renamed from: p */
    public static final C6055I f22917p;

    /* JADX INFO: renamed from: q */
    public static final C6055I f22918q;

    /* JADX INFO: renamed from: r */
    public static final C6055I f22919r;

    /* JADX INFO: renamed from: s */
    public static final C6055I f22920s;

    /* JADX INFO: renamed from: t */
    public static final C6055I f22921t;

    /* JADX INFO: renamed from: a */
    private final boolean f22922a;

    /* JADX INFO: renamed from: b */
    private final boolean f22923b;

    /* JADX INFO: renamed from: c */
    private final boolean f22924c;

    /* JADX INFO: renamed from: d */
    private final boolean f22925d;

    /* JADX INFO: renamed from: e */
    private final boolean f22926e;

    /* JADX INFO: renamed from: f */
    private final C6055I f22927f;

    /* JADX INFO: renamed from: g */
    private final boolean f22928g;

    /* JADX INFO: renamed from: h */
    private final C6055I f22929h;

    /* JADX INFO: renamed from: i */
    private final C6055I f22930i;

    /* JADX INFO: renamed from: j */
    private final boolean f22931j;

    /* JADX INFO: renamed from: d9.I$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: d9.I$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22932a;

        static {
            int[] iArr = new int[EnumC0362N0.values().length];
            try {
                iArr[EnumC0362N0.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0362N0.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f22932a = iArr;
        }
    }

    static {
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        C6055I c6055i = new C6055I(z10, z11, z12, z13, z14, null, false, null, null, z15, 1023, null);
        f22913l = c6055i;
        C6055I c6055i2 = new C6055I(false, false, z15, false, false, null, false, null, null, true, 511, null);
        f22914m = c6055i2;
        f22915n = new C6055I(false, true, false, false, false, null, false, null, null, false, 1021, null);
        f22916o = new C6055I(z10, z11, z12, z13, z14, c6055i, false, null, null, z15, 988, null);
        f22917p = new C6055I(false, false, z15, false, false, c6055i2, false, null, null, true, 476, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z16 = false;
        C6055I c6055i3 = null;
        C6055I c6055i4 = null;
        f22918q = new C6055I(z10, true, z12, z13, z14, c6055i, z16, c6055i3, c6055i4, z15, 988, defaultConstructorMarker);
        boolean z17 = false;
        boolean z18 = true;
        f22919r = new C6055I(z10, z17, z12, z18, z14, c6055i, z16, c6055i3, c6055i4, z15, 983, defaultConstructorMarker);
        f22920s = new C6055I(z10, z17, z12, z18, z14, c6055i, z16, c6055i3, c6055i4, z15, 919, defaultConstructorMarker);
        f22921t = new C6055I(z10, z17, true, false, z14, c6055i, z16, c6055i3, c6055i4, z15, 984, defaultConstructorMarker);
    }

    public C6055I(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, C6055I c6055i, boolean z15, C6055I c6055i2, C6055I c6055i3, boolean z16) {
        this.f22922a = z10;
        this.f22923b = z11;
        this.f22924c = z12;
        this.f22925d = z13;
        this.f22926e = z14;
        this.f22927f = c6055i;
        this.f22928g = z15;
        this.f22929h = c6055i2;
        this.f22930i = c6055i3;
        this.f22931j = z16;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m25653a() {
        return this.f22928g;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m25654b() {
        return this.f22931j;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m25655c() {
        return this.f22923b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m25656d() {
        return this.f22922a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m25657e() {
        return this.f22924c;
    }

    /* JADX INFO: renamed from: f */
    public final C6055I m25658f(EnumC0362N0 effectiveVariance, boolean z10) {
        Intrinsics.checkNotNullParameter(effectiveVariance, "effectiveVariance");
        if (!z10 || !this.f22924c) {
            int i10 = b.f22932a[effectiveVariance.ordinal()];
            if (i10 == 1) {
                C6055I c6055i = this.f22929h;
                if (c6055i != null) {
                    return c6055i;
                }
            } else if (i10 != 2) {
                C6055I c6055i2 = this.f22927f;
                if (c6055i2 != null) {
                    return c6055i2;
                }
            } else {
                C6055I c6055i3 = this.f22930i;
                if (c6055i3 != null) {
                    return c6055i3;
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C6055I m25659g() {
        return new C6055I(this.f22922a, true, this.f22924c, this.f22925d, this.f22926e, this.f22927f, this.f22928g, this.f22929h, this.f22930i, false, UserVerificationMethods.USER_VERIFY_NONE, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C6055I(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, C6055I c6055i, boolean z15, C6055I c6055i2, C6055I c6055i3, boolean z16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        z10 = (i10 & 1) != 0 ? true : z10;
        z11 = (i10 & 2) != 0 ? true : z11;
        z12 = (i10 & 4) != 0 ? false : z12;
        z13 = (i10 & 8) != 0 ? false : z13;
        z14 = (i10 & 16) != 0 ? false : z14;
        c6055i = (i10 & 32) != 0 ? null : c6055i;
        this(z10, z11, z12, z13, z14, c6055i, (i10 & 64) != 0 ? true : z15, (i10 & 128) != 0 ? c6055i : c6055i2, (i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c6055i : c6055i3, (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? false : z16);
    }
}
