package p227Sa;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.InterfaceC8238p;
import la.InterfaceC8239q;
import na.C8385d;
import na.C8387f;
import na.C8388g;
import na.C8389h;
import p499oa.C8513a;
import pa.C8647b;

/* JADX INFO: renamed from: Sa.g */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC2352g {

    /* JADX INFO: renamed from: Sa.g$a */
    static class a extends AbstractC2352g {

        /* JADX INFO: renamed from: a */
        private final C8385d f8114a = new C8385d();

        /* JADX INFO: renamed from: b */
        private final C8388g f8115b = new C8388g();

        /* JADX INFO: renamed from: c */
        private final InterfaceC8238p f8116c = C8647b.m37212b(C8513a.m36835k());

        a() {
        }
    }

    /* JADX INFO: renamed from: Sa.g$b */
    static class b extends AbstractC2352g {

        /* JADX INFO: renamed from: c */
        private final InterfaceC8239q f8119c = new C8389h(128);

        /* JADX INFO: renamed from: a */
        private final C8387f f8117a = new C8387f(UserVerificationMethods.USER_VERIFY_HANDPRINT);

        /* JADX INFO: renamed from: b */
        private final C8387f f8118b = new C8387f(UserVerificationMethods.USER_VERIFY_NONE);

        b() {
        }
    }

    AbstractC2352g() {
    }
}
