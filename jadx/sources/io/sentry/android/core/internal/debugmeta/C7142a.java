package io.sentry.android.core.internal.debugmeta;

import android.content.Context;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.android.core.AbstractC7205k0;
import io.sentry.internal.debugmeta.InterfaceC7465a;
import io.sentry.util.AbstractC7681d;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.android.core.internal.debugmeta.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7142a implements InterfaceC7465a {

    /* JADX INFO: renamed from: a */
    private final Context f28161a;

    /* JADX INFO: renamed from: b */
    private final ILogger f28162b;

    public C7142a(Context context, ILogger iLogger) {
        this.f28161a = AbstractC7205k0.m31348g(context);
        this.f28162b = iLogger;
    }

    @Override // io.sentry.internal.debugmeta.InterfaceC7465a
    /* JADX INFO: renamed from: a */
    public List mo31161a() {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f28161a.getAssets().open(AbstractC7681d.f29835a));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                List listSingletonList = Collections.singletonList(properties);
                bufferedInputStream.close();
                return listSingletonList;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            this.f28162b.mo30530c(EnumC7422f3.INFO, "%s file was not found.", AbstractC7681d.f29835a);
            return null;
        } catch (IOException e10) {
            this.f28162b.mo30529b(EnumC7422f3.ERROR, "Error getting Proguard UUIDs.", e10);
            return null;
        } catch (RuntimeException e11) {
            this.f28162b.mo30528a(EnumC7422f3.ERROR, e11, "%s file is malformed.", AbstractC7681d.f29835a);
            return null;
        }
    }
}
