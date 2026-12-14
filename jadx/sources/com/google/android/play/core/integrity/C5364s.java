package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.C5372A;
import com.google.android.play.integrity.internal.C5425y;
import com.google.android.play.integrity.internal.InterfaceC5375D;
import com.google.android.play.integrity.internal.InterfaceC5426z;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5364s {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5375D f21561a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5375D f21562b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5375D f21563c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC5375D f21564d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC5375D f21565e;

    /* synthetic */ C5364s(Context context, C5363r c5363r) {
        InterfaceC5426z interfaceC5426zM23815b = C5372A.m23815b(context);
        this.f21561a = interfaceC5426zM23815b;
        InterfaceC5375D interfaceC5375DM23888b = C5425y.m23888b(C5299ac.f21452a);
        this.f21562b = interfaceC5375DM23888b;
        C5317au c5317au = new C5317au(interfaceC5426zM23815b, C5355l.f21554a);
        this.f21563c = c5317au;
        InterfaceC5375D interfaceC5375DM23888b2 = C5425y.m23888b(new C5308al(interfaceC5426zM23815b, interfaceC5375DM23888b, c5317au, C5355l.f21554a));
        this.f21564d = interfaceC5375DM23888b2;
        this.f21565e = C5425y.m23888b(new C5298ab(interfaceC5375DM23888b2));
    }

    /* JADX INFO: renamed from: a */
    public final IntegrityManager m23811a() {
        return (IntegrityManager) this.f21565e.mo23759a();
    }
}
