package com.google.android.play.integrity.internal;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5372A implements InterfaceC5426z {

    /* JADX INFO: renamed from: a */
    private final Object f21579a;

    private C5372A(Object obj) {
        this.f21579a = obj;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5426z m23815b(Object obj) {
        if (obj != null) {
            return new C5372A(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.play.integrity.internal.InterfaceC5376E
    /* JADX INFO: renamed from: a */
    public final Object mo23759a() {
        return this.f21579a;
    }
}
