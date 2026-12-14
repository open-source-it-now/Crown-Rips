package com.facebook.hermes.intl;

import android.icu.util.ULocale;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import p015B2.AbstractC0136g;
import p015B2.C0137h;
import p015B2.InterfaceC0131b;

/* JADX INFO: renamed from: com.facebook.hermes.intl.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4358e {

    /* JADX INFO: renamed from: com.facebook.hermes.intl.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC0131b f17626a;

        /* JADX INFO: renamed from: b */
        public HashMap f17627b = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static String m19359a(String[] strArr, String str) {
        while (Arrays.asList(strArr).indexOf(str) <= -1) {
            int iLastIndexOf = str.lastIndexOf("-");
            if (iLastIndexOf < 0) {
                return "";
            }
            if (iLastIndexOf >= 2 && str.charAt(iLastIndexOf - 2) == '-') {
                iLastIndexOf -= 2;
            }
            str = str.substring(0, iLastIndexOf);
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static ULocale m19360b(InterfaceC0131b interfaceC0131b) {
        boolean[] zArr = new boolean[1];
        ULocale uLocaleAcceptLanguage = ULocale.acceptLanguage(new ULocale[]{(ULocale) interfaceC0131b.mo527d()}, ULocale.getAvailableLocales(), zArr);
        if (zArr[0] || uLocaleAcceptLanguage == null) {
            return null;
        }
        return uLocaleAcceptLanguage;
    }

    /* JADX INFO: renamed from: c */
    public static a m19361c(String[] strArr) {
        a aVar = new a();
        for (String str : strArr) {
            InterfaceC0131b interfaceC0131bM556b = AbstractC0136g.m556b(str);
            ULocale uLocaleM19360b = m19360b(interfaceC0131bM556b);
            if (uLocaleM19360b != null) {
                aVar.f17626a = C0137h.m559k(uLocaleM19360b);
                aVar.f17627b = interfaceC0131bM556b.mo525b();
                return aVar;
            }
        }
        aVar.f17626a = C0137h.m557i();
        return aVar;
    }

    /* JADX INFO: renamed from: d */
    public static String[] m19362d(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (m19360b(AbstractC0136g.m556b(str)) != null) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: e */
    public static String[] m19363e() {
        ArrayList arrayList = new ArrayList();
        for (Locale locale : Locale.getAvailableLocales()) {
            arrayList.add(locale.toLanguageTag());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: f */
    public static a m19364f(String[] strArr) {
        return m19365g(strArr, m19363e());
    }

    /* JADX INFO: renamed from: g */
    public static a m19365g(String[] strArr, String[] strArr2) {
        a aVar = new a();
        for (String str : strArr) {
            InterfaceC0131b interfaceC0131bM556b = AbstractC0136g.m556b(str);
            String strM19359a = m19359a(strArr2, interfaceC0131bM556b.mo529f());
            if (!strM19359a.isEmpty()) {
                aVar.f17626a = AbstractC0136g.m556b(strM19359a);
                aVar.f17627b = interfaceC0131bM556b.mo525b();
                return aVar;
            }
        }
        aVar.f17626a = AbstractC0136g.m555a();
        return aVar;
    }

    /* JADX INFO: renamed from: h */
    public static String[] m19366h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        String[] strArrM19363e = m19363e();
        for (String str : strArr) {
            String strM19359a = m19359a(strArrM19363e, AbstractC0136g.m556b(str).mo529f());
            if (strM19359a != null && !strM19359a.isEmpty()) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
