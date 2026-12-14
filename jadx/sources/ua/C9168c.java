package ua;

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
import p155Ma.C1575e;
import p155Ma.C1576f;
import p155Ma.C1577g;
import p411ha.InterfaceC6776a;
import p424ia.C6880b;
import p437ja.C7805b;
import p500ob.AbstractC8515a;
import p575ub.AbstractC9170a;
import p625ya.C9467b;
import p625ya.C9468c;

/* JADX INFO: renamed from: ua.c */
/* JADX INFO: loaded from: classes3.dex */
public class C9168c extends AbstractC8515a {

    /* JADX INFO: renamed from: c */
    private static final Set f34410c;

    static {
        HashSet hashSet = new HashSet();
        f34410c = hashSet;
        hashSet.add(InterfaceC6776a.f26902X0);
        hashSet.add(InterfaceC6776a.f26904Y0);
        hashSet.add(InterfaceC6776a.f26906Z0);
    }

    public C9168c() {
        super(f34410c);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: a */
    public PrivateKey mo12588a(C6880b c6880b) {
        return new C9166a(c6880b);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: b */
    public PublicKey mo12589b(C7805b c7805b) {
        return new C9167b(c7805b);
    }

    @Override // p500ob.AbstractC8515a, java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        C1576f c1576f;
        if (!(keySpec instanceof C9467b)) {
            return super.engineGeneratePrivate(keySpec);
        }
        C9467b c9467b = (C9467b) keySpec;
        C1575e c1575eM39366a = AbstractC9169d.m39366a(c9467b.m40238a().m40237b());
        if (c9467b.m40242e()) {
            c1576f = new C1576f(c1575eM39366a, c9467b.m40241d());
        } else {
            c1576f = new C1576f(c1575eM39366a, c9467b.m40239b());
            byte[] bArrM40240c = c9467b.m40240c();
            if (bArrM40240c != null && !AbstractC9170a.m39377k(bArrM40240c, c1576f.m5929d())) {
                throw new InvalidKeySpecException("public key data does not match private key data");
            }
        }
        return new C9166a(c1576f);
    }

    @Override // p500ob.AbstractC8515a, java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (!(keySpec instanceof C9468c)) {
            return super.engineGeneratePublic(keySpec);
        }
        C9468c c9468c = (C9468c) keySpec;
        return new C9167b(new C1577g(AbstractC9169d.m39366a(c9468c.m40243a().m40237b()), c9468c.m40244b()));
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C9166a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
            if (C9467b.class.isAssignableFrom(cls)) {
                C9166a c9166a = (C9166a) key;
                byte[] bArrM39362d = c9166a.m39362d();
                return bArrM39362d != null ? new C9467b(c9166a.m39359a(), bArrM39362d) : new C9467b(c9166a.m39359a(), c9166a.m39360b(), c9166a.m39361c().mo38830q());
            }
            if (C9468c.class.isAssignableFrom(cls)) {
                C9166a c9166a2 = (C9166a) key;
                return new C9468c(c9166a2.m39359a(), c9166a2.m39361c().mo38830q());
            }
        } else {
            if (!(key instanceof C9167b)) {
                throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
            if (C9468c.class.isAssignableFrom(cls)) {
                C9167b c9167b = (C9167b) key;
                return new C9468c(c9167b.m39365a(), c9167b.mo38830q());
            }
        }
        throw new InvalidKeySpecException("unknown key specification: " + cls + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C9166a) || (key instanceof C9167b)) {
            return key;
        }
        throw new InvalidKeyException("unsupported key type");
    }
}
