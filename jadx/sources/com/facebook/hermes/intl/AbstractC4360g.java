package com.facebook.hermes.intl;

import java.util.Arrays;
import p015B2.AbstractC0133d;
import p015B2.C0135f;

/* JADX INFO: renamed from: com.facebook.hermes.intl.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4360g {

    /* JADX INFO: renamed from: com.facebook.hermes.intl.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        BOOLEAN,
        STRING
    }

    /* JADX INFO: renamed from: a */
    public static Object m19368a(String str, Object obj, Object obj2, Object obj3, Object obj4) throws C0135f {
        if (AbstractC0133d.m550n(obj)) {
            return obj4;
        }
        if (!AbstractC0133d.m547k(obj)) {
            throw new C0135f(str + " value is invalid.");
        }
        double dM542f = AbstractC0133d.m542f(obj);
        if (!Double.isNaN(dM542f) && dM542f <= AbstractC0133d.m542f(obj3) && dM542f >= AbstractC0133d.m542f(obj2)) {
            return obj;
        }
        throw new C0135f(str + " value is invalid.");
    }

    /* JADX INFO: renamed from: b */
    public static Object m19369b(Object obj, String str, Object obj2, Object obj3, Object obj4) {
        return m19368a(str, AbstractC0133d.m537a(obj, str), obj2, obj3, obj4);
    }

    /* JADX INFO: renamed from: c */
    public static Object m19370c(Object obj, String str, a aVar, Object obj2, Object obj3) throws C0135f {
        Object objM537a = AbstractC0133d.m537a(obj, str);
        if (AbstractC0133d.m550n(objM537a)) {
            return obj3;
        }
        if (AbstractC0133d.m546j(objM537a)) {
            objM537a = "";
        }
        if (aVar == a.BOOLEAN && !AbstractC0133d.m545i(objM537a)) {
            throw new C0135f("Boolean option expected but not found");
        }
        if (aVar == a.STRING && !AbstractC0133d.m549m(objM537a)) {
            throw new C0135f("String option expected but not found");
        }
        if (AbstractC0133d.m550n(obj2) || Arrays.asList((Object[]) obj2).contains(objM537a)) {
            return objM537a;
        }
        throw new C0135f("String option expected but not found");
    }

    /* JADX INFO: renamed from: d */
    public static Enum m19371d(Class cls, Object obj) {
        try {
            if (AbstractC0133d.m550n(obj)) {
                return Enum.valueOf(cls, "UNDEFINED");
            }
            if (AbstractC0133d.m546j(obj)) {
                return null;
            }
            String strM544h = AbstractC0133d.m544h(obj);
            if (strM544h.equals("2-digit")) {
                return Enum.valueOf(cls, "DIGIT2");
            }
            for (Enum r10 : (Enum[]) cls.getEnumConstants()) {
                if (r10.name().compareToIgnoreCase(strM544h) == 0) {
                    return r10;
                }
            }
            return null;
        } catch (IllegalArgumentException unused) {
        }
    }
}
