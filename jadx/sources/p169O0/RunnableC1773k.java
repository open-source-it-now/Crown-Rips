package p169O0;

import androidx.work.WorkerParameters;
import p073G0.C0769i;

/* JADX INFO: renamed from: O0.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC1773k implements Runnable {

    /* JADX INFO: renamed from: a */
    private C0769i f5846a;

    /* JADX INFO: renamed from: b */
    private String f5847b;

    /* JADX INFO: renamed from: c */
    private WorkerParameters.C3921a f5848c;

    public RunnableC1773k(C0769i c0769i, String str, WorkerParameters.C3921a c3921a) {
        this.f5846a = c0769i;
        this.f5847b = str;
        this.f5848c = c3921a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5846a.m3056q().m3013k(this.f5847b, this.f5848c);
    }
}
