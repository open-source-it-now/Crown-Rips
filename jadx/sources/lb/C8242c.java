package lb;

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

/* JADX INFO: renamed from: lb.c */
/* JADX INFO: loaded from: classes.dex */
public class C8242c extends AbstractC8515a {

    /* JADX INFO: renamed from: c */
    private static final Set f31195c;

    static {
        HashSet hashSet = new HashSet();
        f31195c = hashSet;
        hashSet.add(InterfaceC6693a.f26495v4);
        hashSet.add(InterfaceC6693a.f26501w4);
        hashSet.add(InterfaceC6693a.f26507x4);
        hashSet.add(InterfaceC6693a.f26513y4);
        hashSet.add(InterfaceC6693a.f26519z4);
        hashSet.add(InterfaceC6693a.f26200A4);
        hashSet.add(InterfaceC6693a.f26206B4);
        hashSet.add(InterfaceC6693a.f26212C4);
        hashSet.add(InterfaceC6693a.f26218D4);
        hashSet.add(InterfaceC6693a.f26224E4);
        hashSet.add(InterfaceC6693a.f26230F4);
        hashSet.add(InterfaceC6693a.f26236G4);
        hashSet.add(InterfaceC6693a.f26242H4);
        hashSet.add(InterfaceC6693a.f26248I4);
        hashSet.add(InterfaceC6693a.f26254J4);
        hashSet.add(InterfaceC6693a.f26260K4);
        hashSet.add(InterfaceC6693a.f26266L4);
        hashSet.add(InterfaceC6693a.f26272M4);
        hashSet.add(InterfaceC6693a.f26278N4);
        hashSet.add(InterfaceC6693a.f26284O4);
        hashSet.add(InterfaceC6693a.f26290P4);
        hashSet.add(InterfaceC6693a.f26296Q4);
        hashSet.add(InterfaceC6693a.f26302R4);
        hashSet.add(InterfaceC6693a.f26308S4);
        hashSet.add(InterfaceC6693a.f26314T4);
        hashSet.add(InterfaceC6693a.f26320U4);
        hashSet.add(InterfaceC6693a.f26326V4);
        hashSet.add(InterfaceC6693a.f26332W4);
        hashSet.add(InterfaceC6693a.f26338X4);
        hashSet.add(InterfaceC6693a.f26344Y4);
        hashSet.add(InterfaceC6693a.f26350Z4);
        hashSet.add(InterfaceC6693a.f26357a5);
        hashSet.add(InterfaceC6693a.f26364b5);
        hashSet.add(InterfaceC6693a.f26371c5);
        hashSet.add(InterfaceC6693a.f26378d5);
        hashSet.add(InterfaceC6693a.f26385e5);
        hashSet.add(InterfaceC6693a.f26392f5);
        hashSet.add(InterfaceC6693a.f26399g5);
        hashSet.add(InterfaceC6693a.f26406h5);
        hashSet.add(InterfaceC6693a.f26413i5);
        hashSet.add(InterfaceC6693a.f26420j5);
        hashSet.add(InterfaceC6693a.f26427k5);
        hashSet.add(InterfaceC6693a.f26434l5);
        hashSet.add(InterfaceC6693a.f26441m5);
    }

    public C8242c() {
        super(f31195c);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: a */
    public PrivateKey mo12588a(C6880b c6880b) {
        return new C8240a(c6880b);
    }

    @Override // p612xa.InterfaceC9358a
    /* JADX INFO: renamed from: b */
    public PublicKey mo12589b(C7805b c7805b) {
        return new C8241b(c7805b);
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C8240a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof C8241b)) {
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
        if ((key instanceof C8240a) || (key instanceof C8241b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
