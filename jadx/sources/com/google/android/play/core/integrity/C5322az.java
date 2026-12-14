package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.az */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5322az implements StandardIntegrityManager {

    /* JADX INFO: renamed from: a */
    private final C5337bn f21499a;

    /* JADX INFO: renamed from: b */
    private final C5343bt f21500b;

    C5322az(C5337bn c5337bn, C5343bt c5343bt) {
        this.f21499a = c5337bn;
        this.f21500b = c5343bt;
    }

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Task m23780a(StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest, Long l10) {
        final long jMo23755b = prepareIntegrityTokenRequest.mo23755b();
        final long jLongValue = l10.longValue();
        prepareIntegrityTokenRequest.mo23754a();
        final C5343bt c5343bt = this.f21500b;
        final int i10 = 0;
        return Tasks.forResult(new StandardIntegrityManager.StandardIntegrityTokenProvider(jMo23755b, jLongValue, i10) { // from class: com.google.android.play.core.integrity.bs

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ long f21543b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ long f21544c;

            @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenProvider
            public final Task request(StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest) {
                return this.f21542a.m23802a(this.f21543b, this.f21544c, 0, standardIntegrityTokenRequest);
            }
        });
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager
    public final Task<StandardIntegrityManager.StandardIntegrityTokenProvider> prepareIntegrityToken(final StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest) {
        long jMo23755b = prepareIntegrityTokenRequest.mo23755b();
        prepareIntegrityTokenRequest.mo23754a();
        return this.f21499a.m23801e(jMo23755b, 0).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.play.core.integrity.ay
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.f21497a.m23780a(prepareIntegrityTokenRequest, (Long) obj);
            }
        });
    }
}
