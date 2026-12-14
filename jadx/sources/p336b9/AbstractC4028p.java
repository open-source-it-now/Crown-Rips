package p336b9;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7919c;

/* JADX INFO: renamed from: b9.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4028p {
    /* JADX INFO: renamed from: a */
    private static final boolean m18265a(InterfaceC4030r interfaceC4030r) {
        C7919c c7919cMo8319d;
        InterfaceC4010B interfaceC4010B = (InterfaceC4010B) CollectionsKt.m34250H0(interfaceC4030r.mo8353h());
        InterfaceC4036x type = interfaceC4010B != null ? interfaceC4010B.getType() : null;
        InterfaceC4022j interfaceC4022j = type instanceof InterfaceC4022j ? (InterfaceC4022j) type : null;
        if (interfaceC4022j == null) {
            return false;
        }
        InterfaceC4021i interfaceC4021iMo8335j = interfaceC4022j.mo8335j();
        return (interfaceC4021iMo8335j instanceof InterfaceC4019g) && (c7919cMo8319d = ((InterfaceC4019g) interfaceC4021iMo8335j).mo8319d()) != null && Intrinsics.m34617b(c7919cMo8319d.m34147a(), "java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m18266b(InterfaceC4030r interfaceC4030r) {
        String strM34183b = interfaceC4030r.getName().m34183b();
        int iHashCode = strM34183b.hashCode();
        if (iHashCode != -1776922004) {
            if (iHashCode == -1295482945) {
                if (strM34183b.equals("equals")) {
                    return m18265a(interfaceC4030r);
                }
                return false;
            }
            if (iHashCode != 147696667 || !strM34183b.equals("hashCode")) {
                return false;
            }
        } else if (!strM34183b.equals("toString")) {
            return false;
        }
        return interfaceC4030r.mo8353h().isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m18267c(InterfaceC4029q interfaceC4029q) {
        Intrinsics.checkNotNullParameter(interfaceC4029q, "<this>");
        return interfaceC4029q.mo8347P().mo8308H() && (interfaceC4029q instanceof InterfaceC4030r) && m18266b((InterfaceC4030r) interfaceC4029q);
    }
}
