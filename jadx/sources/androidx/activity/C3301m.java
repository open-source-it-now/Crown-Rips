package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.activity.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3301m {

    /* JADX INFO: renamed from: a */
    private final Executor f11639a;

    /* JADX INFO: renamed from: b */
    private final Function0 f11640b;

    /* JADX INFO: renamed from: c */
    private final Object f11641c;

    /* JADX INFO: renamed from: d */
    private int f11642d;

    /* JADX INFO: renamed from: e */
    private boolean f11643e;

    /* JADX INFO: renamed from: f */
    private boolean f11644f;

    /* JADX INFO: renamed from: g */
    private final List f11645g;

    /* JADX INFO: renamed from: h */
    private final Runnable f11646h;

    public C3301m(Executor executor, Function0 reportFullyDrawn) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(reportFullyDrawn, "reportFullyDrawn");
        this.f11639a = executor;
        this.f11640b = reportFullyDrawn;
        this.f11641c = new Object();
        this.f11645g = new ArrayList();
        this.f11646h = new Runnable() { // from class: androidx.activity.l
            @Override // java.lang.Runnable
            public final void run() {
                C3301m.m12697d(this.f11638a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m12697d(C3301m this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.f11641c) {
            try {
                this$0.f11643e = false;
                if (this$0.f11642d == 0 && !this$0.f11644f) {
                    this$0.f11640b.invoke();
                    this$0.m12698b();
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12698b() {
        synchronized (this.f11641c) {
            try {
                this.f11644f = true;
                Iterator it = this.f11645g.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.f11645g.clear();
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12699c() {
        boolean z10;
        synchronized (this.f11641c) {
            z10 = this.f11644f;
        }
        return z10;
    }
}
