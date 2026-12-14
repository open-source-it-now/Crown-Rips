package com.facebook.react.runtime;

import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: com.facebook.react.runtime.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4795a {

    /* JADX INFO: renamed from: a */
    private volatile Object f19098a;

    /* JADX INFO: renamed from: b */
    private Object f19099b;

    /* JADX INFO: renamed from: c */
    private volatile b f19100c;

    /* JADX INFO: renamed from: d */
    private volatile String f19101d;

    /* JADX INFO: renamed from: com.facebook.react.runtime.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        Object get();
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        Init,
        Creating,
        Success,
        Failure;


        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumEntries f19107f = AbstractC8800a.m37687a(m20934a());
    }

    public C4795a(Object obj) {
        this.f19098a = obj;
        this.f19099b = this.f19098a;
        this.f19100c = b.Init;
        this.f19101d = "";
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Object m20929a() {
        Object obj;
        obj = this.f19098a;
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Object m20930b() {
        Object objM20929a;
        objM20929a = m20929a();
        m20933e();
        return objM20929a;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized Object m20931c() {
        return this.f19098a;
    }

    /* JADX INFO: renamed from: d */
    public final Object m20932d(a provider) {
        boolean z10;
        Object objM20929a;
        Object objM20929a2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        synchronized (this) {
            b bVar = this.f19100c;
            b bVar2 = b.Success;
            if (bVar == bVar2) {
                return m20929a();
            }
            if (this.f19100c == b.Failure) {
                throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.f19101d);
            }
            b bVar3 = this.f19100c;
            b bVar4 = b.Creating;
            boolean z11 = false;
            if (bVar3 != bVar4) {
                this.f19100c = bVar4;
                z10 = true;
            } else {
                z10 = false;
            }
            Unit unit = Unit.f30640a;
            if (z10) {
                try {
                    this.f19098a = provider.get();
                    synchronized (this) {
                        this.f19100c = bVar2;
                        Intrinsics.m34620e(this, "null cannot be cast to non-null type java.lang.Object");
                        notifyAll();
                        objM20929a = m20929a();
                    }
                    return objM20929a;
                } catch (RuntimeException e10) {
                    synchronized (this) {
                        this.f19100c = b.Failure;
                        this.f19101d = String.valueOf(e10.getMessage());
                        Intrinsics.m34620e(this, "null cannot be cast to non-null type java.lang.Object");
                        notifyAll();
                        Unit unit2 = Unit.f30640a;
                        throw new RuntimeException("BridgelessAtomicRef: Failed to create object.", e10);
                    }
                }
            }
            synchronized (this) {
                while (this.f19100c == b.Creating) {
                    try {
                        Intrinsics.m34620e(this, "null cannot be cast to non-null type java.lang.Object");
                        wait();
                    } catch (InterruptedException unused) {
                        z11 = true;
                    }
                }
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                if (this.f19100c == b.Failure) {
                    throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.f19101d);
                }
                objM20929a2 = m20929a();
            }
            return objM20929a2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m20933e() {
        this.f19098a = this.f19099b;
        this.f19100c = b.Init;
        this.f19101d = "";
    }

    public /* synthetic */ C4795a(Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj);
    }
}
