package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.aq */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5313aq extends IntegrityTokenResponse {

    /* JADX INFO: renamed from: a */
    private final String f21483a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5370y f21484b;

    C5313aq(String str, AbstractC5370y abstractC5370y) {
        this.f21483a = str;
        this.f21484b = abstractC5370y;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final Task<Integer> showDialog(Activity activity, int i10) {
        return this.f21484b.m23813a(activity, i10);
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final String token() {
        return this.f21483a;
    }
}
