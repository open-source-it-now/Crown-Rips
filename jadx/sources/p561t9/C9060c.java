package p561t9;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p237T8.EnumC2380d;
import p261V8.InterfaceC2732j;
import p285X8.C2872j;
import p297Y8.C3006D;
import p336b9.EnumC4012D;
import p336b9.InterfaceC4019g;
import p449k9.C7919c;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: t9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9060c {

    /* JADX INFO: renamed from: a */
    private final C2872j f33926a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2732j f33927b;

    public C9060c(C2872j packageFragmentProvider, InterfaceC2732j javaResolverCache) {
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        this.f33926a = packageFragmentProvider;
        this.f33927b = javaResolverCache;
    }

    /* JADX INFO: renamed from: a */
    public final C2872j m38812a() {
        return this.f33926a;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1393e m38813b(InterfaceC4019g javaClass) {
        C3006D c3006d;
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        C7919c c7919cMo8319d = javaClass.mo8319d();
        if (c7919cMo8319d != null && javaClass.mo8309I() == EnumC4012D.SOURCE) {
            return this.f33927b.mo10634d(c7919cMo8319d);
        }
        InterfaceC4019g interfaceC4019gMo8322l = javaClass.mo8322l();
        if (interfaceC4019gMo8322l == null) {
            if (c7919cMo8319d == null || (c3006d = (C3006D) CollectionsKt.firstOrNull(this.f33926a.mo5181b(c7919cMo8319d.m34150d()))) == null) {
                return null;
            }
            return c3006d.m11622L0(javaClass);
        }
        InterfaceC1393e interfaceC1393eM38813b = m38813b(interfaceC4019gMo8322l);
        InterfaceC9262k interfaceC9262kMo5209w0 = interfaceC1393eM38813b != null ? interfaceC1393eM38813b.mo5209w0() : null;
        InterfaceC1399h interfaceC1399hMo153e = interfaceC9262kMo5209w0 != null ? interfaceC9262kMo5209w0.mo153e(javaClass.getName(), EnumC2380d.FROM_JAVA_LOADER) : null;
        if (interfaceC1399hMo153e instanceof InterfaceC1393e) {
            return (InterfaceC1393e) interfaceC1399hMo153e;
        }
        return null;
    }
}
