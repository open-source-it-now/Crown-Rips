package p285X8;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p141L8.InterfaceC1367H;
import p249U8.C2524E;
import p309Z8.C3163e;

/* JADX INFO: renamed from: X8.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2873k {

    /* JADX INFO: renamed from: a */
    private final C2866d f10296a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2878p f10297b;

    /* JADX INFO: renamed from: c */
    private final Lazy f10298c;

    /* JADX INFO: renamed from: d */
    private final C3163e f10299d;

    public C2873k(C2866d components, InterfaceC2878p typeParameterResolver, Lazy delegateForDefaultTypeQualifiers) {
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        Intrinsics.checkNotNullParameter(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f10296a = components;
        this.f10297b = typeParameterResolver;
        this.f10298c = delegateForDefaultTypeQualifiers;
        this.f10299d = new C3163e(this, typeParameterResolver);
    }

    /* JADX INFO: renamed from: a */
    public final C2866d m11226a() {
        return this.f10296a;
    }

    /* JADX INFO: renamed from: b */
    public final C2524E m11227b() {
        return (C2524E) this.f10298c.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Lazy m11228c() {
        return this.f10298c;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC1367H m11229d() {
        return this.f10296a.m11203m();
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC0205n m11230e() {
        return this.f10296a.m11211u();
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC2878p m11231f() {
        return this.f10297b;
    }

    /* JADX INFO: renamed from: g */
    public final C3163e m11232g() {
        return this.f10299d;
    }
}
