package com.facebook.soloader;

import p569u4.AbstractC9118b;

/* JADX INFO: renamed from: com.facebook.soloader.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5064o implements InterfaceC5073x {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5073x f20169a;

    public C5064o(InterfaceC5073x interfaceC5073x) {
        this.f20169a = interfaceC5073x;
    }

    @Override // com.facebook.soloader.InterfaceC5073x
    /* JADX INFO: renamed from: a */
    public void mo22180a(String str, int i10) {
        AbstractC9118b.m39227j(this.f20169a, "load", i10);
        try {
            this.f20169a.mo22180a(str, i10);
            AbstractC9118b.m39226i(null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9118b.m39226i(th);
                throw th2;
            }
        }
    }
}
