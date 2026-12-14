package p157N0;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import p516q0.AbstractC8667i;
import p516q0.AbstractC8675q;
import p516q0.C8679u;
import p541s0.AbstractC8902b;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: N0.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1694u implements InterfaceC1693t {

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f5560a;

    /* JADX INFO: renamed from: b */
    private final AbstractC8667i f5561b;

    /* JADX INFO: renamed from: N0.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC8667i {
        a(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // p516q0.AbstractC8667i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo6491i(InterfaceC9097k interfaceC9097k, C1692s c1692s) {
            String str = c1692s.f5558a;
            if (str == null) {
                interfaceC9097k.mo37278c1(1);
            } else {
                interfaceC9097k.mo37275M(1, str);
            }
            String str2 = c1692s.f5559b;
            if (str2 == null) {
                interfaceC9097k.mo37278c1(2);
            } else {
                interfaceC9097k.mo37275M(2, str2);
            }
        }
    }

    public C1694u(AbstractC8675q abstractC8675q) {
        this.f5560a = abstractC8675q;
        this.f5561b = new a(abstractC8675q);
    }

    @Override // p157N0.InterfaceC1693t
    /* JADX INFO: renamed from: a */
    public List mo6535a(String str) {
        C8679u c8679uM37353h = C8679u.m37353h("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            c8679uM37353h.mo37278c1(1);
        } else {
            c8679uM37353h.mo37275M(1, str);
        }
        this.f5560a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5560a, c8679uM37353h, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
            while (cursorM38041b.moveToNext()) {
                arrayList.add(cursorM38041b.getString(0));
            }
            cursorM38041b.close();
            c8679uM37353h.release();
            return arrayList;
        } catch (Throwable th) {
            cursorM38041b.close();
            c8679uM37353h.release();
            throw th;
        }
    }

    @Override // p157N0.InterfaceC1693t
    /* JADX INFO: renamed from: b */
    public void mo6536b(C1692s c1692s) {
        this.f5560a.m37302d();
        this.f5560a.m37303e();
        try {
            this.f5561b.m37288j(c1692s);
            this.f5560a.m37300B();
        } finally {
            this.f5560a.m37305i();
        }
    }
}
