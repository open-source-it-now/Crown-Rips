package p207R2;

import android.graphics.Bitmap;
import p146M1.AbstractC1460a;
import p146M1.InterfaceC1467h;

/* JADX INFO: renamed from: R2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2136f extends InterfaceC2134d {
    /* JADX INFO: renamed from: E */
    static InterfaceC2136f m8179E(Bitmap bitmap, InterfaceC1467h interfaceC1467h, InterfaceC2146p interfaceC2146p, int i10, int i11) {
        return C2132b.m8171m1() ? new C2132b(bitmap, interfaceC1467h, interfaceC2146p, i10, i11) : new C2139i(bitmap, interfaceC1467h, interfaceC2146p, i10, i11);
    }

    /* JADX INFO: renamed from: U0 */
    static InterfaceC2136f m8180U0(Bitmap bitmap, InterfaceC1467h interfaceC1467h, InterfaceC2146p interfaceC2146p, int i10) {
        return m8179E(bitmap, interfaceC1467h, interfaceC2146p, i10, 0);
    }

    /* JADX INFO: renamed from: W0 */
    static InterfaceC2136f m8181W0(AbstractC1460a abstractC1460a, InterfaceC2146p interfaceC2146p, int i10, int i11) {
        return C2132b.m8171m1() ? new C2132b(abstractC1460a, interfaceC2146p, i10, i11) : new C2139i(abstractC1460a, interfaceC2146p, i10, i11);
    }

    /* JADX INFO: renamed from: x1 */
    static InterfaceC2136f m8182x1(AbstractC1460a abstractC1460a, InterfaceC2146p interfaceC2146p, int i10) {
        return m8181W0(abstractC1460a, interfaceC2146p, i10, 0);
    }

    /* JADX INFO: renamed from: F1 */
    int mo8172F1();

    /* JADX INFO: renamed from: P */
    AbstractC1460a mo8173P();

    /* JADX INFO: renamed from: c0 */
    int mo8175c0();
}
