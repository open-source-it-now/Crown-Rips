package p500ob;

import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Set;
import p387fa.C6611t;
import p424ia.C6880b;
import p437ja.C7805b;
import p612xa.InterfaceC9358a;

/* JADX INFO: renamed from: ob.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8515a extends KeyFactorySpi implements InterfaceC9358a {

    /* JADX INFO: renamed from: a */
    private final Set f32242a;

    /* JADX INFO: renamed from: b */
    private final C6611t f32243b = null;

    protected AbstractC8515a(Set set) {
        this.f32242a = set;
    }

    /* JADX INFO: renamed from: c */
    private void m36842c(C6611t c6611t) throws InvalidKeySpecException {
        C6611t c6611t2 = this.f32243b;
        if (c6611t2 != null) {
            if (c6611t2.m29013r(c6611t)) {
                return;
            }
            throw new InvalidKeySpecException("incorrect algorithm OID for key: " + c6611t);
        }
        if (this.f32242a.contains(c6611t)) {
            return;
        }
        throw new InvalidKeySpecException("incorrect algorithm OID for key: " + c6611t);
    }

    @Override // java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            C6880b c6880bM30137k = C6880b.m30137k(((PKCS8EncodedKeySpec) keySpec).getEncoded());
            m36842c(c6880bM30137k.m30141m().m33933i());
            return mo12588a(c6880bM30137k);
        } catch (IllegalStateException e10) {
            throw new InvalidKeySpecException(e10.getMessage());
        } catch (InvalidKeySpecException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new InvalidKeySpecException(e12.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof X509EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
        }
        try {
            C7805b c7805bM33935k = C7805b.m33935k(((X509EncodedKeySpec) keySpec).getEncoded());
            m36842c(c7805bM33935k.m33936i().m33933i());
            return mo12589b(c7805bM33935k);
        } catch (InvalidKeySpecException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new InvalidKeySpecException(e11.toString());
        }
    }
}
