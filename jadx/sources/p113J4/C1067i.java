package p113J4;

import p041D4.InterfaceC0440b;

/* JADX INFO: renamed from: J4.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1067i implements InterfaceC0440b {

    /* JADX INFO: renamed from: J4.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C1067i f3460a = new C1067i();
    }

    /* JADX INFO: renamed from: a */
    public static C1067i m4111a() {
        return a.f3460a;
    }

    /* JADX INFO: renamed from: c */
    public static int m4112c() {
        return AbstractC1064f.m4102c();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(m4112c());
    }
}
