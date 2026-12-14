package p274W9;

import p190P9.AbstractC1948K;
import p250U9.AbstractC2598m;

/* JADX INFO: renamed from: W9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2777c extends AbstractC2780f {

    /* JADX INFO: renamed from: o */
    public static final C2777c f9885o = new C2777c();

    private C2777c() {
        super(AbstractC2784j.f9897c, AbstractC2784j.f9898d, AbstractC2784j.f9899e, AbstractC2784j.f9895a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: f1 */
    public AbstractC1948K mo7642f1(int i10, String str) {
        AbstractC2598m.m10088a(i10);
        return i10 >= AbstractC2784j.f9897c ? AbstractC2598m.m10089b(this, str) : super.mo7642f1(i10, str);
    }

    @Override // p190P9.AbstractC1948K
    public String toString() {
        return "Dispatchers.Default";
    }
}
