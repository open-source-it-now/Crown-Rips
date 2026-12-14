package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.C5372A;
import com.google.android.play.integrity.internal.C5425y;
import com.google.android.play.integrity.internal.InterfaceC5375D;
import com.google.android.play.integrity.internal.InterfaceC5426z;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5368w implements InterfaceC5319aw {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5375D f21567a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5375D f21568b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5375D f21569c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC5375D f21570d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC5375D f21571e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC5375D f21572f;

    /* synthetic */ C5368w(Context context, C5367v c5367v) {
        InterfaceC5426z interfaceC5426zM23815b = C5372A.m23815b(context);
        this.f21567a = interfaceC5426zM23815b;
        InterfaceC5375D interfaceC5375DM23888b = C5425y.m23888b(C5325bb.f21505a);
        this.f21568b = interfaceC5375DM23888b;
        C5317au c5317au = new C5317au(interfaceC5426zM23815b, C5359n.f21559a);
        this.f21569c = c5317au;
        InterfaceC5375D interfaceC5375DM23888b2 = C5425y.m23888b(new C5339bp(interfaceC5426zM23815b, interfaceC5375DM23888b, c5317au, C5359n.f21559a));
        this.f21570d = interfaceC5375DM23888b2;
        InterfaceC5375D interfaceC5375DM23888b3 = C5425y.m23888b(new C5344bu(interfaceC5375DM23888b2));
        this.f21571e = interfaceC5375DM23888b3;
        this.f21572f = C5425y.m23888b(new C5324ba(interfaceC5375DM23888b2, interfaceC5375DM23888b3));
    }

    @Override // com.google.android.play.core.integrity.InterfaceC5319aw
    /* JADX INFO: renamed from: a */
    public final StandardIntegrityManager mo23778a() {
        return (StandardIntegrityManager) this.f21572f.mo23759a();
    }
}
