package io.sentry.android.core.internal.modules;

import android.content.Context;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.android.core.AbstractC7205k0;
import io.sentry.internal.modules.AbstractC7473d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: io.sentry.android.core.internal.modules.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7154b extends AbstractC7473d {

    /* JADX INFO: renamed from: e */
    private final Context f28192e;

    public C7154b(Context context, ILogger iLogger) {
        super(iLogger);
        this.f28192e = AbstractC7205k0.m31348g(context);
        new Thread(new Runnable() { // from class: io.sentry.android.core.internal.modules.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f28191a.mo32291a();
            }
        }).start();
    }

    @Override // io.sentry.internal.modules.AbstractC7473d
    /* JADX INFO: renamed from: b */
    protected Map mo31200b() {
        TreeMap treeMap = new TreeMap();
        try {
            InputStream inputStreamOpen = this.f28192e.getAssets().open("sentry-external-modules.txt");
            try {
                Map mapM32297c = m32297c(inputStreamOpen);
                if (inputStreamOpen == null) {
                    return mapM32297c;
                }
                inputStreamOpen.close();
                return mapM32297c;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            this.f29202a.mo30530c(EnumC7422f3.INFO, "%s file was not found.", "sentry-external-modules.txt");
            return treeMap;
        } catch (IOException e10) {
            this.f29202a.mo30529b(EnumC7422f3.ERROR, "Error extracting modules.", e10);
            return treeMap;
        }
    }
}
