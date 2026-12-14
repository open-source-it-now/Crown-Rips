package p104I7;

import java.util.Objects;

/* JADX INFO: renamed from: I7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0963a implements InterfaceC0969g {

    /* JADX INFO: renamed from: c */
    private static final C0963a f3020c;

    /* JADX INFO: renamed from: d */
    private static final C0963a f3021d;

    /* JADX INFO: renamed from: a */
    private final boolean f3022a;

    /* JADX INFO: renamed from: b */
    private final C0973k f3023b;

    static {
        C0973k c0973k = C0973k.f3035b;
        f3020c = new C0963a(true, c0973k);
        f3021d = new C0963a(false, c0973k);
    }

    private C0963a(boolean z10, C0973k c0973k) {
        this.f3022a = z10;
        Objects.requireNonNull(c0973k, "params must not be null");
        this.f3023b = c0973k;
    }

    /* JADX INFO: renamed from: e */
    public static C0963a m3595e(boolean z10) {
        return z10 ? f3020c : f3021d;
    }

    @Override // p104I7.InterfaceC0974l
    /* JADX INFO: renamed from: a */
    public C0973k mo3596a() {
        return this.f3023b;
    }

    @Override // p104I7.InterfaceC0979q
    /* JADX INFO: renamed from: c */
    public StringBuilder mo3598c(StringBuilder sb2) {
        sb2.append(this.f3022a ? "?1" : "?0");
        this.f3023b.m3634o(sb2);
        return sb2;
    }

    @Override // p144M.InterfaceC1457h
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Boolean get() {
        return Boolean.valueOf(this.f3022a);
    }

    @Override // p104I7.InterfaceC0969g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0963a mo3597b(C0973k c0973k) {
        Objects.requireNonNull(c0973k, "params must not be null");
        return c0973k.isEmpty() ? this : new C0963a(this.f3022a, c0973k);
    }
}
