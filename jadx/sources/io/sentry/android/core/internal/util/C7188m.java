package io.sentry.android.core.internal.util;

import io.sentry.InterfaceC7411e0;
import io.sentry.util.AbstractC7686i;
import io.sentry.util.C7678a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7188m {

    /* JADX INFO: renamed from: c */
    private static final C7188m f28305c = new C7188m();

    /* JADX INFO: renamed from: a */
    private final C7678a f28306a = new C7678a();

    /* JADX INFO: renamed from: b */
    private final List f28307b = new ArrayList();

    private C7188m() {
    }

    /* JADX INFO: renamed from: a */
    public static C7188m m31317a() {
        return f28305c;
    }

    /* JADX INFO: renamed from: b */
    String m31318b() {
        return "/sys/devices/system/cpu";
    }

    /* JADX INFO: renamed from: c */
    public List m31319c() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28306a.m33360a();
        try {
            if (!this.f28307b.isEmpty()) {
                List list = this.f28307b;
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return list;
            }
            File[] fileArrListFiles = new File(m31318b()).listFiles();
            if (fileArrListFiles == null) {
                ArrayList arrayList = new ArrayList();
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return arrayList;
            }
            for (File file : fileArrListFiles) {
                if (file.getName().matches("cpu[0-9]+")) {
                    try {
                        String strM33391c = AbstractC7686i.m33391c(new File(file, "cpufreq/cpuinfo_max_freq"));
                        if (strM33391c != null) {
                            this.f28307b.add(Integer.valueOf((int) (Long.parseLong(strM33391c.trim()) / 1000)));
                        }
                    } catch (IOException | NumberFormatException unused) {
                    }
                }
            }
            List list2 = this.f28307b;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return list2;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
