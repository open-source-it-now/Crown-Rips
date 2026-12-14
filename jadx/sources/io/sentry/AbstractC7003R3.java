package io.sentry;

import io.sentry.util.AbstractC7708y;
import io.sentry.util.C7699s;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: io.sentry.R3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7003R3 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC7459i0 m30664a(C7699s c7699s, ILogger iLogger) {
        Class clsM33428g;
        if (AbstractC7708y.m33463c() && c7699s.m33424c("io.sentry.opentelemetry.OtelSpanFactory", iLogger) && (clsM33428g = c7699s.m33428g("io.sentry.opentelemetry.OtelSpanFactory", iLogger)) != null) {
            try {
                Object objNewInstance = clsM33428g.getDeclaredConstructor(null).newInstance(null);
                if (objNewInstance != null && (objNewInstance instanceof InterfaceC7459i0)) {
                    return (InterfaceC7459i0) objNewInstance;
                }
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        return new C7526p();
    }
}
