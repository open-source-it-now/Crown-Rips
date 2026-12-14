package com.facebook.hermes.intl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p015B2.AbstractC0133d;
import p015B2.AbstractC0139j;

/* JADX INFO: renamed from: com.facebook.hermes.intl.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4359f {
    /* JADX INFO: renamed from: a */
    public static HashMap m19367a(List list, Object obj, List list2) {
        HashMap map = new HashMap();
        AbstractC4358e.a aVarM19364f = AbstractC0133d.m544h(AbstractC0133d.m537a(obj, "localeMatcher")).equals("lookup") ? AbstractC4358e.m19364f((String[]) list.toArray(new String[list.size()])) : AbstractC4358e.m19361c((String[]) list.toArray(new String[list.size()]));
        HashSet<String> hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object objM538b = AbstractC0133d.m538b();
            Object obj2 = objM538b;
            if (!aVarM19364f.f17627b.isEmpty()) {
                obj2 = objM538b;
                if (aVarM19364f.f17627b.containsKey(str)) {
                    String str2 = (String) aVarM19364f.f17627b.get(str);
                    boolean zIsEmpty = str2.isEmpty();
                    Object objM554r = str2;
                    if (zIsEmpty) {
                        objM554r = AbstractC0133d.m554r("true");
                    }
                    hashSet.add(str);
                    obj2 = objM554r;
                }
            }
            Object obj3 = obj2;
            if (AbstractC0133d.m543g(obj).containsKey(str)) {
                Object objM537a = AbstractC0133d.m537a(obj, str);
                boolean zM549m = AbstractC0133d.m549m(objM537a);
                Object objM551o = objM537a;
                if (zM549m) {
                    boolean zIsEmpty2 = AbstractC0133d.m544h(objM537a).isEmpty();
                    objM551o = objM537a;
                    if (zIsEmpty2) {
                        objM551o = AbstractC0133d.m551o(true);
                    }
                }
                obj3 = obj2;
                if (!AbstractC0133d.m550n(objM551o)) {
                    boolean zEquals = objM551o.equals(obj2);
                    obj3 = obj2;
                    if (!zEquals) {
                        hashSet.remove(str);
                        obj3 = objM551o;
                    }
                }
            }
            boolean zM546j = AbstractC0133d.m546j(obj3);
            Object objM569f = obj3;
            if (!zM546j) {
                objM569f = AbstractC0139j.m569f(str, obj3);
            }
            if (!AbstractC0133d.m549m(objM569f) || AbstractC0139j.m566c(str, AbstractC0133d.m544h(objM569f), aVarM19364f.f17626a)) {
                map.put(str, objM569f);
            } else {
                map.put(str, AbstractC0133d.m538b());
            }
        }
        for (String str3 : hashSet) {
            ArrayList arrayList = new ArrayList();
            String strM544h = AbstractC0133d.m544h(AbstractC0139j.m569f(str3, AbstractC0133d.m554r((String) aVarM19364f.f17627b.get(str3))));
            if (!AbstractC0133d.m549m(strM544h) || AbstractC0139j.m566c(str3, AbstractC0133d.m544h(strM544h), aVarM19364f.f17626a)) {
                arrayList.add(strM544h);
                aVarM19364f.f17626a.mo530g(str3, arrayList);
            }
        }
        map.put("locale", aVarM19364f.f17626a);
        return map;
    }
}
