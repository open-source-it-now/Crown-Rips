package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.AbstractServiceC3755p;
import androidx.work.AbstractC3953m;
import p169O0.AbstractC1775m;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends AbstractServiceC3755p implements C3940e.c {

    /* JADX INFO: renamed from: d */
    private static final String f16116d = AbstractC3953m.m17986f("SystemAlarmService");

    /* JADX INFO: renamed from: b */
    private C3940e f16117b;

    /* JADX INFO: renamed from: c */
    private boolean f16118c;

    /* JADX INFO: renamed from: e */
    private void m17888e() {
        C3940e c3940e = new C3940e(this);
        this.f16117b = c3940e;
        c3940e.m17923m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.C3940e.c
    /* JADX INFO: renamed from: a */
    public void mo17889a() {
        this.f16118c = true;
        AbstractC3953m.m17984c().mo17987a(f16116d, "All commands completed in dispatcher", new Throwable[0]);
        AbstractC1775m.m7006a();
        stopSelf();
    }

    @Override // androidx.lifecycle.AbstractServiceC3755p, android.app.Service
    public void onCreate() {
        super.onCreate();
        m17888e();
        this.f16118c = false;
    }

    @Override // androidx.lifecycle.AbstractServiceC3755p, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f16118c = true;
        this.f16117b.m17921j();
    }

    @Override // androidx.lifecycle.AbstractServiceC3755p, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f16118c) {
            AbstractC3953m.m17984c().mo17989d(f16116d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f16117b.m17921j();
            m17888e();
            this.f16118c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f16117b.m17915a(intent, i11);
        return 3;
    }
}
