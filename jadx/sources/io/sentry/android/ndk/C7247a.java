package io.sentry.android.ndk;

import io.sentry.C7725w3;
import io.sentry.android.core.InterfaceC7244y0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.ndk.NativeModuleListLoader;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;

/* JADX INFO: renamed from: io.sentry.android.ndk.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7247a implements InterfaceC7244y0 {

    /* JADX INFO: renamed from: c */
    protected static final C7678a f28491c = new C7678a();

    /* JADX INFO: renamed from: a */
    private final C7725w3 f28492a;

    /* JADX INFO: renamed from: b */
    private final NativeModuleListLoader f28493b;

    public C7247a(SentryAndroidOptions sentryAndroidOptions, NativeModuleListLoader nativeModuleListLoader) {
        this.f28492a = (C7725w3) AbstractC7706w.m33458c(sentryAndroidOptions, "The SentryAndroidOptions is required.");
        this.f28493b = (NativeModuleListLoader) AbstractC7706w.m33458c(nativeModuleListLoader, "The NativeModuleListLoader is required.");
    }
}
