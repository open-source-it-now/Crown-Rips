package p103I6;

import android.util.Base64;
import expo.modules.crypto.aes.enums.DataFormat;
import expo.modules.crypto.aes.enums.KeyEncoding;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: renamed from: I6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0961b {

    /* JADX INFO: renamed from: I6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3018a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f3019b;

        static {
            int[] iArr = new int[KeyEncoding.values().length];
            try {
                iArr[KeyEncoding.HEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KeyEncoding.BASE64.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3018a = iArr;
            int[] iArr2 = new int[DataFormat.values().length];
            try {
                iArr2[DataFormat.BYTES.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[DataFormat.BASE64.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f3019b = iArr2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m3587b(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m3588c(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public static final String m3589d(byte[] bArr, KeyEncoding encoding) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        int i10 = a.f3018a[encoding.ordinal()];
        if (i10 == 1) {
            return m3591f(bArr);
        }
        if (i10 == 2) {
            return m3587b(bArr);
        }
        throw new C8206k();
    }

    /* JADX INFO: renamed from: e */
    public static final Object m3590e(byte[] bArr, DataFormat dataFormat) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int i10 = dataFormat == null ? -1 : a.f3019b[dataFormat.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return bArr;
        }
        if (i10 == 2) {
            return m3587b(bArr);
        }
        throw new C8206k();
    }

    /* JADX INFO: renamed from: f */
    public static final String m3591f(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return AbstractC7967j.m34492h0(bArr, "", null, null, 0, null, new Function1() { // from class: I6.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC0961b.m3592g(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final CharSequence m3592g(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
