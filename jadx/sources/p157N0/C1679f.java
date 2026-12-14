package p157N0;

import android.database.Cursor;
import p516q0.AbstractC8667i;
import p516q0.AbstractC8675q;
import p516q0.C8679u;
import p541s0.AbstractC8902b;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: N0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1679f implements InterfaceC1678e {

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f5493a;

    /* JADX INFO: renamed from: b */
    private final AbstractC8667i f5494b;

    /* JADX INFO: renamed from: N0.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC8667i {
        a(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // p516q0.AbstractC8667i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo6491i(InterfaceC9097k interfaceC9097k, C1677d c1677d) {
            String str = c1677d.f5491a;
            if (str == null) {
                interfaceC9097k.mo37278c1(1);
            } else {
                interfaceC9097k.mo37275M(1, str);
            }
            Long l10 = c1677d.f5492b;
            if (l10 == null) {
                interfaceC9097k.mo37278c1(2);
            } else {
                interfaceC9097k.mo37279q0(2, l10.longValue());
            }
        }
    }

    public C1679f(AbstractC8675q abstractC8675q) {
        this.f5493a = abstractC8675q;
        this.f5494b = new a(abstractC8675q);
    }

    @Override // p157N0.InterfaceC1678e
    /* JADX INFO: renamed from: a */
    public Long mo6493a(String str) {
        C8679u c8679uM37353h = C8679u.m37353h("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            c8679uM37353h.mo37278c1(1);
        } else {
            c8679uM37353h.mo37275M(1, str);
        }
        this.f5493a.m37302d();
        Long lValueOf = null;
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5493a, c8679uM37353h, false, null);
        try {
            if (cursorM38041b.moveToFirst() && !cursorM38041b.isNull(0)) {
                lValueOf = Long.valueOf(cursorM38041b.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorM38041b.close();
            c8679uM37353h.release();
        }
    }

    @Override // p157N0.InterfaceC1678e
    /* JADX INFO: renamed from: b */
    public void mo6494b(C1677d c1677d) {
        this.f5493a.m37302d();
        this.f5493a.m37303e();
        try {
            this.f5494b.m37288j(c1677d);
            this.f5493a.m37300B();
        } finally {
            this.f5493a.m37305i();
        }
    }
}
