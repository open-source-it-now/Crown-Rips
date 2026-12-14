package p500ob;

import p287Xa.AbstractC2886b;
import p287Xa.AbstractC2888d;
import p387fa.AbstractC6535C;
import p424ia.C6880b;
import p437ja.C7805b;
import qa.AbstractC8834a;

/* JADX INFO: renamed from: ob.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8516b {
    /* JADX INFO: renamed from: a */
    public static byte[] m36843a(C6880b c6880b) {
        try {
            return c6880b.m28973g("DER");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m36844b(AbstractC8834a abstractC8834a, AbstractC6535C abstractC6535C) {
        if (!abstractC8834a.m37746a()) {
            throw new IllegalArgumentException("public key found");
        }
        try {
            return m36843a(AbstractC2886b.m11247a(abstractC8834a, abstractC6535C));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m36845c(C7805b c7805b) {
        try {
            return c7805b.m28973g("DER");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m36846d(AbstractC8834a abstractC8834a) {
        if (abstractC8834a.m37746a()) {
            throw new IllegalArgumentException("private key found");
        }
        try {
            return m36845c(AbstractC2888d.m11259a(abstractC8834a));
        } catch (Exception unused) {
            return null;
        }
    }
}
