package p514pb;

import p387fa.C6611t;
import p411ha.InterfaceC6776a;

/* JADX INFO: renamed from: pb.e */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC8652e {
    /* JADX INFO: renamed from: a */
    static C6611t m37217a(String str) {
        if (str.equals("SHA-256")) {
            return InterfaceC6776a.f26911c;
        }
        if (str.equals("SHA-512")) {
            return InterfaceC6776a.f26915e;
        }
        if (str.equals("SHAKE128")) {
            return InterfaceC6776a.f26931m;
        }
        if (str.equals("SHAKE256")) {
            return InterfaceC6776a.f26933n;
        }
        throw new IllegalArgumentException("unrecognized digest: " + str);
    }
}
