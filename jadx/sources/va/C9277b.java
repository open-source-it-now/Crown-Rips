package va;

import java.security.BasicPermission;
import java.security.Permission;
import java.util.StringTokenizer;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: va.b */
/* JADX INFO: loaded from: classes3.dex */
public class C9277b extends BasicPermission {

    /* JADX INFO: renamed from: a */
    private final String f34847a;

    /* JADX INFO: renamed from: b */
    private final int f34848b;

    public C9277b(String str, String str2) {
        super(str, str2);
        this.f34847a = str2;
        this.f34848b = m39762a(str2);
    }

    /* JADX INFO: renamed from: a */
    private int m39762a(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(AbstractC9178i.m39414f(str), " ,");
        int i10 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals("threadlocalecimplicitlyca")) {
                i10 |= 1;
            } else if (strNextToken.equals("ecimplicitlyca")) {
                i10 |= 2;
            } else if (strNextToken.equals("threadlocaldhdefaultparams")) {
                i10 |= 4;
            } else if (strNextToken.equals("dhdefaultparams")) {
                i10 |= 8;
            } else if (strNextToken.equals("acceptableeccurves")) {
                i10 |= 16;
            } else if (strNextToken.equals("additionalecparameters")) {
                i10 |= 32;
            } else if (strNextToken.equals("all")) {
                i10 = 63;
            }
        }
        if (i10 != 0) {
            return i10;
        }
        throw new IllegalArgumentException("unknown permissions passed to mask");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9277b) {
            C9277b c9277b = (C9277b) obj;
            if (this.f34848b == c9277b.f34848b && getName().equals(c9277b.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public String getActions() {
        return this.f34847a;
    }

    public int hashCode() {
        return getName().hashCode() + this.f34848b;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof C9277b) || !getName().equals(permission.getName())) {
            return false;
        }
        int i10 = this.f34848b;
        int i11 = ((C9277b) permission).f34848b;
        return (i10 & i11) == i11;
    }
}
