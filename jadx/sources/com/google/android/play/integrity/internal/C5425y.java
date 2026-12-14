package com.google.android.play.integrity.internal;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5425y implements InterfaceC5375D {

    /* JADX INFO: renamed from: c */
    private static final Object f21629c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile InterfaceC5375D f21630a;

    /* JADX INFO: renamed from: b */
    private volatile Object f21631b = f21629c;

    private C5425y(InterfaceC5375D interfaceC5375D) {
        this.f21630a = interfaceC5375D;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5375D m23888b(InterfaceC5375D interfaceC5375D) {
        return interfaceC5375D instanceof C5425y ? interfaceC5375D : new C5425y(interfaceC5375D);
    }

    @Override // com.google.android.play.integrity.internal.InterfaceC5376E
    /* JADX INFO: renamed from: a */
    public final Object mo23759a() {
        Object objMo23759a;
        Object obj = this.f21631b;
        Object obj2 = f21629c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objMo23759a = this.f21631b;
                if (objMo23759a == obj2) {
                    objMo23759a = this.f21630a.mo23759a();
                    Object obj3 = this.f21631b;
                    if (obj3 != obj2 && obj3 != objMo23759a) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objMo23759a + ". This is likely due to a circular dependency.");
                    }
                    this.f21631b = objMo23759a;
                    this.f21630a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objMo23759a;
    }
}
