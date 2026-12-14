package io.sentry.android.core;

import android.content.Context;
import io.sentry.AbstractC6964J3;
import io.sentry.InterfaceC7411e0;
import io.sentry.util.C7678a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: io.sentry.android.core.z0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC7246z0 {

    /* JADX INFO: renamed from: a */
    static String f28488a;

    /* JADX INFO: renamed from: b */
    private static final Charset f28489b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c */
    protected static final C7678a f28490c = new C7678a();

    /* JADX INFO: renamed from: a */
    public static String m31489a(Context context) {
        InterfaceC7411e0 interfaceC7411e0M33360a = f28490c.m33360a();
        try {
            if (f28488a == null) {
                File file = new File(context.getFilesDir(), "INSTALLATION");
                try {
                    if (!file.exists()) {
                        String strM31491c = m31491c(file);
                        f28488a = strM31491c;
                        if (interfaceC7411e0M33360a != null) {
                            interfaceC7411e0M33360a.close();
                        }
                        return strM31491c;
                    }
                    f28488a = m31490b(file);
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            String str = f28488a;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return str;
        } catch (Throwable th2) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    static String m31490b(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            String str = new String(bArr, f28489b);
            randomAccessFile.close();
            return str;
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    static String m31491c(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            String strM30539a = AbstractC6964J3.m30539a();
            fileOutputStream.write(strM30539a.getBytes(f28489b));
            fileOutputStream.flush();
            fileOutputStream.close();
            return strM30539a;
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
