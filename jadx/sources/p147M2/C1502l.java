package p147M2;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import p026C1.C0274d;
import p026C1.C0277g;
import p026C1.InterfaceC0276f;
import p026C1.InterfaceC0281k;

/* JADX INFO: renamed from: M2.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1502l implements InterfaceC1507q {

    /* JADX INFO: renamed from: a */
    private InterfaceC1503m f4845a;

    public C1502l(InterfaceC1503m interfaceC1503m) {
        this.f4845a = interfaceC1503m;
    }

    /* JADX INFO: renamed from: b */
    private static C0277g m5562b(C0274d c0274d, InterfaceC0276f interfaceC0276f) {
        return m5563c(c0274d, interfaceC0276f, Executors.newSingleThreadExecutor());
    }

    /* JADX INFO: renamed from: c */
    private static C0277g m5563c(C0274d c0274d, InterfaceC0276f interfaceC0276f, Executor executor) {
        return new C0277g(interfaceC0276f, c0274d.m1039h(), new C0277g.c(c0274d.m1042k(), c0274d.m1041j(), c0274d.m1037f()), c0274d.m1036e(), c0274d.m1035d(), c0274d.m1038g(), executor, c0274d.m1040i());
    }

    @Override // p147M2.InterfaceC1507q
    /* JADX INFO: renamed from: a */
    public InterfaceC0281k mo5564a(C0274d c0274d) {
        return m5562b(c0274d, this.f4845a.mo5565a(c0274d));
    }
}
