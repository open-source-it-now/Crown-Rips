package p207R2;

import android.graphics.Bitmap;
import p110J1.AbstractC1026a;
import p146M1.AbstractC1460a;
import p146M1.InterfaceC1467h;

/* JADX INFO: renamed from: R2.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C2139i extends C2132b {
    protected C2139i(AbstractC1460a abstractC1460a, InterfaceC2146p interfaceC2146p, int i10, int i11) {
        super(abstractC1460a, interfaceC2146p, i10, i11);
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        AbstractC1026a.m3946H("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    protected C2139i(Bitmap bitmap, InterfaceC1467h interfaceC1467h, InterfaceC2146p interfaceC2146p, int i10, int i11) {
        super(bitmap, interfaceC1467h, interfaceC2146p, i10, i11);
    }
}
