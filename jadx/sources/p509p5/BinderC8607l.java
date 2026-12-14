package p509p5;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import p521q5.C8727i;

/* JADX INFO: renamed from: p5.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class BinderC8607l extends AbstractBinderC8606k {

    /* JADX INFO: renamed from: d */
    final String f32449d;

    BinderC8607l(C8608m c8608m, TaskCompletionSource taskCompletionSource, String str) {
        super(c8608m, new C8727i("OnRequestInstallCallback"), taskCompletionSource);
        this.f32449d = str;
    }

    @Override // p509p5.AbstractBinderC8606k, p521q5.InterfaceC8726h
    public final void zzb(Bundle bundle) {
        super.zzb(bundle);
        this.f32447b.trySetResult(new C8600e((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
