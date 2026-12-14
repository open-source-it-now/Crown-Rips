package com.facebook.hermes.intl;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p015B2.AbstractC0130a;
import p015B2.AbstractC0133d;
import p015B2.AbstractC0139j;
import p015B2.C0135f;
import p015B2.InterfaceC0131b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class Collator {

    /* JADX INFO: renamed from: a */
    private InterfaceC4354a.d f17437a;

    /* JADX INFO: renamed from: b */
    private InterfaceC4354a.c f17438b;

    /* JADX INFO: renamed from: c */
    private boolean f17439c;

    /* JADX INFO: renamed from: e */
    private boolean f17441e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4354a.b f17442f;

    /* JADX INFO: renamed from: g */
    private InterfaceC0131b f17443g;

    /* JADX INFO: renamed from: h */
    private InterfaceC0131b f17444h;

    /* JADX INFO: renamed from: d */
    private String f17440d = "default";

    /* JADX INFO: renamed from: i */
    private InterfaceC4354a f17445i = new C4361h();

    public Collator(List<String> list, Map<String, Object> map) throws C0135f {
        m19278a(list, map);
        this.f17445i.mo19298e(this.f17443g).mo19297d(this.f17441e).mo19296c(this.f17442f).mo19299f(this.f17438b).mo19300g(this.f17439c);
    }

    /* JADX INFO: renamed from: a */
    private void m19278a(List list, Map map) throws C0135f {
        AbstractC4360g.a aVar = AbstractC4360g.a.STRING;
        this.f17437a = (InterfaceC4354a.d) AbstractC4360g.m19371d(InterfaceC4354a.d.class, AbstractC0133d.m544h(AbstractC4360g.m19370c(map, "usage", aVar, AbstractC0130a.f501e, "sort")));
        Object objM553q = AbstractC0133d.m553q();
        AbstractC0133d.m539c(objM553q, "localeMatcher", AbstractC4360g.m19370c(map, "localeMatcher", aVar, AbstractC0130a.f497a, "best fit"));
        Object objM19370c = AbstractC4360g.m19370c(map, "numeric", AbstractC4360g.a.BOOLEAN, AbstractC0133d.m540d(), AbstractC0133d.m540d());
        if (!AbstractC0133d.m550n(objM19370c)) {
            objM19370c = AbstractC0133d.m554r(String.valueOf(AbstractC0133d.m541e(objM19370c)));
        }
        AbstractC0133d.m539c(objM553q, "kn", objM19370c);
        AbstractC0133d.m539c(objM553q, "kf", AbstractC4360g.m19370c(map, "caseFirst", aVar, AbstractC0130a.f500d, AbstractC0133d.m540d()));
        HashMap mapM19367a = AbstractC4359f.m19367a(list, objM553q, Arrays.asList("co", "kf", "kn"));
        InterfaceC0131b interfaceC0131b = (InterfaceC0131b) AbstractC0133d.m543g(mapM19367a).get("locale");
        this.f17443g = interfaceC0131b;
        this.f17444h = interfaceC0131b.mo528e();
        Object objM537a = AbstractC0133d.m537a(mapM19367a, "co");
        if (AbstractC0133d.m546j(objM537a)) {
            objM537a = AbstractC0133d.m554r("default");
        }
        this.f17440d = AbstractC0133d.m544h(objM537a);
        Object objM537a2 = AbstractC0133d.m537a(mapM19367a, "kn");
        if (AbstractC0133d.m546j(objM537a2)) {
            this.f17441e = false;
        } else {
            this.f17441e = Boolean.parseBoolean(AbstractC0133d.m544h(objM537a2));
        }
        Object objM537a3 = AbstractC0133d.m537a(mapM19367a, "kf");
        if (AbstractC0133d.m546j(objM537a3)) {
            objM537a3 = AbstractC0133d.m554r("false");
        }
        this.f17442f = (InterfaceC4354a.b) AbstractC4360g.m19371d(InterfaceC4354a.b.class, AbstractC0133d.m544h(objM537a3));
        if (this.f17437a == InterfaceC4354a.d.SEARCH) {
            ArrayList arrayListMo526c = this.f17443g.mo526c("collation");
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListMo526c.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC0139j.m568e((String) it.next()));
            }
            arrayList.add(AbstractC0139j.m568e(FirebaseAnalytics.Event.SEARCH));
            this.f17443g.mo530g("co", arrayList);
        }
        Object objM19370c2 = AbstractC4360g.m19370c(map, "sensitivity", AbstractC4360g.a.STRING, AbstractC0130a.f499c, AbstractC0133d.m540d());
        if (!AbstractC0133d.m550n(objM19370c2)) {
            this.f17438b = (InterfaceC4354a.c) AbstractC4360g.m19371d(InterfaceC4354a.c.class, AbstractC0133d.m544h(objM19370c2));
        } else if (this.f17437a == InterfaceC4354a.d.SORT) {
            this.f17438b = InterfaceC4354a.c.VARIANT;
        } else {
            this.f17438b = InterfaceC4354a.c.LOCALE;
        }
        this.f17439c = AbstractC0133d.m541e(AbstractC4360g.m19370c(map, "ignorePunctuation", AbstractC4360g.a.BOOLEAN, AbstractC0133d.m540d(), Boolean.FALSE));
    }

    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        return AbstractC0133d.m544h(AbstractC4360g.m19370c(map, "localeMatcher", AbstractC4360g.a.STRING, AbstractC0130a.f497a, "best fit")).equals("best fit") ? Arrays.asList(AbstractC4358e.m19362d((String[]) list.toArray(new String[list.size()]))) : Arrays.asList(AbstractC4358e.m19366h((String[]) list.toArray(new String[list.size()])));
    }

    public double compare(String str, String str2) {
        return this.f17445i.mo19294a(str, str2);
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f17444h.mo524a().replace("-kn-true", "-kn"));
        linkedHashMap.put("usage", this.f17437a.toString());
        InterfaceC4354a.c cVar = this.f17438b;
        if (cVar == InterfaceC4354a.c.LOCALE) {
            linkedHashMap.put("sensitivity", this.f17445i.mo19295b().toString());
        } else {
            linkedHashMap.put("sensitivity", cVar.toString());
        }
        linkedHashMap.put("ignorePunctuation", Boolean.valueOf(this.f17439c));
        linkedHashMap.put("collation", this.f17440d);
        linkedHashMap.put("numeric", Boolean.valueOf(this.f17441e));
        linkedHashMap.put("caseFirst", this.f17442f.toString());
        return linkedHashMap;
    }
}
