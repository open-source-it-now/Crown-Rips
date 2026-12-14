package p250U9;

import kotlin.coroutines.CoroutineContext;
import p190P9.AbstractC1948K;
import p190P9.AbstractC1969V;
import p190P9.InterfaceC1975Y;
import p190P9.InterfaceC2001h0;
import p190P9.InterfaceC2013n;

/* JADX INFO: renamed from: U9.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2608w extends AbstractC1948K implements InterfaceC1975Y {

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ InterfaceC1975Y f9201c;

    /* JADX INFO: renamed from: d */
    private final AbstractC1948K f9202d;

    /* JADX INFO: renamed from: e */
    private final String f9203e;

    /* JADX WARN: Multi-variable type inference failed */
    public C2608w(AbstractC1948K abstractC1948K, String str) {
        InterfaceC1975Y interfaceC1975Y = abstractC1948K instanceof InterfaceC1975Y ? (InterfaceC1975Y) abstractC1948K : null;
        this.f9201c = interfaceC1975Y == null ? AbstractC1969V.m7677a() : interfaceC1975Y;
        this.f9202d = abstractC1948K;
        this.f9203e = str;
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: C0 */
    public void mo7640C0(CoroutineContext coroutineContext, Runnable runnable) {
        this.f9202d.mo7640C0(coroutineContext, runnable);
    }

    @Override // p190P9.InterfaceC1975Y
    /* JADX INFO: renamed from: F */
    public void mo7686F(long j10, InterfaceC2013n interfaceC2013n) {
        this.f9201c.mo7686F(j10, interfaceC2013n);
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: Y0 */
    public boolean mo7641Y0(CoroutineContext coroutineContext) {
        return this.f9202d.mo7641Y0(coroutineContext);
    }

    @Override // p190P9.InterfaceC1975Y
    /* JADX INFO: renamed from: i */
    public InterfaceC2001h0 mo7676i(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        return this.f9201c.mo7676i(j10, runnable, coroutineContext);
    }

    @Override // p190P9.AbstractC1948K
    public String toString() {
        return this.f9203e;
    }
}
