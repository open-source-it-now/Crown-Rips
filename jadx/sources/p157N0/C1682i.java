package p157N0;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import p516q0.AbstractC8667i;
import p516q0.AbstractC8675q;
import p516q0.AbstractC8682x;
import p516q0.C8679u;
import p541s0.AbstractC8901a;
import p541s0.AbstractC8902b;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: N0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1682i implements InterfaceC1681h {

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f5498a;

    /* JADX INFO: renamed from: b */
    private final AbstractC8667i f5499b;

    /* JADX INFO: renamed from: c */
    private final AbstractC8682x f5500c;

    /* JADX INFO: renamed from: N0.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC8667i {
        a(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // p516q0.AbstractC8667i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo6491i(InterfaceC9097k interfaceC9097k, C1680g c1680g) {
            String str = c1680g.f5496a;
            if (str == null) {
                interfaceC9097k.mo37278c1(1);
            } else {
                interfaceC9097k.mo37275M(1, str);
            }
            interfaceC9097k.mo37279q0(2, c1680g.f5497b);
        }
    }

    /* JADX INFO: renamed from: N0.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC8682x {
        b(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public C1682i(AbstractC8675q abstractC8675q) {
        this.f5498a = abstractC8675q;
        this.f5499b = new a(abstractC8675q);
        this.f5500c = new b(abstractC8675q);
    }

    @Override // p157N0.InterfaceC1681h
    /* JADX INFO: renamed from: a */
    public List mo6496a() {
        C8679u c8679uM37353h = C8679u.m37353h("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f5498a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5498a, c8679uM37353h, false, null);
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

    @Override // p157N0.InterfaceC1681h
    /* JADX INFO: renamed from: b */
    public C1680g mo6497b(String str) {
        C8679u c8679uM37353h = C8679u.m37353h("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            c8679uM37353h.mo37278c1(1);
        } else {
            c8679uM37353h.mo37275M(1, str);
        }
        this.f5498a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5498a, c8679uM37353h, false, null);
        try {
            return cursorM38041b.moveToFirst() ? new C1680g(cursorM38041b.getString(AbstractC8901a.m38039d(cursorM38041b, "work_spec_id")), cursorM38041b.getInt(AbstractC8901a.m38039d(cursorM38041b, "system_id"))) : null;
        } finally {
            cursorM38041b.close();
            c8679uM37353h.release();
        }
    }

    @Override // p157N0.InterfaceC1681h
    /* JADX INFO: renamed from: c */
    public void mo6498c(C1680g c1680g) {
        this.f5498a.m37302d();
        this.f5498a.m37303e();
        try {
            this.f5499b.m37288j(c1680g);
            this.f5498a.m37300B();
        } finally {
            this.f5498a.m37305i();
        }
    }

    @Override // p157N0.InterfaceC1681h
    /* JADX INFO: renamed from: d */
    public void mo6499d(String str) {
        this.f5498a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f5500c.m37368b();
        if (str == null) {
            interfaceC9097kM37368b.mo37278c1(1);
        } else {
            interfaceC9097kM37368b.mo37275M(1, str);
        }
        this.f5498a.m37303e();
        try {
            interfaceC9097kM37368b.mo37276R();
            this.f5498a.m37300B();
        } finally {
            this.f5498a.m37305i();
            this.f5500c.m37370h(interfaceC9097kM37368b);
        }
    }
}
