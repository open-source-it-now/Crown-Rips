package p521q5;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: renamed from: q5.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8731m extends AbstractRunnableC8728j {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AbstractRunnableC8728j f32709b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C8738t f32710c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C8731m(C8738t c8738t, TaskCompletionSource taskCompletionSource, AbstractRunnableC8728j abstractRunnableC8728j) {
        super(taskCompletionSource);
        this.f32710c = c8738t;
        this.f32709b = abstractRunnableC8728j;
    }

    @Override // p521q5.AbstractRunnableC8728j
    /* JADX INFO: renamed from: a */
    public final void mo37144a() {
        C8738t.m37444m(this.f32710c, this.f32709b);
    }
}
