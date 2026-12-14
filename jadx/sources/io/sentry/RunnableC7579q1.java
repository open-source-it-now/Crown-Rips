package io.sentry;

import io.sentry.cache.C7366f;
import io.sentry.cache.InterfaceC7367g;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Date;

/* JADX INFO: renamed from: io.sentry.q1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class RunnableC7579q1 implements Runnable {

    /* JADX INFO: renamed from: c */
    private static final Charset f29580c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    private final C7725w3 f29581a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7046a0 f29582b;

    RunnableC7579q1(C7725w3 c7725w3, InterfaceC7046a0 interfaceC7046a0) {
        this.f29581a = c7725w3;
        this.f29582b = interfaceC7046a0;
    }

    /* JADX INFO: renamed from: a */
    private Date m32966a(File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f29580c));
            try {
                String line = bufferedReader.readLine();
                this.f29581a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Crash marker file has %s timestamp.", line);
                Date dateM32409f = AbstractC7487l.m32409f(line);
                bufferedReader.close();
                return dateM32409f;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            this.f29581a.getLogger().mo30529b(EnumC7422f3.ERROR, "Error reading the crash marker file.", e10);
            return null;
        } catch (IllegalArgumentException e11) {
            this.f29581a.getLogger().mo30528a(EnumC7422f3.ERROR, e11, "Error converting the crash timestamp.", new Object[0]);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String cacheDirPath = this.f29581a.getCacheDirPath();
        if (cacheDirPath == null) {
            this.f29581a.getLogger().mo30530c(EnumC7422f3.INFO, "Cache dir is not set, not finalizing the previous session.", new Object[0]);
            return;
        }
        if (!this.f29581a.isEnableAutoSessionTracking()) {
            this.f29581a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Session tracking is disabled, bailing from previous session finalizer.", new Object[0]);
            return;
        }
        InterfaceC7367g envelopeDiskCache = this.f29581a.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof C7366f) && !((C7366f) envelopeDiskCache).m31944H()) {
            this.f29581a.getLogger().mo30530c(EnumC7422f3.WARNING, "Timed out waiting to flush previous session to its own file in session finalizer.", new Object[0]);
            return;
        }
        File fileM31930A = C7366f.m31930A(cacheDirPath);
        InterfaceC7419f0 serializer = this.f29581a.getSerializer();
        if (fileM31930A.exists()) {
            this.f29581a.getLogger().mo30530c(EnumC7422f3.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileM31930A), f29580c));
                try {
                    C6974L3 c6974l3 = (C6974L3) serializer.mo30265c(bufferedReader, C6974L3.class);
                    if (c6974l3 == null) {
                        this.f29581a.getLogger().mo30530c(EnumC7422f3.ERROR, "Stream from path %s resulted in a null envelope.", fileM31930A.getAbsolutePath());
                    } else {
                        File file = new File(this.f29581a.getCacheDirPath(), ".sentry-native/last_crash");
                        C6974L3.b bVarM30584l = c6974l3.m30584l();
                        C6974L3.b bVar = C6974L3.b.Crashed;
                        if (bVarM30584l == bVar) {
                            C7516n2 c7516n2M32479a = C7516n2.m32479a();
                            c7516n2M32479a.m32481c();
                            c7516n2M32479a.m32482d(true);
                        } else if (file.exists()) {
                            this.f29581a.getLogger().mo30530c(EnumC7422f3.INFO, "Crash marker file exists, last Session is gonna be Crashed.", new Object[0]);
                            Date dateM32966a = m32966a(file);
                            c6974l3.m30588p(bVar, null, true);
                            c6974l3.m30577d(dateM32966a);
                        } else if (c6974l3.m30579f() == null) {
                            c6974l3.m30576c();
                        }
                        if (file.exists() && !file.delete()) {
                            this.f29581a.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to delete the crash marker file. %s.", file.getAbsolutePath());
                        }
                        this.f29582b.m30831w(C7580q2.m32967a(serializer, c6974l3, this.f29581a.getSdkVersion()));
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                this.f29581a.getLogger().mo30529b(EnumC7422f3.ERROR, "Error processing previous session.", th3);
            }
            if (fileM31930A.delete()) {
                return;
            }
            this.f29581a.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to delete the previous session file.", new Object[0]);
        }
    }
}
