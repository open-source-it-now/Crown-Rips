package p061F0;

import android.content.Context;
import android.os.Build;

/* JADX INFO: renamed from: F0.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0586g {

    /* JADX INFO: renamed from: a */
    public static final a f2012a = a.f2013a;

    /* JADX INFO: renamed from: F0.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f2013a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC0586g m2363a() {
            return Build.VERSION.SDK_INT >= 34 ? C0587h.f2014b : C0588i.f2015b;
        }
    }

    /* JADX INFO: renamed from: a */
    float mo2362a(Context context);
}
