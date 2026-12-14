package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: okio.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8551j extends InterfaceC8538F, ReadableByteChannel {
    /* JADX INFO: renamed from: C */
    InputStream mo36853C();

    /* JADX INFO: renamed from: E1 */
    long mo36854E1();

    /* JADX INFO: renamed from: G0 */
    boolean mo36855G0(long j10, C8552k c8552k);

    /* JADX INFO: renamed from: G1 */
    int mo36856G1(C8563v c8563v);

    /* JADX INFO: renamed from: H0 */
    String mo36857H0(Charset charset);

    /* JADX INFO: renamed from: J */
    C8549h mo36858J();

    /* JADX INFO: renamed from: K */
    C8552k mo36859K(long j10);

    /* JADX INFO: renamed from: R0 */
    C8552k mo36860R0();

    /* JADX INFO: renamed from: X0 */
    boolean mo36861X0(long j10);

    /* JADX INFO: renamed from: Y */
    byte[] mo36862Y();

    /* JADX INFO: renamed from: Z */
    long mo36863Z(C8552k c8552k);

    /* JADX INFO: renamed from: b0 */
    boolean mo36864b0();

    /* JADX INFO: renamed from: e1 */
    String mo36866e1();

    /* JADX INFO: renamed from: h1 */
    byte[] mo36869h1(long j10);

    /* JADX INFO: renamed from: i0 */
    void mo36871i0(C8549h c8549h, long j10);

    /* JADX INFO: renamed from: k0 */
    long mo36873k0(C8552k c8552k);

    /* JADX INFO: renamed from: l */
    C8549h mo36874l();

    /* JADX INFO: renamed from: l1 */
    String mo36875l1();

    /* JADX INFO: renamed from: m0 */
    long mo36876m0();

    /* JADX INFO: renamed from: o0 */
    String mo36878o0(long j10);

    InterfaceC8551j peek();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    /* JADX INFO: renamed from: s1 */
    long mo36880s1(InterfaceC8537E interfaceC8537E);

    void skip(long j10);

    /* JADX INFO: renamed from: y1 */
    void mo36882y1(long j10);
}
