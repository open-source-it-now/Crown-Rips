package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.AbstractC5374C;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5366u implements InterfaceC5318av {

    /* JADX INFO: renamed from: a */
    private Context f21566a;

    private C5366u() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final C5366u m23812a(Context context) {
        context.getClass();
        this.f21566a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.InterfaceC5318av
    /* JADX INFO: renamed from: b */
    public final InterfaceC5319aw mo23777b() {
        AbstractC5374C.m23817a(this.f21566a, Context.class);
        return new C5368w(this.f21566a, null);
    }

    /* synthetic */ C5366u(C5365t c5365t) {
    }
}
