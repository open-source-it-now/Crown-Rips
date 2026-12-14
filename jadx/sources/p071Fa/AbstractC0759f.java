package p071Fa;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.InterfaceC8238p;
import na.C8389h;
import p499oa.C8513a;
import pa.C8647b;

/* JADX INFO: renamed from: Fa.f */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0759f {

    /* JADX INFO: renamed from: a */
    final int f2445a;

    /* JADX INFO: renamed from: b */
    final int f2446b;

    /* JADX INFO: renamed from: Fa.f$a */
    static class a extends AbstractC0759f {

        /* JADX INFO: renamed from: c */
        private final InterfaceC8238p f2447c;

        a() {
            super(64, 64);
            this.f2447c = C8647b.m37212b(C8513a.m36835k());
        }
    }

    /* JADX INFO: renamed from: Fa.f$b */
    static class b extends AbstractC0759f {

        /* JADX INFO: renamed from: c */
        private final C8389h f2448c;

        /* JADX INFO: renamed from: d */
        private final C8389h f2449d;

        b() {
            super(168, 136);
            this.f2448c = new C8389h(128);
            this.f2449d = new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        }
    }

    AbstractC0759f(int i10, int i11) {
        this.f2445a = i10;
        this.f2446b = i11;
    }
}
