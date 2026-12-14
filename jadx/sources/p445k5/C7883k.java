package p445k5;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import p470m5.InterfaceC8263a;

/* JADX INFO: renamed from: k5.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7883k implements InterfaceC8263a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Activity f30424a;

    C7883k(C7884l c7884l, Activity activity) {
        this.f30424a = activity;
    }

    @Override // p470m5.InterfaceC8263a
    /* JADX INFO: renamed from: a */
    public final void mo34085a(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        this.f30424a.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }
}
