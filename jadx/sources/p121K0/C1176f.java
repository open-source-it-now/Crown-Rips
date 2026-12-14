package p121K0;

import android.content.Context;
import androidx.work.AbstractC3953m;
import androidx.work.EnumC3954n;
import p109J0.C1023b;
import p133L0.C1288g;
import p157N0.C1689p;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: K0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1176f extends AbstractC1173c {

    /* JADX INFO: renamed from: e */
    private static final String f3814e = AbstractC3953m.m17986f("NetworkNotRoamingCtrlr");

    public C1176f(Context context, InterfaceC1894a interfaceC1894a) {
        super(C1288g.m4839c(context, interfaceC1894a).m4842d());
    }

    @Override // p121K0.AbstractC1173c
    /* JADX INFO: renamed from: b */
    boolean mo4393b(C1689p c1689p) {
        return c1689p.f5528j.m17810b() == EnumC3954n.NOT_ROAMING;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p121K0.AbstractC1173c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean mo4394c(C1023b c1023b) {
        return (c1023b.m3930a() && c1023b.m3932c()) ? false : true;
    }
}
