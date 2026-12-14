package expo.modules.crypto.aes.objects;

import com.google.firebase.analytics.FirebaseAnalytics;
import expo.modules.crypto.aes.records.SealedDataConfig;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import p091H6.C0878f;
import p103I6.AbstractC0961b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\fB!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0014\u0010 \u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001bR\u0014\u0010\"\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001bR\u0014\u0010$\u001a\u00020\u00198@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001bR\u0011\u0010&\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b%\u0010\u0014R\u0011\u0010(\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b'\u0010\u0014R\u0011\u0010*\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b)\u0010\u0014R\u0011\u0010,\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b+\u0010\u0014R\u0011\u0010/\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0011\u00101\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b0\u0010.R\u0011\u00103\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b2\u0010.¨\u00064"}, m34231d2 = {"Lexpo/modules/crypto/aes/objects/SealedData;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Lexpo/modules/crypto/aes/records/SealedDataConfig;", "config", "", FirebaseAnalytics.Param.CONTENT, "<init>", "(Lexpo/modules/crypto/aes/records/SealedDataConfig;[B)V", "iv", "", "ciphertextLength", "tagLength", "([BII)V", "ciphertextWithTag", "([B[BI)V", "", "withTag", "f1", "(Z)[B", "j", "()I", "c", "Lexpo/modules/crypto/aes/records/SealedDataConfig;", "d", "[B", "Ljava/nio/ByteBuffer;", "H1", "()Ljava/nio/ByteBuffer;", "ivBuffer", "K1", "tagBuffer", "q1", "combinedBuffer", "g1", "ciphertextBuffer", "N1", "taggedCiphertextBuffer", "v1", "combinedSize", "J1", "ivSize", "M1", "tagSize", "k1", "ciphertextSize", "I1", "()[B", "ivBytes", "L1", "tagBytes", "m1", "combinedArray", "expo-crypto_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class SealedData extends SharedObject {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SealedDataConfig config;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final byte[] content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SealedData(SealedDataConfig config, byte[] content) throws C0878f {
        super(null, 1, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(content, "content");
        this.config = config;
        this.content = content;
        if (content.length < m26665J1() + m26667M1()) {
            throw new C0878f();
        }
    }

    /* JADX INFO: renamed from: H1 */
    private final ByteBuffer m26660H1() {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.content, 0, m26665J1());
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        return byteBufferWrap;
    }

    /* JADX INFO: renamed from: K1 */
    private final ByteBuffer m26661K1() {
        byte[] bArr = this.content;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, bArr.length - m26667M1(), m26667M1());
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        return byteBufferWrap;
    }

    /* JADX INFO: renamed from: g1 */
    private final ByteBuffer m26662g1() {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.content, m26665J1(), m26670k1());
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        return byteBufferWrap;
    }

    /* JADX INFO: renamed from: q1 */
    private final ByteBuffer m26663q1() {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.content);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        return byteBufferWrap;
    }

    /* JADX INFO: renamed from: I1 */
    public final byte[] m26664I1() {
        return AbstractC0961b.m3588c(m26660H1());
    }

    /* JADX INFO: renamed from: J1 */
    public final int m26665J1() {
        return this.config.getIvLength();
    }

    /* JADX INFO: renamed from: L1 */
    public final byte[] m26666L1() {
        return AbstractC0961b.m3588c(m26661K1());
    }

    /* JADX INFO: renamed from: M1 */
    public final int m26667M1() {
        return this.config.getTagLength();
    }

    /* JADX INFO: renamed from: N1 */
    public final ByteBuffer m26668N1() {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.content, m26665J1(), m26670k1() + m26667M1());
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        return byteBufferWrap;
    }

    /* JADX INFO: renamed from: f1 */
    public final byte[] m26669f1(boolean withTag) {
        return AbstractC0961b.m3588c(withTag ? m26668N1() : m26662g1());
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    /* JADX INFO: renamed from: j */
    public int mo26658j() {
        return this.content.length;
    }

    /* JADX INFO: renamed from: k1 */
    public final int m26670k1() {
        return (m26672v1() - m26665J1()) - m26667M1();
    }

    /* JADX INFO: renamed from: m1 */
    public final byte[] m26671m1() {
        byte[] bArrArray = m26663q1().array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    /* JADX INFO: renamed from: v1 */
    public final int m26672v1() {
        return this.content.length;
    }

    public SealedData(byte[] iv, int i10, int i11) {
        Intrinsics.checkNotNullParameter(iv, "iv");
        SealedDataConfig sealedDataConfig = new SealedDataConfig(iv.length, i11);
        byte[] bArr = new byte[iv.length + i10 + i11];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Intrinsics.m34619d(byteBufferWrap);
        byteBufferWrap.put(iv);
        Unit unit = Unit.f30640a;
        this(sealedDataConfig, bArr);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SealedData(byte[] iv, byte[] ciphertextWithTag, int i10) {
        this(new SealedDataConfig(iv.length, i10), AbstractC7967j.m34424t(iv, ciphertextWithTag));
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(ciphertextWithTag, "ciphertextWithTag");
    }
}
