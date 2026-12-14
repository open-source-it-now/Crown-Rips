package io.sentry.internal.modules;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7411e0;
import io.sentry.util.C7678a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: io.sentry.internal.modules.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7473d implements InterfaceC7471b {

    /* JADX INFO: renamed from: d */
    private static final Charset f29201d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    protected final ILogger f29202a;

    /* JADX INFO: renamed from: b */
    private final C7678a f29203b = new C7678a();

    /* JADX INFO: renamed from: c */
    private volatile Map f29204c = null;

    public AbstractC7473d(ILogger iLogger) {
        this.f29202a = iLogger;
    }

    @Override // io.sentry.internal.modules.InterfaceC7471b
    /* JADX INFO: renamed from: a */
    public Map mo32291a() {
        if (this.f29204c == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f29203b.m33360a();
            try {
                if (this.f29204c == null) {
                    this.f29204c = mo31200b();
                }
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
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
        return this.f29204c;
    }

    /* JADX INFO: renamed from: b */
    protected abstract Map mo31200b();

    /* JADX INFO: renamed from: c */
    protected Map m32297c(InputStream inputStream) {
        TreeMap treeMap = new TreeMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, f29201d));
            try {
                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                    int iLastIndexOf = line.lastIndexOf(58);
                    treeMap.put(line.substring(0, iLastIndexOf), line.substring(iLastIndexOf + 1));
                }
                this.f29202a.mo30530c(EnumC7422f3.DEBUG, "Extracted %d modules from resources.", Integer.valueOf(treeMap.size()));
                bufferedReader.close();
                return treeMap;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            this.f29202a.mo30529b(EnumC7422f3.ERROR, "Error extracting modules.", e10);
            return treeMap;
        } catch (RuntimeException e11) {
            this.f29202a.mo30528a(EnumC7422f3.ERROR, e11, "%s file is malformed.", "sentry-external-modules.txt");
            return treeMap;
        }
    }
}
