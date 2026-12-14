package io.sentry.android.core;

import android.os.Build;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.android.core.e0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7133e0 {

    /* JADX INFO: renamed from: a */
    final ILogger f28144a;

    public C7133e0(ILogger iLogger) {
        this.f28144a = (ILogger) AbstractC7706w.m33458c(iLogger, "The ILogger object is required.");
    }

    /* JADX INFO: renamed from: a */
    public String m31137a() {
        return Build.TAGS;
    }

    /* JADX INFO: renamed from: b */
    public String m31138b() {
        return Build.MANUFACTURER;
    }

    /* JADX INFO: renamed from: c */
    public String m31139c() {
        return Build.MODEL;
    }

    /* JADX INFO: renamed from: d */
    public int m31140d() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX INFO: renamed from: e */
    public String m31141e() {
        return Build.VERSION.RELEASE;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX INFO: renamed from: f */
    public Boolean m31142f() {
        boolean z10;
        try {
            if (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) {
                z10 = true;
            } else {
                String str = Build.FINGERPRINT;
                if (str.startsWith("generic") || str.startsWith("unknown")) {
                    z10 = true;
                } else {
                    String str2 = Build.HARDWARE;
                    if (str2.contains("goldfish") || str2.contains("ranchu")) {
                        z10 = true;
                    } else {
                        String str3 = Build.MODEL;
                        if (str3.contains("google_sdk") || str3.contains("Emulator") || str3.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
                            z10 = true;
                        } else {
                            String str4 = Build.PRODUCT;
                            if (str4.contains("sdk_google") || str4.contains("google_sdk") || str4.contains("sdk") || str4.contains("sdk_x86") || str4.contains("vbox86p") || str4.contains("emulator") || str4.contains("simulator")) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        }
                    }
                }
            }
            return Boolean.valueOf(z10);
        } catch (Throwable th) {
            this.f28144a.mo30529b(EnumC7422f3.ERROR, "Error checking whether application is running in an emulator.", th);
            return null;
        }
    }
}
