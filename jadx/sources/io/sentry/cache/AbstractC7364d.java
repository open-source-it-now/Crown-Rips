package io.sentry.cache;

import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7583r0;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: io.sentry.cache.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC7364d {

    /* JADX INFO: renamed from: a */
    private static final Charset f28976a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    static void m31926a(C7725w3 c7725w3, String str, String str2) {
        File fileM31927b = m31927b(c7725w3, str);
        if (fileM31927b == null) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Cache dir is not set, cannot delete from scope cache", new Object[0]);
            return;
        }
        File file = new File(fileM31927b, str2);
        c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Deleting %s from scope cache", str2);
        if (file.delete()) {
            return;
        }
        c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Failed to delete: %s", file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: b */
    static File m31927b(C7725w3 c7725w3, String str) {
        String cacheDirPath = c7725w3.getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        File file = new File(cacheDirPath, str);
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: c */
    static Object m31928c(C7725w3 c7725w3, String str, String str2, Class cls, InterfaceC7583r0 interfaceC7583r0) {
        File fileM31927b = m31927b(c7725w3, str);
        if (fileM31927b == null) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Cache dir is not set, cannot read from scope cache", new Object[0]);
            return null;
        }
        File file = new File(fileM31927b, str2);
        if (file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f28976a));
                try {
                    Object objMo30265c = interfaceC7583r0 == null ? c7725w3.getSerializer().mo30265c(bufferedReader, cls) : c7725w3.getSerializer().mo30267e(bufferedReader, cls, interfaceC7583r0);
                    bufferedReader.close();
                    return objMo30265c;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                c7725w3.getLogger().mo30528a(EnumC7422f3.ERROR, th3, "Error reading entity from scope cache: %s", str2);
            }
        } else {
            c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "No entry stored for %s", str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    static void m31929d(C7725w3 c7725w3, Object obj, String str, String str2) {
        File fileM31927b = m31927b(c7725w3, str);
        if (fileM31927b == null) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileM31927b, str2));
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f28976a));
                try {
                    c7725w3.getSerializer().mo30263a(obj, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            c7725w3.getLogger().mo30528a(EnumC7422f3.ERROR, th5, "Error persisting entity: %s", str2);
        }
    }
}
