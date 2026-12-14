package com.facebook.hermes.intl;

import android.icu.lang.UCharacter;
import android.icu.util.ULocale;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p015B2.C0135f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class Intl {
    /* JADX INFO: renamed from: a */
    private static List m19285a(List list) throws C0135f {
        if (list.size() == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str == null) {
                throw new C0135f("Incorrect locale information provided");
            }
            if (str.isEmpty()) {
                throw new C0135f("Incorrect locale information provided");
            }
            String strM19358a = AbstractC4357d.m19358a(str);
            if (!strM19358a.isEmpty() && !arrayList.contains(strM19358a)) {
                arrayList.add(strM19358a);
            }
        }
        return arrayList;
    }

    public static List<String> getCanonicalLocales(List<String> list) {
        return m19285a(list);
    }

    public static String toLocaleLowerCase(List<String> list, String str) {
        return UCharacter.toLowerCase((ULocale) AbstractC4358e.m19361c((String[]) list.toArray(new String[list.size()])).f17626a.mo531h(), str);
    }

    public static String toLocaleUpperCase(List<String> list, String str) {
        return UCharacter.toUpperCase((ULocale) AbstractC4358e.m19361c((String[]) list.toArray(new String[list.size()])).f17626a.mo531h(), str);
    }
}
