package p104I7;

import java.math.BigDecimal;
import java.util.Objects;

/* JADX INFO: renamed from: I7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0965c implements InterfaceC0971i {

    /* JADX INFO: renamed from: c */
    private static final BigDecimal f3026c = new BigDecimal(1000);

    /* JADX INFO: renamed from: a */
    private final long f3027a;

    /* JADX INFO: renamed from: b */
    private final C0973k f3028b;

    private C0965c(long j10, C0973k c0973k) {
        if (j10 < -999999999999999L || j10 > 999999999999999L) {
            throw new IllegalArgumentException("value must be in the range from -999999999999999 to 999999999999999");
        }
        this.f3027a = j10;
        Objects.requireNonNull(c0973k, "params must not be null");
        this.f3028b = c0973k;
    }

    /* JADX INFO: renamed from: e */
    public static C0965c m3604e(long j10) {
        return new C0965c(j10, C0973k.f3035b);
    }

    /* JADX INFO: renamed from: f */
    public static C0965c m3605f(BigDecimal bigDecimal) {
        Objects.requireNonNull(bigDecimal, "value must not be null");
        return m3604e(bigDecimal.multiply(f3026c).longValue());
    }

    @Override // p104I7.InterfaceC0974l
    /* JADX INFO: renamed from: a */
    public C0973k mo3596a() {
        return this.f3028b;
    }

    @Override // p104I7.InterfaceC0979q
    /* JADX INFO: renamed from: c */
    public StringBuilder mo3598c(StringBuilder sb2) {
        long j10 = this.f3027a;
        String str = j10 < 0 ? "-" : "";
        long jAbs = Math.abs(j10);
        long j11 = jAbs / 1000;
        long j12 = jAbs % 1000;
        if (j12 % 10 == 0) {
            j12 /= 10;
        }
        if (j12 % 10 == 0) {
            j12 /= 10;
        }
        sb2.append(str);
        sb2.append(Long.toString(j11));
        sb2.append('.');
        sb2.append(Long.toString(j12));
        this.f3028b.m3634o(sb2);
        return sb2;
    }

    @Override // p144M.InterfaceC1457h
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public BigDecimal get() {
        return BigDecimal.valueOf(this.f3027a, 3);
    }

    @Override // p104I7.InterfaceC0969g
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C0965c mo3597b(C0973k c0973k) {
        Objects.requireNonNull(c0973k, "params must not be null");
        return c0973k.isEmpty() ? this : new C0965c(this.f3027a, c0973k);
    }
}
