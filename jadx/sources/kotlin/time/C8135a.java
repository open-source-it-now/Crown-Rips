package kotlin.time;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2Connection;
import p178O9.AbstractC1887a;
import p178O9.EnumC1888b;

/* JADX INFO: renamed from: kotlin.time.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8135a implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final a f30947b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final long f30948c = m35038e(0);

    /* JADX INFO: renamed from: d */
    private static final long f30949d = AbstractC8136b.m35064e(4611686018427387903L);

    /* JADX INFO: renamed from: e */
    private static final long f30950e = AbstractC8136b.m35064e(-4611686018427387903L);

    /* JADX INFO: renamed from: a */
    private final long f30951a;

    /* JADX INFO: renamed from: kotlin.time.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ C8135a(long j10) {
        this.f30951a = j10;
    }

    /* JADX INFO: renamed from: B */
    public static final double m35031B(long j10, EnumC1888b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 == f30949d) {
            return Double.POSITIVE_INFINITY;
        }
        if (j10 == f30950e) {
            return Double.NEGATIVE_INFINITY;
        }
        return C8137c.m35071a(m35051t(j10), m35050s(j10), unit);
    }

    /* JADX INFO: renamed from: C */
    public static final long m35032C(long j10, EnumC1888b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 == f30949d) {
            return Long.MAX_VALUE;
        }
        if (j10 == f30950e) {
            return Long.MIN_VALUE;
        }
        return C8137c.m35072b(m35051t(j10), m35050s(j10), unit);
    }

    /* JADX INFO: renamed from: D */
    public static String m35033D(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f30949d) {
            return "Infinity";
        }
        if (j10 == f30950e) {
            return "-Infinity";
        }
        boolean zM35057z = m35057z(j10);
        StringBuilder sb2 = new StringBuilder();
        if (zM35057z) {
            sb2.append('-');
        }
        long jM35040h = m35040h(j10);
        long jM35042k = m35042k(jM35040h);
        int iM35041j = m35041j(jM35040h);
        int iM35047p = m35047p(jM35040h);
        int iM35049r = m35049r(jM35040h);
        int iM35048q = m35048q(jM35040h);
        int i10 = 0;
        boolean z10 = jM35042k != 0;
        boolean z11 = iM35041j != 0;
        boolean z12 = iM35047p != 0;
        boolean z13 = (iM35049r == 0 && iM35048q == 0) ? false : true;
        if (z10) {
            sb2.append(jM35042k);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM35041j);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM35047p);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iM35049r != 0 || z10 || z11 || z12) {
                m35035a(j10, sb2, iM35049r, iM35048q, 9, "s", false);
            } else if (iM35048q >= 1000000) {
                m35035a(j10, sb2, iM35048q / 1000000, iM35048q % 1000000, 6, "ms", false);
            } else if (iM35048q >= 1000) {
                m35035a(j10, sb2, iM35048q / 1000, iM35048q % 1000, 3, "us", false);
            } else {
                sb2.append(iM35048q);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (zM35057z && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: E */
    public static final long m35034E(long j10) {
        return AbstractC8136b.m35063d(-m35051t(j10), ((int) j10) & 1);
    }

    /* JADX INFO: renamed from: a */
    private static final void m35035a(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String strR0 = StringsKt.m34907r0(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strR0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strR0.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strR0, 0, ((i13 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strR0, 0, i15);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C8135a m35036b(long j10) {
        return new C8135a(j10);
    }

    /* JADX INFO: renamed from: d */
    public static int m35037d(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return Intrinsics.m34622g(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return m35057z(j10) ? -i10 : i10;
    }

    /* JADX INFO: renamed from: e */
    public static long m35038e(long j10) {
        if (!AbstractC1887a.m7351a()) {
            return j10;
        }
        if (m35055x(j10)) {
            long jM35051t = m35051t(j10);
            if (-4611686018426999999L <= jM35051t && jM35051t < 4611686018427000000L) {
                return j10;
            }
            throw new AssertionError(m35051t(j10) + " ns is out of nanoseconds range");
        }
        long jM35051t2 = m35051t(j10);
        if (-4611686018427387903L > jM35051t2 || jM35051t2 >= 4611686018427387904L) {
            throw new AssertionError(m35051t(j10) + " ms is out of milliseconds range");
        }
        long jM35051t3 = m35051t(j10);
        if (-4611686018426L > jM35051t3 || jM35051t3 >= 4611686018427L) {
            return j10;
        }
        throw new AssertionError(m35051t(j10) + " ms is denormalized");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m35039f(long j10, Object obj) {
        return (obj instanceof C8135a) && j10 == ((C8135a) obj).m35058F();
    }

    /* JADX INFO: renamed from: h */
    public static final long m35040h(long j10) {
        return m35057z(j10) ? m35034E(j10) : j10;
    }

    /* JADX INFO: renamed from: j */
    public static final int m35041j(long j10) {
        if (m35056y(j10)) {
            return 0;
        }
        return (int) (m35043l(j10) % ((long) 24));
    }

    /* JADX INFO: renamed from: k */
    public static final long m35042k(long j10) {
        return m35032C(j10, EnumC1888b.DAYS);
    }

    /* JADX INFO: renamed from: l */
    public static final long m35043l(long j10) {
        return m35032C(j10, EnumC1888b.HOURS);
    }

    /* JADX INFO: renamed from: m */
    public static final long m35044m(long j10) {
        return (m35054w(j10) && m35053v(j10)) ? m35051t(j10) : m35032C(j10, EnumC1888b.MILLISECONDS);
    }

    /* JADX INFO: renamed from: n */
    public static final long m35045n(long j10) {
        return m35032C(j10, EnumC1888b.MINUTES);
    }

    /* JADX INFO: renamed from: o */
    public static final long m35046o(long j10) {
        return m35032C(j10, EnumC1888b.SECONDS);
    }

    /* JADX INFO: renamed from: p */
    public static final int m35047p(long j10) {
        if (m35056y(j10)) {
            return 0;
        }
        return (int) (m35045n(j10) % ((long) 60));
    }

    /* JADX INFO: renamed from: q */
    public static final int m35048q(long j10) {
        if (m35056y(j10)) {
            return 0;
        }
        return (int) (m35054w(j10) ? AbstractC8136b.m35067h(m35051t(j10) % ((long) 1000)) : m35051t(j10) % ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS));
    }

    /* JADX INFO: renamed from: r */
    public static final int m35049r(long j10) {
        if (m35056y(j10)) {
            return 0;
        }
        return (int) (m35046o(j10) % ((long) 60));
    }

    /* JADX INFO: renamed from: s */
    private static final EnumC1888b m35050s(long j10) {
        return m35055x(j10) ? EnumC1888b.NANOSECONDS : EnumC1888b.MILLISECONDS;
    }

    /* JADX INFO: renamed from: t */
    private static final long m35051t(long j10) {
        return j10 >> 1;
    }

    /* JADX INFO: renamed from: u */
    public static int m35052u(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m35053v(long j10) {
        return !m35056y(j10);
    }

    /* JADX INFO: renamed from: w */
    private static final boolean m35054w(long j10) {
        return (((int) j10) & 1) == 1;
    }

    /* JADX INFO: renamed from: x */
    private static final boolean m35055x(long j10) {
        return (((int) j10) & 1) == 0;
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m35056y(long j10) {
        return j10 == f30949d || j10 == f30950e;
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m35057z(long j10) {
        return j10 < 0;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ long m35058F() {
        return this.f30951a;
    }

    /* JADX INFO: renamed from: c */
    public int m35059c(long j10) {
        return m35037d(this.f30951a, j10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m35059c(((C8135a) obj).m35058F());
    }

    public boolean equals(Object obj) {
        return m35039f(this.f30951a, obj);
    }

    public int hashCode() {
        return m35052u(this.f30951a);
    }

    public String toString() {
        return m35033D(this.f30951a);
    }
}
