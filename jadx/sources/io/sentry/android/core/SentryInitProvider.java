package io.sentry.android.core;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import io.sentry.AbstractC7431g2;
import io.sentry.C7408d3;
import io.sentry.EnumC7422f3;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryInitProvider extends AbstractC7238v0 {
    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (SentryInitProvider.class.getName().equals(providerInfo.authority)) {
            throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
        }
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        C7245z c7245z = new C7245z();
        Context context = getContext();
        if (context == null) {
            c7245z.mo30530c(EnumC7422f3.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return false;
        }
        if (!AbstractC7077J0.m30957c(context, c7245z) || AbstractC7205k0.m31347f(context)) {
            return true;
        }
        AbstractC7096S0.m31012e(context, c7245z);
        C7408d3.m32082d().m32083a("AutoInit");
        return true;
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        AbstractC7431g2.m32206k();
    }
}
