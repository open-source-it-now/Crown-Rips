package com.facebook.imagepipeline.producers;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4384E implements InterfaceC4414d0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4416e0 f17724a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4414d0 f17725b;

    public AbstractC4384E(InterfaceC4416e0 interfaceC4416e0, InterfaceC4414d0 interfaceC4414d0) {
        this.f17724a = interfaceC4416e0;
        this.f17725b = interfaceC4414d0;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: a */
    public void mo9219a(InterfaceC4410b0 context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4416e0 interfaceC4416e0 = this.f17724a;
        if (interfaceC4416e0 != null) {
            interfaceC4416e0.mo9216h(context.getId(), str, str2);
        }
        InterfaceC4414d0 interfaceC4414d0 = this.f17725b;
        if (interfaceC4414d0 != null) {
            interfaceC4414d0.mo9219a(context, str, str2);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: c */
    public void mo9221c(InterfaceC4410b0 context, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4416e0 interfaceC4416e0 = this.f17724a;
        if (interfaceC4416e0 != null) {
            interfaceC4416e0.mo9214d(context.getId(), str, z10);
        }
        InterfaceC4414d0 interfaceC4414d0 = this.f17725b;
        if (interfaceC4414d0 != null) {
            interfaceC4414d0.mo9221c(context, str, z10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: d */
    public void mo9222d(InterfaceC4410b0 context, String str, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4416e0 interfaceC4416e0 = this.f17724a;
        if (interfaceC4416e0 != null) {
            interfaceC4416e0.mo9213c(context.getId(), str, map);
        }
        InterfaceC4414d0 interfaceC4414d0 = this.f17725b;
        if (interfaceC4414d0 != null) {
            interfaceC4414d0.mo9222d(context, str, map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: e */
    public void mo9223e(InterfaceC4410b0 context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4416e0 interfaceC4416e0 = this.f17724a;
        if (interfaceC4416e0 != null) {
            interfaceC4416e0.mo9212b(context.getId(), str);
        }
        InterfaceC4414d0 interfaceC4414d0 = this.f17725b;
        if (interfaceC4414d0 != null) {
            interfaceC4414d0.mo9223e(context, str);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: g */
    public boolean mo9225g(InterfaceC4410b0 context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4416e0 interfaceC4416e0 = this.f17724a;
        Boolean boolValueOf = interfaceC4416e0 != null ? Boolean.valueOf(interfaceC4416e0.mo9215f(context.getId())) : null;
        if (!Intrinsics.m34617b(boolValueOf, Boolean.TRUE)) {
            InterfaceC4414d0 interfaceC4414d0 = this.f17725b;
            boolValueOf = interfaceC4414d0 != null ? Boolean.valueOf(interfaceC4414d0.mo9225g(context, str)) : null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: j */
    public void mo9228j(InterfaceC4410b0 context, String str, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4416e0 interfaceC4416e0 = this.f17724a;
        if (interfaceC4416e0 != null) {
            interfaceC4416e0.mo9217i(context.getId(), str, map);
        }
        InterfaceC4414d0 interfaceC4414d0 = this.f17725b;
        if (interfaceC4414d0 != null) {
            interfaceC4414d0.mo9228j(context, str, map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4414d0
    /* JADX INFO: renamed from: k */
    public void mo9229k(InterfaceC4410b0 context, String str, Throwable th, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4416e0 interfaceC4416e0 = this.f17724a;
        if (interfaceC4416e0 != null) {
            interfaceC4416e0.mo9218j(context.getId(), str, th, map);
        }
        InterfaceC4414d0 interfaceC4414d0 = this.f17725b;
        if (interfaceC4414d0 != null) {
            interfaceC4414d0.mo9229k(context, str, th, map);
        }
    }
}
