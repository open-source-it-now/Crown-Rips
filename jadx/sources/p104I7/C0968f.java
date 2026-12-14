package p104I7;

import java.util.Objects;

/* JADX INFO: renamed from: I7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0968f implements InterfaceC0971i {

    /* JADX INFO: renamed from: a */
    private final long f3032a;

    /* JADX INFO: renamed from: b */
    private final C0973k f3033b;

    private C0968f(long j10, C0973k c0973k) {
        if (j10 < -999999999999999L || j10 > 999999999999999L) {
            throw new IllegalArgumentException("value must be in the range from -999999999999999 to 999999999999999");
        }
        this.f3032a = j10;
        Objects.requireNonNull(c0973k, "params must not be null");
        this.f3033b = c0973k;
    }

    /* JADX INFO: renamed from: e */
    public static C0968f m3614e(long j10) {
        return new C0968f(j10, C0973k.f3035b);
    }

    @Override // p104I7.InterfaceC0974l
    /* JADX INFO: renamed from: a */
    public C0973k mo3596a() {
        return this.f3033b;
    }

    @Override // p104I7.InterfaceC0979q
    /* JADX INFO: renamed from: c */
    public StringBuilder mo3598c(StringBuilder sb2) {
        sb2.append(Long.toString(this.f3032a));
        this.f3033b.m3634o(sb2);
        return sb2;
    }

    @Override // p144M.InterfaceC1457h
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long get() {
        return Long.valueOf(this.f3032a);
    }

    @Override // p104I7.InterfaceC0969g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0968f mo3597b(C0973k c0973k) {
        Objects.requireNonNull(c0973k, "params must not be null");
        return c0973k.isEmpty() ? this : new C0968f(this.f3032a, c0973k);
    }
}
