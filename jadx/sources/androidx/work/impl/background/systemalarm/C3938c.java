package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.AbstractC3953m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p109J0.C1025d;
import p157N0.C1689p;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3938c {

    /* JADX INFO: renamed from: e */
    private static final String f16124e = AbstractC3953m.m17986f("ConstraintsCmdHandler");

    /* JADX INFO: renamed from: a */
    private final Context f16125a;

    /* JADX INFO: renamed from: b */
    private final int f16126b;

    /* JADX INFO: renamed from: c */
    private final C3940e f16127c;

    /* JADX INFO: renamed from: d */
    private final C1025d f16128d;

    C3938c(Context context, int i10, C3940e c3940e) {
        this.f16125a = context;
        this.f16126b = i10;
        this.f16127c = c3940e;
        this.f16128d = new C1025d(context, c3940e.m17918f(), null);
    }

    /* JADX INFO: renamed from: a */
    void m17908a() {
        List<C1689p> listMo6520g = this.f16127c.m17919g().m3058s().mo17861M().mo6520g();
        ConstraintProxy.m17886a(this.f16125a, listMo6520g);
        this.f16128d.m3937d(listMo6520g);
        ArrayList arrayList = new ArrayList(listMo6520g.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C1689p c1689p : listMo6520g) {
            String str = c1689p.f5519a;
            if (jCurrentTimeMillis >= c1689p.m6508a() && (!c1689p.m6509b() || this.f16128d.m3936c(str))) {
                arrayList.add(c1689p);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((C1689p) it.next()).f5519a;
            Intent intentM17895b = C3937b.m17895b(this.f16125a, str2);
            AbstractC3953m.m17984c().mo17987a(f16124e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            C3940e c3940e = this.f16127c;
            c3940e.m17922k(new C3940e.b(c3940e, intentM17895b, this.f16126b));
        }
        this.f16128d.m3938e();
    }
}
