package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.C5393W;
import com.google.android.play.integrity.internal.InterfaceC5376E;
import com.google.android.play.integrity.internal.InterfaceC5426z;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bp */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5339bp implements InterfaceC5426z {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5376E f21537a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5376E f21538b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5376E f21539c;

    public C5339bp(InterfaceC5376E interfaceC5376E, InterfaceC5376E interfaceC5376E2, InterfaceC5376E interfaceC5376E3, InterfaceC5376E interfaceC5376E4) {
        this.f21537a = interfaceC5376E;
        this.f21538b = interfaceC5376E2;
        this.f21539c = interfaceC5376E3;
    }

    @Override // com.google.android.play.integrity.internal.InterfaceC5376E
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo23759a() {
        return new C5337bn((Context) this.f21537a.mo23759a(), (C5393W) this.f21538b.mo23759a(), ((C5317au) this.f21539c).mo23759a(), new C5353j());
    }
}
