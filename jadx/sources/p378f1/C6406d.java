package p378f1;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;
import p217S0.AbstractC2271e;
import p217S0.InterfaceC2255Q;

/* JADX INFO: renamed from: f1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6406d implements InterfaceC2255Q {

    /* JADX INFO: renamed from: a */
    private static final Set f24684a = new HashSet();

    @Override // p217S0.InterfaceC2255Q
    /* JADX INFO: renamed from: a */
    public void mo8812a(String str, Throwable th) {
        if (AbstractC2271e.f7753a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // p217S0.InterfaceC2255Q
    /* JADX INFO: renamed from: b */
    public void mo8813b(String str) {
        m27303e(str, null);
    }

    @Override // p217S0.InterfaceC2255Q
    /* JADX INFO: renamed from: c */
    public void mo8814c(String str, Throwable th) {
        Set set = f24684a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }

    @Override // p217S0.InterfaceC2255Q
    /* JADX INFO: renamed from: d */
    public void mo8815d(String str) {
        mo8814c(str, null);
    }

    /* JADX INFO: renamed from: e */
    public void m27303e(String str, Throwable th) {
        if (AbstractC2271e.f7753a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
