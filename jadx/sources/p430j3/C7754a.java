package p430j3;

import android.os.Handler;
import android.os.Looper;
import com.facebook.C4322M;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import p393g3.C6653b;
import p393g3.C6654c;

/* JADX INFO: renamed from: j3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7754a {

    /* JADX INFO: renamed from: a */
    public static final C7754a f30068a = new C7754a();

    /* JADX INFO: renamed from: b */
    private static final Set f30069b = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: c */
    private static boolean f30070c;

    /* JADX INFO: renamed from: d */
    private static boolean f30071d;

    /* JADX INFO: renamed from: e */
    private static boolean f30072e;

    /* JADX INFO: renamed from: j3.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Throwable f30073a;

        a(Throwable th) {
            this.f30073a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                throw new RuntimeException(this.f30073a);
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }
    }

    private C7754a() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m33775a() {
        f30070c = true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m33776b(Throwable th, Object o10) {
        Intrinsics.checkNotNullParameter(o10, "o");
        if (f30070c) {
            f30069b.add(o10);
            if (C4322M.m19018q()) {
                C6653b.m29145c(th);
                C6654c.a.m29157b(th, C6654c.c.CrashShield).m29155g();
            }
            m33778d(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m33777c(Object o10) {
        Intrinsics.checkNotNullParameter(o10, "o");
        return f30069b.contains(o10);
    }

    /* JADX INFO: renamed from: d */
    public static final void m33778d(Throwable th) {
        if (!f30072e || f30071d) {
            return;
        }
        f30071d = true;
        new Handler(Looper.getMainLooper()).post(new a(th));
    }
}
