package p509p5;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import p521q5.AbstractC8741w;
import p521q5.C8727i;
import p521q5.C8738t;

/* JADX INFO: renamed from: p5.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8608m {

    /* JADX INFO: renamed from: c */
    private static final C8727i f32450c = new C8727i("ReviewService");

    /* JADX INFO: renamed from: a */
    C8738t f32451a;

    /* JADX INFO: renamed from: b */
    private final String f32452b;

    public C8608m(Context context) {
        this.f32452b = context.getPackageName();
        if (AbstractC8741w.m37455a(context)) {
            this.f32451a = new C8738t(context, f32450c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), C8604i.f32443a, null, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Task m37147a() {
        C8727i c8727i = f32450c;
        c8727i.m37430d("requestInAppReview (%s)", this.f32452b);
        if (this.f32451a == null) {
            c8727i.m37428b("Play Store app is either not installed or not the official version", new Object[0]);
            return Tasks.forException(new C8596a(-1));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f32451a.m37451p(new C8605j(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
