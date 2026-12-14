package p621y6;

import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: y6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9398e {
    /* JADX INFO: renamed from: b */
    public static final String m40046b(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[8192];
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        Unit unit = Unit.f30640a;
                        AbstractC9148c.m39313a(fileInputStream, null);
                        byte[] bArrDigest = messageDigest.digest();
                        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                        return AbstractC7967j.m34492h0(bArrDigest, "", null, null, 0, null, new Function1() { // from class: y6.d
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AbstractC9398e.m40047c(((Byte) obj).byteValue());
                            }
                        }, 30, null);
                    }
                    messageDigest.update(bArr, 0, i10);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(fileInputStream, th);
                        throw th2;
                    }
                }
                e.printStackTrace();
                return null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final CharSequence m40047c(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
