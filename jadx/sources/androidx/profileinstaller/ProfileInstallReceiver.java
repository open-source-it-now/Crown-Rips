package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import androidx.privacysandbox.ads.adservices.measurement.ExecutorC3782k;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallReceiver$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3787a implements AbstractC3798h.c {
        C3787a() {
        }

        @Override // androidx.profileinstaller.AbstractC3798h.c
        /* JADX INFO: renamed from: a */
        public void mo16382a(int i10, Object obj) {
            AbstractC3798h.f15061b.mo16382a(i10, obj);
        }

        @Override // androidx.profileinstaller.AbstractC3798h.c
        /* JADX INFO: renamed from: b */
        public void mo16383b(int i10, Object obj) {
            AbstractC3798h.f15061b.mo16383b(i10, obj);
            ProfileInstallReceiver.this.setResultCode(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m16381a(AbstractC3798h.c cVar) {
        Process.sendSignal(Process.myPid(), 10);
        cVar.mo16383b(12, null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            AbstractC3798h.m16439j(context, new ExecutorC3782k(), new C3787a(), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    AbstractC3798h.m16440k(context, new ExecutorC3782k(), new C3787a());
                    return;
                } else {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        AbstractC3798h.m16432c(context, new ExecutorC3782k(), new C3787a());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            m16381a(new C3787a());
            return;
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        C3787a c3787a = new C3787a();
        if ("DROP_SHADER_CACHE".equals(string2)) {
            AbstractC3791a.m16395b(context, c3787a);
        } else {
            c3787a.mo16383b(16, null);
        }
    }
}
