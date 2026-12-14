package p034C9;

/* JADX INFO: renamed from: C9.C0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0340C0 implements InterfaceC0338B0 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC0338B0)) {
            return false;
        }
        InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) obj;
        return mo1268c() == interfaceC0338B0.mo1268c() && mo1267b() == interfaceC0338B0.mo1267b() && getType().equals(interfaceC0338B0.getType());
    }

    public int hashCode() {
        int iHashCode = mo1267b().hashCode();
        if (AbstractC0354J0.m1362w(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (mo1268c() ? 17 : getType().hashCode());
    }

    public String toString() {
        if (mo1268c()) {
            return "*";
        }
        if (mo1267b() == EnumC0362N0.INVARIANT) {
            return getType().toString();
        }
        return mo1267b() + " " + getType();
    }
}
