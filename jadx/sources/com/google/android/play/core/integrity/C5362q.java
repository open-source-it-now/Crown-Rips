package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.AbstractC5374C;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5362q implements InterfaceC5369x {

    /* JADX INFO: renamed from: a */
    private Context f21560a;

    private C5362q() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final C5362q m23809a(Context context) {
        context.getClass();
        this.f21560a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.InterfaceC5369x
    /* JADX INFO: renamed from: b */
    public final C5364s mo23810b() {
        AbstractC5374C.m23817a(this.f21560a, Context.class);
        return new C5364s(this.f21560a, null);
    }

    /* synthetic */ C5362q(C5361p c5361p) {
    }
}
