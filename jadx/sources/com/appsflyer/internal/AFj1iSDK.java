package com.appsflyer.internal;

import com.android.billingclient.BuildConfig;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFj1iSDK implements AFj1gSDK {
    @Override // com.appsflyer.internal.AFj1gSDK
    public final String getRevenue() {
        Object objM35233b;
        try {
            C8208m.a aVar = C8208m.f31136b;
            Field declaredField = BuildConfig.class.getDeclaredField("VERSION_NAME");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Intrinsics.m34620e(obj, "");
            objM35233b = C8208m.m35233b((String) obj);
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        return (String) (C8208m.m35237f(objM35233b) ? "" : objM35233b);
    }
}
