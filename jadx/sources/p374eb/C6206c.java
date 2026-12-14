package p374eb;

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
import p387fa.AbstractC6621y;
import p424ia.C6880b;
import p437ja.C7805b;
import p500ob.AbstractC8515a;

/* JADX INFO: renamed from: eb.c */
/* JADX INFO: loaded from: classes.dex */
public class C6206c extends AbstractC8515a {

    /* JADX INFO: renamed from: c */
    private static final Set f23655c;

    static {
        HashSet hashSet = new HashSet();
        f23655c = hashSet;
        hashSet.add(InterfaceC6693a.f26384e4);
        hashSet.add(InterfaceC6693a.f26391f4);
        hashSet.add(InterfaceC6693a.f26398g4);
    }

    public C6206c() {
        super(f23655c);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: a */
    public PrivateKey mo12588a(C6880b c6880b) {
        return new C6204a(c6880b);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: b */
    public PublicKey mo12589b(C7805b c7805b) {
        return new C6205b(c7805b);
    }

    @Override // p500ob.AbstractC8515a, java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                return mo12588a(C6880b.m30137k(AbstractC6621y.m29010s(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
            } catch (Exception e10) {
                throw new InvalidKeySpecException(e10.toString());
            }
        }
        throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
    }

    @Override // p500ob.AbstractC8515a, java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof X509EncodedKeySpec) {
            try {
                return mo12589b(C7805b.m33935k(((X509EncodedKeySpec) keySpec).getEncoded()));
            } catch (Exception e10) {
                throw new InvalidKeySpecException(e10.toString());
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C6204a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof C6205b)) {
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
        if ((key instanceof C6204a) || (key instanceof C6205b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
