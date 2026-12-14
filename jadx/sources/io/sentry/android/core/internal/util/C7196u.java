package io.sentry.android.core.internal.util;

import android.content.Context;
import android.content.pm.PackageManager;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.android.core.C7133e0;
import io.sentry.util.AbstractC7706w;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7196u {

    /* JADX INFO: renamed from: g */
    private static final Charset f28323g = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    private final Context f28324a;

    /* JADX INFO: renamed from: b */
    private final C7133e0 f28325b;

    /* JADX INFO: renamed from: c */
    private final ILogger f28326c;

    /* JADX INFO: renamed from: d */
    private final String[] f28327d;

    /* JADX INFO: renamed from: e */
    private final String[] f28328e;

    /* JADX INFO: renamed from: f */
    private final Runtime f28329f;

    public C7196u(Context context, C7133e0 c7133e0, ILogger iLogger) {
        this(context, c7133e0, iLogger, new String[]{"/sbin/su", "/data/local/xbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/bin/su", "/system/app/Superuser.apk", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"}, new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"}, Runtime.getRuntime());
    }

    /* JADX INFO: renamed from: a */
    private boolean m31329a() {
        String strM31137a = this.f28325b.m31137a();
        return strM31137a != null && strM31137a.contains("test-keys");
    }

    /* JADX INFO: renamed from: b */
    private boolean m31330b() {
        for (String str : this.f28327d) {
            try {
                if (new File(str).exists()) {
                    return true;
                }
            } catch (RuntimeException e10) {
                this.f28326c.mo30528a(EnumC7422f3.ERROR, e10, "Error when trying to check if root file %s exists.", str);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047 A[PHI: r2
  0x0047: PHI (r2v3 java.lang.Process) = (r2v1 java.lang.Process), (r2v4 java.lang.Process) binds: [B:20:0x0045, B:25:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    private boolean m31331c() {
        Process processExec = null;
        try {
            try {
                processExec = this.f28329f.exec(new String[]{"/system/xbin/which", "su"});
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream(), f28323g));
                try {
                    boolean z10 = bufferedReader.readLine() != null;
                    bufferedReader.close();
                    processExec.destroy();
                    return z10;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (processExec != null) {
                    processExec.destroy();
                }
                throw th3;
            }
        } catch (IOException unused) {
            this.f28326c.mo30530c(EnumC7422f3.DEBUG, "SU isn't found on this Device.", new Object[0]);
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        } catch (Throwable th4) {
            this.f28326c.mo30529b(EnumC7422f3.DEBUG, "Error when trying to check if SU exists.", th4);
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m31332d(ILogger iLogger) {
        C7133e0 c7133e0 = new C7133e0(iLogger);
        PackageManager packageManager = this.f28324a.getPackageManager();
        if (packageManager != null) {
            for (String str : this.f28328e) {
                try {
                    if (c7133e0.m31140d() >= 33) {
                        packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                        return true;
                    }
                    packageManager.getPackageInfo(str, 0);
                    return true;
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean m31333e() {
        return m31329a() || m31330b() || m31331c() || m31332d(this.f28326c);
    }

    C7196u(Context context, C7133e0 c7133e0, ILogger iLogger, String[] strArr, String[] strArr2, Runtime runtime) {
        this.f28324a = (Context) AbstractC7706w.m33458c(context, "The application context is required.");
        this.f28325b = (C7133e0) AbstractC7706w.m33458c(c7133e0, "The BuildInfoProvider is required.");
        this.f28326c = (ILogger) AbstractC7706w.m33458c(iLogger, "The Logger is required.");
        this.f28327d = (String[]) AbstractC7706w.m33458c(strArr, "The root Files are required.");
        this.f28328e = (String[]) AbstractC7706w.m33458c(strArr2, "The root packages are required.");
        this.f28329f = (Runtime) AbstractC7706w.m33458c(runtime, "The Runtime is required.");
    }
}
