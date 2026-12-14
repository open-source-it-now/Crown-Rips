package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.AbstractC5408h;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ax */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5320ax {

    /* JADX INFO: renamed from: a */
    private static InterfaceC5319aw f21496a;

    /* JADX INFO: renamed from: a */
    static synchronized InterfaceC5319aw m23779a(Context context) {
        try {
            if (f21496a == null) {
                C5366u c5366u = new C5366u(null);
                c5366u.m23812a(AbstractC5408h.m23866a(context));
                f21496a = c5366u.mo23777b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f21496a;
    }
}
