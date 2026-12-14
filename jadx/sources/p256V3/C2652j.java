package p256V3;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: V3.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2652j {

    /* JADX INFO: renamed from: c */
    public static final a f9377c = new a(null);

    /* JADX INFO: renamed from: a */
    private final CharsetDecoder f9378a;

    /* JADX INFO: renamed from: b */
    private byte[] f9379b;

    /* JADX INFO: renamed from: V3.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2652j(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "newDecoder(...)");
        this.f9378a = charsetDecoderNewDecoder;
    }

    /* JADX INFO: renamed from: a */
    public final String m10266a(byte[] data, int i10) {
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArr = this.f9379b;
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length + i10];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            System.arraycopy(data, 0, bArr2, bArr.length, i10);
            i10 += bArr.length;
            data = bArr2;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(data, 0, i10);
        byte[] bArr3 = null;
        boolean z10 = false;
        int i11 = 0;
        CharBuffer charBufferDecode = null;
        while (!z10 && i11 < 4) {
            try {
                charBufferDecode = this.f9378a.decode(byteBufferWrap);
                z10 = true;
            } catch (CharacterCodingException unused) {
                i11++;
                byteBufferWrap = ByteBuffer.wrap(data, 0, i10 - i11);
            }
        }
        if (z10 && i11 > 0) {
            bArr3 = new byte[i11];
            System.arraycopy(data, i10 - i11, bArr3, 0, i11);
        }
        this.f9379b = bArr3;
        if (!z10) {
            AbstractC1026a.m3944F("ReactNative", "failed to decode string from byte array");
            return "";
        }
        if (charBufferDecode == null) {
            return "";
        }
        char[] cArrArray = charBufferDecode.array();
        Intrinsics.checkNotNullExpressionValue(cArrArray, "array(...)");
        return new String(cArrArray, 0, charBufferDecode.length());
    }
}
