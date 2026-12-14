package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: renamed from: kotlin.jvm.internal.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8019a implements InterfaceC8027i, Serializable {

    /* JADX INFO: renamed from: a */
    protected final Object f30739a;

    /* JADX INFO: renamed from: b */
    private final Class f30740b;

    /* JADX INFO: renamed from: c */
    private final String f30741c;

    /* JADX INFO: renamed from: d */
    private final String f30742d;

    /* JADX INFO: renamed from: e */
    private final boolean f30743e;

    /* JADX INFO: renamed from: f */
    private final int f30744f;

    /* JADX INFO: renamed from: i */
    private final int f30745i;

    public AbstractC8019a(int i10, Object obj, Class cls, String str, String str2, int i11) {
        this.f30739a = obj;
        this.f30740b = cls;
        this.f30741c = str;
        this.f30742d = str2;
        this.f30743e = (i11 & 1) == 1;
        this.f30744f = i10;
        this.f30745i = i11 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC8019a)) {
            return false;
        }
        AbstractC8019a abstractC8019a = (AbstractC8019a) obj;
        return this.f30743e == abstractC8019a.f30743e && this.f30744f == abstractC8019a.f30744f && this.f30745i == abstractC8019a.f30745i && Intrinsics.m34617b(this.f30739a, abstractC8019a.f30739a) && Intrinsics.m34617b(this.f30740b, abstractC8019a.f30740b) && this.f30741c.equals(abstractC8019a.f30741c) && this.f30742d.equals(abstractC8019a.f30742d);
    }

    @Override // kotlin.jvm.internal.InterfaceC8027i
    public int getArity() {
        return this.f30744f;
    }

    public int hashCode() {
        Object obj = this.f30739a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f30740b;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f30741c.hashCode()) * 31) + this.f30742d.hashCode()) * 31) + (this.f30743e ? 1231 : 1237)) * 31) + this.f30744f) * 31) + this.f30745i;
    }

    public String toString() {
        return C8010F.m34607j(this);
    }
}
