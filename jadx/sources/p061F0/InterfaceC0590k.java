package p061F0;

import android.app.Activity;
import android.os.Build;
import p049E0.C0500a;

/* JADX INFO: renamed from: F0.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0590k {

    /* JADX INFO: renamed from: a */
    public static final a f2017a = a.f2018a;

    /* JADX INFO: renamed from: F0.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f2018a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC0590k m2369a() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                return C0592m.f2020b;
            }
            return i10 >= 30 ? C0591l.f2019b : C0593n.f2021b;
        }
    }

    /* JADX INFO: renamed from: a */
    C0500a mo2368a(Activity activity, InterfaceC0586g interfaceC0586g);
}
