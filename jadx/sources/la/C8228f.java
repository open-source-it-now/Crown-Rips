package la;

import java.security.Permission;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: la.f */
/* JADX INFO: loaded from: classes3.dex */
public class C8228f extends Permission {

    /* JADX INFO: renamed from: a */
    private final Set f31172a;

    public C8228f(String str) {
        super(str);
        HashSet hashSet = new HashSet();
        this.f31172a = hashSet;
        hashSet.add(str);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C8228f) && this.f31172a.equals(((C8228f) obj).f31172a);
    }

    @Override // java.security.Permission
    public String getActions() {
        return this.f31172a.toString();
    }

    public int hashCode() {
        return this.f31172a.hashCode();
    }

    @Override // java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof C8228f)) {
            return false;
        }
        C8228f c8228f = (C8228f) permission;
        return getName().equals(c8228f.getName()) || this.f31172a.containsAll(c8228f.f31172a);
    }
}
