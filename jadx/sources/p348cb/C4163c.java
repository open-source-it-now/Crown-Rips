package p348cb;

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

/* JADX INFO: renamed from: cb.c */
/* JADX INFO: loaded from: classes.dex */
public class C4163c extends AbstractC8515a {

    /* JADX INFO: renamed from: c */
    private static final Set f16929c;

    static {
        HashSet hashSet = new HashSet();
        f16929c = hashSet;
        hashSet.add(InterfaceC6693a.f26305S1);
        hashSet.add(InterfaceC6693a.f26311T1);
        hashSet.add(InterfaceC6693a.f26317U1);
        hashSet.add(InterfaceC6693a.f26323V1);
        hashSet.add(InterfaceC6693a.f26329W1);
        hashSet.add(InterfaceC6693a.f26335X1);
    }

    public C4163c() {
        super(f16929c);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: a */
    public PrivateKey mo12588a(C6880b c6880b) {
        return new C4161a(c6880b);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: b */
    public PublicKey mo12589b(C7805b c7805b) {
        return new C4162b(c7805b);
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C4161a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof C4162b)) {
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
        if ((key instanceof C4161a) || (key instanceof C4162b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
