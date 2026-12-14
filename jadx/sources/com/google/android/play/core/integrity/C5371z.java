package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.AbstractC5408h;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5371z {

    /* JADX INFO: renamed from: a */
    private static C5364s f21578a;

    /* JADX INFO: renamed from: a */
    static synchronized C5364s m23814a(Context context) {
        try {
            if (f21578a == null) {
                C5362q c5362q = new C5362q(null);
                c5362q.m23809a(AbstractC5408h.m23866a(context));
                f21578a = c5362q.mo23810b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f21578a;
    }
}
