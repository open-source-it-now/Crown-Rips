package p207R2;

import java.util.Map;

/* JADX INFO: renamed from: R2.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2144n implements InterfaceC2143m {

    /* JADX INFO: renamed from: a */
    private final int f7304a;

    /* JADX INFO: renamed from: b */
    private final int f7305b;

    /* JADX INFO: renamed from: c */
    private final int f7306c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2146p f7307d;

    /* JADX INFO: renamed from: e */
    private final Map f7308e;

    public C2144n(int i10, int i11, int i12, InterfaceC2146p interfaceC2146p, Map map) {
        this.f7304a = i10;
        this.f7305b = i11;
        this.f7306c = i12;
        this.f7307d = interfaceC2146p;
        this.f7308e = map;
    }

    @Override // p207R2.InterfaceC2142l, p567u2.InterfaceC9114a
    public Map getExtras() {
        return this.f7308e;
    }

    @Override // p207R2.InterfaceC2143m
    public int getHeight() {
        return this.f7305b;
    }

    @Override // p207R2.InterfaceC2143m
    public int getWidth() {
        return this.f7304a;
    }
}
