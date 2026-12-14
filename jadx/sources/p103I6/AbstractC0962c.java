package p103I6;

import expo.modules.crypto.aes.objects.SealedData;
import java.nio.ByteBuffer;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0962c {
    /* JADX INFO: renamed from: a */
    public static final ByteBuffer m3593a(Cipher cipher, SealedData sealedData) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        Intrinsics.checkNotNullParameter(cipher, "<this>");
        Intrinsics.checkNotNullParameter(sealedData, "sealedData");
        ByteBuffer byteBufferM26668N1 = sealedData.m26668N1();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(cipher.getOutputSize(byteBufferM26668N1.remaining()));
        cipher.doFinal(byteBufferM26668N1, byteBufferAllocate);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "also(...)");
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: b */
    public static final SealedData m3594b(Cipher cipher, ByteBuffer plaintext) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        Intrinsics.checkNotNullParameter(cipher, "<this>");
        Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        int iRemaining = plaintext.remaining();
        int outputSize = cipher.getOutputSize(iRemaining) - iRemaining;
        byte[] iv = cipher.getIV();
        Intrinsics.checkNotNullExpressionValue(iv, "getIV(...)");
        SealedData sealedData = new SealedData(iv, iRemaining, outputSize);
        cipher.doFinal(plaintext, sealedData.m26668N1());
        return sealedData;
    }
}
