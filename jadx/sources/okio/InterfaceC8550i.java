package okio;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: okio.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8550i extends InterfaceC8537E, WritableByteChannel {
    /* JADX INFO: renamed from: A1 */
    InterfaceC8550i mo36945A1(long j10);

    /* JADX INFO: renamed from: B0 */
    InterfaceC8550i mo36947B0(String str);

    /* JADX INFO: renamed from: C1 */
    OutputStream mo36949C1();

    /* JADX INFO: renamed from: N */
    InterfaceC8550i mo36957N();

    /* JADX INFO: renamed from: N0 */
    InterfaceC8550i mo36958N0(String str, int i10, int i11);

    /* JADX INFO: renamed from: P0 */
    long mo36961P0(InterfaceC8538F interfaceC8538F);

    /* JADX INFO: renamed from: Q0 */
    InterfaceC8550i mo36963Q0(long j10);

    @Override // okio.InterfaceC8537E, java.io.Flushable
    void flush();

    /* JADX INFO: renamed from: l */
    C8549h mo36999l();

    /* JADX INFO: renamed from: l0 */
    InterfaceC8550i mo36984l0();

    /* JADX INFO: renamed from: p1 */
    InterfaceC8550i mo36988p1(C8552k c8552k);

    InterfaceC8550i write(byte[] bArr);

    InterfaceC8550i write(byte[] bArr, int i10, int i11);

    InterfaceC8550i writeByte(int i10);

    InterfaceC8550i writeInt(int i10);

    InterfaceC8550i writeShort(int i10);
}
