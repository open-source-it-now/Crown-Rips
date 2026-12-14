package p361db;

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
import p424ia.C6880b;
import p437ja.C7805b;
import p500ob.AbstractC8515a;

/* JADX INFO: renamed from: db.c */
/* JADX INFO: loaded from: classes.dex */
public class C6086c extends AbstractC8515a {

    /* JADX INFO: renamed from: c */
    private static final Set f23033c;

    static {
        HashSet hashSet = new HashSet();
        f23033c = hashSet;
        hashSet.add(InterfaceC6693a.f26239H1);
        hashSet.add(InterfaceC6693a.f26257K1);
    }

    public C6086c() {
        super(f23033c);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: a */
    public PrivateKey mo12588a(C6880b c6880b) {
        return new C6084a(c6880b);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: b */
    public PublicKey mo12589b(C7805b c7805b) {
        return new C6085b(c7805b);
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C6084a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof C6085b)) {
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
        if ((key instanceof C6084a) || (key instanceof C6085b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
