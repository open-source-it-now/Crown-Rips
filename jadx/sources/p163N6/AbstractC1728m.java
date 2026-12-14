package p163N6;

import android.util.Base64;
import expo.modules.filesystem.legacy.EncodingType;
import expo.modules.filesystem.legacy.ReadingOptions;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import p573u8.AbstractC9147b;

/* JADX INFO: renamed from: N6.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1728m {
    /* JADX INFO: renamed from: a */
    private static final byte[] m6791a(InputStream inputStream, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int i12 = inputStream.read(bArr, i11, i10 - i11);
            if (i12 <= 0) {
                break;
            }
            i11 += i12;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: b */
    private static final byte[] m6792b(InputStream inputStream, ReadingOptions readingOptions) throws IOException {
        if (readingOptions.getLength() == null || readingOptions.getPosition() == null) {
            return AbstractC9147b.m39312c(inputStream);
        }
        m6794d(inputStream, readingOptions.getPosition().intValue());
        return m6791a(inputStream, readingOptions.getLength().intValue());
    }

    /* JADX INFO: renamed from: c */
    public static final String m6793c(InputStream inputStream, EncodingType encodingType, ReadingOptions options) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(options, "options");
        byte[] bArrM6792b = m6792b(inputStream, options);
        if (encodingType != EncodingType.BASE64) {
            return new String(bArrM6792b, Charsets.UTF_8);
        }
        String strEncodeToString = Base64.encodeToString(bArrM6792b, 2);
        Intrinsics.m34619d(strEncodeToString);
        return strEncodeToString;
    }

    /* JADX INFO: renamed from: d */
    private static final void m6794d(InputStream inputStream, long j10) throws IOException {
        while (j10 > 0) {
            long jSkip = inputStream.skip(j10);
            if (jSkip > 0) {
                j10 -= jSkip;
            } else if (inputStream.read() == -1) {
                return;
            } else {
                j10--;
            }
        }
    }
}
