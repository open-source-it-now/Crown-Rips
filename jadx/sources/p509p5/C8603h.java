package p509p5;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: renamed from: p5.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8603h implements InterfaceC8598c {

    /* JADX INFO: renamed from: a */
    private final C8608m f32441a;

    /* JADX INFO: renamed from: b */
    private final Handler f32442b = new Handler(Looper.getMainLooper());

    C8603h(C8608m c8608m) {
        this.f32441a = c8608m;
    }

    @Override // p509p5.InterfaceC8598c
    /* JADX INFO: renamed from: a */
    public final Task mo37141a(Activity activity, AbstractC8597b abstractC8597b) {
        if (abstractC8597b.mo37140b()) {
            return Tasks.forResult(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", abstractC8597b.mo37139a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        intent.putExtra("result_receiver", new ResultReceiverC8602g(this, this.f32442b, taskCompletionSource));
        activity.startActivity(intent);
        return taskCompletionSource.getTask();
    }

    @Override // p509p5.InterfaceC8598c
    /* JADX INFO: renamed from: b */
    public final Task mo37142b() {
        return this.f32441a.m37147a();
    }
}
