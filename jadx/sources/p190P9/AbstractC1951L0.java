package p190P9;

import p250U9.AbstractC2598m;

/* JADX INFO: renamed from: P9.L0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1951L0 extends AbstractC1948K {
    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: f1 */
    public AbstractC1948K mo7642f1(int i10, String str) {
        AbstractC2598m.m10088a(i10);
        return AbstractC2598m.m10089b(this, str);
    }

    /* JADX INFO: renamed from: k1 */
    public abstract AbstractC1951L0 mo7648k1();

    /* JADX INFO: renamed from: m1 */
    protected final String m7649m1() {
        AbstractC1951L0 abstractC1951L0Mo7648k1;
        AbstractC1951L0 abstractC1951L0M7740c = C1995f0.m7740c();
        if (this == abstractC1951L0M7740c) {
            return "Dispatchers.Main";
        }
        try {
            abstractC1951L0Mo7648k1 = abstractC1951L0M7740c.mo7648k1();
        } catch (UnsupportedOperationException unused) {
            abstractC1951L0Mo7648k1 = null;
        }
        if (this == abstractC1951L0Mo7648k1) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
