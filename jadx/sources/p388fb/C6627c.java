package p388fb;

import ga.InterfaceC6693a;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.Set;
import p411ha.InterfaceC6776a;
import p424ia.C6880b;
import p437ja.C7805b;
import p500ob.AbstractC8515a;

/* JADX INFO: renamed from: fb.c */
/* JADX INFO: loaded from: classes.dex */
public class C6627c extends AbstractC8515a {

    /* JADX INFO: renamed from: c */
    private static final Set f25880c;

    static {
        HashSet hashSet = new HashSet();
        f25880c = hashSet;
        hashSet.add(InterfaceC6776a.f26902X0);
        hashSet.add(InterfaceC6776a.f26904Y0);
        hashSet.add(InterfaceC6776a.f26906Z0);
        hashSet.add(InterfaceC6693a.f26241H3);
        hashSet.add(InterfaceC6693a.f26247I3);
        hashSet.add(InterfaceC6693a.f26253J3);
    }

    public C6627c() {
        super(f25880c);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: a */
    public PrivateKey mo12588a(C6880b c6880b) {
        return new C6625a(c6880b);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: b */
    public PublicKey mo12589b(C7805b c7805b) {
        return new C6626b(c7805b);
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C6625a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof C6626b)) {
                throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + cls + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C6625a) || (key instanceof C6626b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
