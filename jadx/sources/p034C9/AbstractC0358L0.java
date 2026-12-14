package p034C9;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: renamed from: C9.L0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0358L0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final AbstractC0367S m1373a(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        if (abstractC0367S instanceof InterfaceC0356K0) {
            return ((InterfaceC0356K0) abstractC0367S).mo1366H();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC0360M0 m1374b(AbstractC0360M0 abstractC0360M0, AbstractC0367S origin) {
        Intrinsics.checkNotNullParameter(abstractC0360M0, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return m1376d(abstractC0360M0, m1373a(origin));
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC0360M0 m1375c(AbstractC0360M0 abstractC0360M0, AbstractC0367S origin, Function1 transform) {
        Intrinsics.checkNotNullParameter(abstractC0360M0, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(transform, "transform");
        AbstractC0367S abstractC0367SM1373a = m1373a(origin);
        return m1376d(abstractC0360M0, abstractC0367SM1373a != null ? (AbstractC0367S) transform.invoke(abstractC0367SM1373a) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final AbstractC0360M0 m1376d(AbstractC0360M0 abstractC0360M0, AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0360M0, "<this>");
        if (abstractC0360M0 instanceof InterfaceC0356K0) {
            return m1376d(((InterfaceC0356K0) abstractC0360M0).mo1365E0(), abstractC0367S);
        }
        if (abstractC0367S == null || Intrinsics.m34617b(abstractC0367S, abstractC0360M0)) {
            return abstractC0360M0;
        }
        if (abstractC0360M0 instanceof AbstractC0382d0) {
            return new C0388g0((AbstractC0382d0) abstractC0360M0, abstractC0367S);
        }
        if (abstractC0360M0 instanceof AbstractC0351I) {
            return new C0355K((AbstractC0351I) abstractC0360M0, abstractC0367S);
        }
        throw new C8206k();
    }
}
