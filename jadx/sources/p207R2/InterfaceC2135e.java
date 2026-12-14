package p207R2;

import java.io.Closeable;
import p146M1.InterfaceC1463d;
import p567u2.InterfaceC9114a;

/* JADX INFO: renamed from: R2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2135e extends Closeable, InterfaceC2143m, InterfaceC1463d, InterfaceC9114a {
    /* JADX INFO: renamed from: D1 */
    boolean mo8163D1();

    /* JADX INFO: renamed from: K0 */
    InterfaceC2146p mo8165K0();

    /* JADX INFO: renamed from: S0 */
    InterfaceC2143m mo8166S0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getHeight();

    int getWidth();

    boolean isClosed();

    /* JADX INFO: renamed from: y */
    int mo8176y();
}
