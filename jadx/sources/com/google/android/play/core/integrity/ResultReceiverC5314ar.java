package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ar */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class ResultReceiverC5314ar extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ BinderC5315as f21485a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResultReceiverC5314ar(BinderC5315as binderC5315as, Handler handler) {
        super(handler);
        this.f21485a = binderC5315as;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        if (i10 == 1) {
            this.f21485a.f21486a.trySetResult(3);
        } else if (i10 == 2) {
            this.f21485a.f21486a.trySetResult(2);
        } else {
            if (i10 != 3) {
                return;
            }
            this.f21485a.f21486a.trySetResult(1);
        }
    }
}
