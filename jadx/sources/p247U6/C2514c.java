package p247U6;

import android.app.Activity;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p357d7.C6024e;

/* JADX INFO: renamed from: U6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2514c {

    /* JADX INFO: renamed from: a */
    private final C2676d f8903a;

    /* JADX INFO: renamed from: b */
    private final Set f8904b = new LinkedHashSet();

    public C2514c(C2676d c2676d) {
        this.f8903a = c2676d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m9759d(Activity activity) {
        activity.getWindow().addFlags(128);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m9760f(Activity activity) {
        activity.getWindow().clearFlags(128);
    }

    /* JADX INFO: renamed from: g */
    private final Activity m9761g() throws C6024e {
        C2676d c2676d = this.f8903a;
        if (c2676d != null) {
            return c2676d.m10348D();
        }
        throw new C6024e();
    }

    /* JADX INFO: renamed from: c */
    public final void m9762c(String tag) throws C6024e {
        Intrinsics.checkNotNullParameter(tag, "tag");
        final Activity activityM9761g = m9761g();
        if (!m9764h()) {
            activityM9761g.runOnUiThread(new Runnable() { // from class: U6.b
                @Override // java.lang.Runnable
                public final void run() {
                    C2514c.m9759d(activityM9761g);
                }
            });
        }
        this.f8904b.add(tag);
    }

    /* JADX INFO: renamed from: e */
    public final void m9763e(String tag) throws C6024e {
        Intrinsics.checkNotNullParameter(tag, "tag");
        final Activity activityM9761g = m9761g();
        if (this.f8904b.size() == 1 && this.f8904b.contains(tag)) {
            activityM9761g.runOnUiThread(new Runnable() { // from class: U6.a
                @Override // java.lang.Runnable
                public final void run() {
                    C2514c.m9760f(activityM9761g);
                }
            });
        }
        this.f8904b.remove(tag);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m9764h() {
        return !this.f8904b.isEmpty();
    }
}
