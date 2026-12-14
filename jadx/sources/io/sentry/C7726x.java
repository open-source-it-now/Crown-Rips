package io.sentry;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7726x implements InterfaceC6990P {

    /* JADX INFO: renamed from: b */
    private static final Charset f29979b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    private final InterfaceC7419f0 f29980a;

    public C7726x(InterfaceC7419f0 interfaceC7419f0) {
        this.f29980a = interfaceC7419f0;
    }

    /* JADX INFO: renamed from: b */
    private C7585r2 m33631b(byte[] bArr, int i10, int i11) {
        StringReader stringReader = new StringReader(new String(bArr, i10, i11, f29979b));
        try {
            C7585r2 c7585r2 = (C7585r2) this.f29980a.mo30265c(stringReader, C7585r2.class);
            stringReader.close();
            return c7585r2;
        } catch (Throwable th) {
            try {
                stringReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private C7017U2 m33632c(byte[] bArr, int i10, int i11) {
        StringReader stringReader = new StringReader(new String(bArr, i10, i11, f29979b));
        try {
            C7017U2 c7017u2 = (C7017U2) this.f29980a.mo30265c(stringReader, C7017U2.class);
            stringReader.close();
            return c7017u2;
        } catch (Throwable th) {
            try {
                stringReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6990P
    /* JADX INFO: renamed from: a */
    public C7580q2 mo30572a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        int i11 = -1;
        while (true) {
            try {
                int i12 = inputStream.read(bArr);
                if (i12 <= 0) {
                    break;
                }
                for (int i13 = 0; i11 == -1 && i13 < i12; i13++) {
                    if (bArr[i13] == 10) {
                        i11 = i10 + i13;
                        break;
                    }
                }
                byteArrayOutputStream.write(bArr, 0, i12);
                i10 += i12;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length == 0) {
            throw new IllegalArgumentException("Empty stream.");
        }
        if (i11 == -1) {
            throw new IllegalArgumentException("Envelope contains no header.");
        }
        C7585r2 c7585r2M33631b = m33631b(byteArray, 0, i11);
        if (c7585r2M33631b == null) {
            throw new IllegalArgumentException("Envelope header is null.");
        }
        int i14 = i11 + 1;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i15 = i14;
            while (true) {
                if (i15 >= byteArray.length) {
                    i15 = -1;
                    break;
                }
                if (byteArray[i15] == 10) {
                    break;
                }
                i15++;
            }
            if (i15 == -1) {
                throw new IllegalArgumentException("Invalid envelope. Item at index '" + arrayList.size() + "'. has no header delimiter.");
            }
            C7017U2 c7017u2M33632c = m33632c(byteArray, i14, i15 - i14);
            if (c7017u2M33632c == null || c7017u2M33632c.m30736a() <= 0) {
                throw new IllegalArgumentException("Item header at index '" + arrayList.size() + "' is null or empty.");
            }
            int iM30736a = c7017u2M33632c.m30736a() + i15;
            int i16 = iM30736a + 1;
            if (i16 > byteArray.length) {
                throw new IllegalArgumentException("Invalid length for item at index '" + arrayList.size() + "'. Item is '" + i16 + "' bytes. There are '" + byteArray.length + "' in the buffer.");
            }
            arrayList.add(new C7012T2(c7017u2M33632c, Arrays.copyOfRange(byteArray, i15 + 1, i16)));
            if (i16 == byteArray.length) {
                break;
            }
            i14 = iM30736a + 2;
            if (i14 == byteArray.length) {
                if (byteArray[i16] == 10) {
                    break;
                }
                throw new IllegalArgumentException("Envelope has invalid data following an item.");
            }
        }
        C7580q2 c7580q2 = new C7580q2(c7585r2M33631b, arrayList);
        byteArrayOutputStream.close();
        return c7580q2;
    }
}
