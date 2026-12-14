package io.sentry;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.sentry.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6945G {

    /* JADX INFO: renamed from: b */
    private static final C6945G f27593b = new C6945G();

    /* JADX INFO: renamed from: a */
    private final List f27594a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: io.sentry.G$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
    }

    private C6945G() {
    }

    /* JADX INFO: renamed from: a */
    public static C6945G m30435a() {
        return f27593b;
    }

    /* JADX INFO: renamed from: b */
    public void m30436b(a aVar) {
        this.f27594a.add(aVar);
    }
}
