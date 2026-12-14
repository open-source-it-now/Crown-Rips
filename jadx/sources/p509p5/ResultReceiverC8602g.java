package p509p5;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: renamed from: p5.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class ResultReceiverC8602g extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ TaskCompletionSource f32440a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResultReceiverC8602g(C8603h c8603h, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f32440a = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f32440a.trySetResult(null);
    }
}
