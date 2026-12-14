package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: renamed from: C9.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0357L {
    /* JADX INFO: renamed from: a */
    public static final AbstractC0351I m1369a(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        Intrinsics.m34620e(abstractC0360M0Mo1379O0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (AbstractC0351I) abstractC0360M0Mo1379O0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m1370b(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return abstractC0367S.mo1379O0() instanceof AbstractC0351I;
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC0382d0 m1371c(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0351I) {
            return ((AbstractC0351I) abstractC0360M0Mo1379O0).m1332T0();
        }
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0382d0) {
            return (AbstractC0382d0) abstractC0360M0Mo1379O0;
        }
        throw new C8206k();
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC0382d0 m1372d(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0351I) {
            return ((AbstractC0351I) abstractC0360M0Mo1379O0).m1333U0();
        }
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0382d0) {
            return (AbstractC0382d0) abstractC0360M0Mo1379O0;
        }
        throw new C8206k();
    }
}
