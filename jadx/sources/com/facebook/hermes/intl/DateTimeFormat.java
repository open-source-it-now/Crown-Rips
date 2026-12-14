package com.facebook.hermes.intl;

import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import p015B2.AbstractC0130a;
import p015B2.AbstractC0132c;
import p015B2.AbstractC0133d;
import p015B2.C0135f;
import p015B2.InterfaceC0131b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class DateTimeFormat {

    /* JADX INFO: renamed from: d */
    private boolean f17449d;

    /* JADX INFO: renamed from: e */
    private String f17450e;

    /* JADX INFO: renamed from: f */
    private boolean f17451f;

    /* JADX INFO: renamed from: g */
    private String f17452g;

    /* JADX INFO: renamed from: h */
    private Object f17453h;

    /* JADX INFO: renamed from: i */
    private InterfaceC4355b.g f17454i;

    /* JADX INFO: renamed from: j */
    private InterfaceC4355b.e f17455j;

    /* JADX INFO: renamed from: k */
    private InterfaceC4355b.m f17456k;

    /* JADX INFO: renamed from: l */
    private InterfaceC4355b.d f17457l;

    /* JADX INFO: renamed from: m */
    private InterfaceC4355b.n f17458m;

    /* JADX INFO: renamed from: n */
    private InterfaceC4355b.i f17459n;

    /* JADX INFO: renamed from: o */
    private InterfaceC4355b.c f17460o;

    /* JADX INFO: renamed from: p */
    private InterfaceC4355b.f f17461p;

    /* JADX INFO: renamed from: q */
    private InterfaceC4355b.h f17462q;

    /* JADX INFO: renamed from: r */
    private InterfaceC4355b.j f17463r;

    /* JADX INFO: renamed from: s */
    private InterfaceC4355b.l f17464s;

    /* JADX INFO: renamed from: t */
    private InterfaceC4355b.b f17465t;

    /* JADX INFO: renamed from: u */
    private InterfaceC4355b.k f17466u;

    /* JADX INFO: renamed from: b */
    private InterfaceC0131b f17447b = null;

    /* JADX INFO: renamed from: c */
    private InterfaceC0131b f17448c = null;

    /* JADX INFO: renamed from: v */
    private Object f17467v = null;

    /* JADX INFO: renamed from: a */
    InterfaceC4355b f17446a = new C4362i();

    public DateTimeFormat(List<String> list, Map<String, Object> map) throws C0135f {
        m19281c(list, map);
        this.f17446a.mo19307d(this.f17447b, this.f17449d ? "" : this.f17450e, this.f17451f ? "" : this.f17452g, this.f17455j, this.f17456k, this.f17457l, this.f17458m, this.f17459n, this.f17460o, this.f17461p, this.f17462q, this.f17463r, this.f17464s, this.f17454i, this.f17467v, this.f17465t, this.f17466u, this.f17453h);
    }

    /* JADX INFO: renamed from: a */
    private Object m19279a() {
        return this.f17446a.mo19310g(this.f17447b);
    }

    /* JADX INFO: renamed from: b */
    private Object m19280b(Object obj, String str, String str2) throws C0135f {
        if (!AbstractC0133d.m548l(obj)) {
            throw new C0135f("Invalid options object !");
        }
        boolean z10 = true;
        if (str.equals("date") || str.equals("any")) {
            String[] strArr = {"weekday", "year", "month", "day"};
            for (int i10 = 0; i10 < 4; i10++) {
                if (!AbstractC0133d.m550n(AbstractC0133d.m537a(obj, strArr[i10]))) {
                    z10 = false;
                }
            }
        }
        if (str.equals("time") || str.equals("any")) {
            String[] strArr2 = {"hour", "minute", "second"};
            for (int i11 = 0; i11 < 3; i11++) {
                if (!AbstractC0133d.m550n(AbstractC0133d.m537a(obj, strArr2[i11]))) {
                    z10 = false;
                }
            }
        }
        if (!AbstractC0133d.m550n(AbstractC0133d.m537a(obj, "dateStyle")) || !AbstractC0133d.m550n(AbstractC0133d.m537a(obj, "timeStyle"))) {
            z10 = false;
        }
        if (z10 && (str2.equals("date") || str2.equals("all"))) {
            String[] strArr3 = {"year", "month", "day"};
            for (int i12 = 0; i12 < 3; i12++) {
                AbstractC0133d.m539c(obj, strArr3[i12], "numeric");
            }
        }
        if (z10 && (str2.equals("time") || str2.equals("all"))) {
            String[] strArr4 = {"hour", "minute", "second"};
            for (int i13 = 0; i13 < 3; i13++) {
                AbstractC0133d.m539c(obj, strArr4[i13], "numeric");
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    private void m19281c(List list, Map map) throws C0135f {
        List listAsList = Arrays.asList("ca", "nu", "hc");
        Object objM19280b = m19280b(map, "any", "date");
        Object objM553q = AbstractC0133d.m553q();
        AbstractC4360g.a aVar = AbstractC4360g.a.STRING;
        AbstractC0133d.m539c(objM553q, "localeMatcher", AbstractC4360g.m19370c(objM19280b, "localeMatcher", aVar, AbstractC0130a.f497a, "best fit"));
        Object objM19370c = AbstractC4360g.m19370c(objM19280b, "calendar", aVar, AbstractC0133d.m540d(), AbstractC0133d.m540d());
        if (!AbstractC0133d.m550n(objM19370c) && !m19282d(AbstractC0133d.m544h(objM19370c))) {
            throw new C0135f("Invalid calendar option !");
        }
        AbstractC0133d.m539c(objM553q, "ca", objM19370c);
        Object objM19370c2 = AbstractC4360g.m19370c(objM19280b, "numberingSystem", aVar, AbstractC0133d.m540d(), AbstractC0133d.m540d());
        if (!AbstractC0133d.m550n(objM19370c2) && !m19282d(AbstractC0133d.m544h(objM19370c2))) {
            throw new C0135f("Invalid numbering system !");
        }
        AbstractC0133d.m539c(objM553q, "nu", objM19370c2);
        Object objM19370c3 = AbstractC4360g.m19370c(objM19280b, "hour12", AbstractC4360g.a.BOOLEAN, AbstractC0133d.m540d(), AbstractC0133d.m540d());
        Object objM19370c4 = AbstractC4360g.m19370c(objM19280b, "hourCycle", aVar, new String[]{"h11", "h12", "h23", "h24"}, AbstractC0133d.m540d());
        if (!AbstractC0133d.m550n(objM19370c3)) {
            objM19370c4 = AbstractC0133d.m538b();
        }
        AbstractC0133d.m539c(objM553q, "hc", objM19370c4);
        HashMap mapM19367a = AbstractC4359f.m19367a(list, objM553q, listAsList);
        InterfaceC0131b interfaceC0131b = (InterfaceC0131b) AbstractC0133d.m543g(mapM19367a).get("locale");
        this.f17447b = interfaceC0131b;
        this.f17448c = interfaceC0131b.mo528e();
        Object objM537a = AbstractC0133d.m537a(mapM19367a, "ca");
        if (AbstractC0133d.m546j(objM537a)) {
            this.f17449d = true;
            this.f17450e = this.f17446a.mo19308e(this.f17447b);
        } else {
            this.f17449d = false;
            this.f17450e = AbstractC0133d.m544h(objM537a);
        }
        Object objM537a2 = AbstractC0133d.m537a(mapM19367a, "nu");
        if (AbstractC0133d.m546j(objM537a2)) {
            this.f17451f = true;
            this.f17452g = this.f17446a.mo19306c(this.f17447b);
        } else {
            this.f17451f = false;
            this.f17452g = AbstractC0133d.m544h(objM537a2);
        }
        Object objM537a3 = AbstractC0133d.m537a(mapM19367a, "hc");
        Object objM537a4 = AbstractC0133d.m537a(objM19280b, "timeZone");
        this.f17467v = AbstractC0133d.m550n(objM537a4) ? m19279a() : m19283e(objM537a4.toString());
        this.f17455j = (InterfaceC4355b.e) AbstractC4360g.m19371d(InterfaceC4355b.e.class, AbstractC0133d.m544h(AbstractC4360g.m19370c(objM19280b, "formatMatcher", aVar, new String[]{"basic", "best fit"}, "best fit")));
        this.f17456k = (InterfaceC4355b.m) AbstractC4360g.m19371d(InterfaceC4355b.m.class, AbstractC4360g.m19370c(objM19280b, "weekday", aVar, new String[]{"long", "short", "narrow"}, AbstractC0133d.m540d()));
        this.f17457l = (InterfaceC4355b.d) AbstractC4360g.m19371d(InterfaceC4355b.d.class, AbstractC4360g.m19370c(objM19280b, "era", aVar, new String[]{"long", "short", "narrow"}, AbstractC0133d.m540d()));
        this.f17458m = (InterfaceC4355b.n) AbstractC4360g.m19371d(InterfaceC4355b.n.class, AbstractC4360g.m19370c(objM19280b, "year", aVar, new String[]{"numeric", "2-digit"}, AbstractC0133d.m540d()));
        this.f17459n = (InterfaceC4355b.i) AbstractC4360g.m19371d(InterfaceC4355b.i.class, AbstractC4360g.m19370c(objM19280b, "month", aVar, new String[]{"numeric", "2-digit", "long", "short", "narrow"}, AbstractC0133d.m540d()));
        this.f17460o = (InterfaceC4355b.c) AbstractC4360g.m19371d(InterfaceC4355b.c.class, AbstractC4360g.m19370c(objM19280b, "day", aVar, new String[]{"numeric", "2-digit"}, AbstractC0133d.m540d()));
        Object objM19370c5 = AbstractC4360g.m19370c(objM19280b, "hour", aVar, new String[]{"numeric", "2-digit"}, AbstractC0133d.m540d());
        this.f17461p = (InterfaceC4355b.f) AbstractC4360g.m19371d(InterfaceC4355b.f.class, objM19370c5);
        this.f17462q = (InterfaceC4355b.h) AbstractC4360g.m19371d(InterfaceC4355b.h.class, AbstractC4360g.m19370c(objM19280b, "minute", aVar, new String[]{"numeric", "2-digit"}, AbstractC0133d.m540d()));
        this.f17463r = (InterfaceC4355b.j) AbstractC4360g.m19371d(InterfaceC4355b.j.class, AbstractC4360g.m19370c(objM19280b, "second", aVar, new String[]{"numeric", "2-digit"}, AbstractC0133d.m540d()));
        this.f17464s = (InterfaceC4355b.l) AbstractC4360g.m19371d(InterfaceC4355b.l.class, AbstractC4360g.m19370c(objM19280b, "timeZoneName", aVar, new String[]{"long", "longOffset", "longGeneric", "short", "shortOffset", "shortGeneric"}, AbstractC0133d.m540d()));
        this.f17465t = (InterfaceC4355b.b) AbstractC4360g.m19371d(InterfaceC4355b.b.class, AbstractC4360g.m19370c(objM19280b, "dateStyle", aVar, new String[]{"full", "long", "medium", "short"}, AbstractC0133d.m540d()));
        Object objM19370c6 = AbstractC4360g.m19370c(objM19280b, "timeStyle", aVar, new String[]{"full", "long", "medium", "short"}, AbstractC0133d.m540d());
        this.f17466u = (InterfaceC4355b.k) AbstractC4360g.m19371d(InterfaceC4355b.k.class, objM19370c6);
        if (AbstractC0133d.m550n(objM19370c5) && AbstractC0133d.m550n(objM19370c6)) {
            this.f17454i = InterfaceC4355b.g.UNDEFINED;
        } else {
            InterfaceC4355b.g gVarMo19309f = this.f17446a.mo19309f(this.f17447b);
            InterfaceC4355b.g gVar = AbstractC0133d.m546j(objM537a3) ? gVarMo19309f : (InterfaceC4355b.g) AbstractC4360g.m19371d(InterfaceC4355b.g.class, objM537a3);
            if (!AbstractC0133d.m550n(objM19370c3)) {
                if (AbstractC0133d.m541e(objM19370c3)) {
                    gVar = InterfaceC4355b.g.H11;
                    if (gVarMo19309f != gVar && gVarMo19309f != InterfaceC4355b.g.H23) {
                        gVar = InterfaceC4355b.g.H12;
                    }
                } else {
                    gVar = (gVarMo19309f == InterfaceC4355b.g.H11 || gVarMo19309f == InterfaceC4355b.g.H23) ? InterfaceC4355b.g.H23 : InterfaceC4355b.g.H24;
                }
            }
            this.f17454i = gVar;
        }
        this.f17453h = objM19370c3;
    }

    /* JADX INFO: renamed from: d */
    private boolean m19282d(String str) {
        return AbstractC0132c.m536e(str, 0, str.length() - 1);
    }

    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        String strM544h = AbstractC0133d.m544h(AbstractC4360g.m19370c(map, "localeMatcher", AbstractC4360g.a.STRING, AbstractC0130a.f497a, "best fit"));
        String[] strArr = new String[list.size()];
        return strM544h.equals("best fit") ? Arrays.asList(AbstractC4358e.m19362d((String[]) list.toArray(strArr))) : Arrays.asList(AbstractC4358e.m19366h((String[]) list.toArray(strArr)));
    }

    /* JADX INFO: renamed from: e */
    public String m19283e(String str) throws C0135f {
        for (String str2 : TimeZone.getAvailableIDs()) {
            if (m19284f(str2).equals(m19284f(str))) {
                return str2;
            }
        }
        throw new C0135f("Invalid timezone name!");
    }

    /* JADX INFO: renamed from: f */
    public String m19284f(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 'A' || cCharAt > 'Z') {
                sb2.append(cCharAt);
            } else {
                sb2.append((char) (cCharAt + ' '));
            }
        }
        return sb2.toString();
    }

    public String format(double d10) {
        return this.f17446a.mo19305b(d10);
    }

    public List<Map<String, String>> formatToParts(double d10) {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator attributedCharacterIteratorMo19304a = this.f17446a.mo19304a(d10);
        StringBuilder sb2 = new StringBuilder();
        for (char cFirst = attributedCharacterIteratorMo19304a.first(); cFirst != 65535; cFirst = attributedCharacterIteratorMo19304a.next()) {
            sb2.append(cFirst);
            if (attributedCharacterIteratorMo19304a.getIndex() + 1 == attributedCharacterIteratorMo19304a.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = attributedCharacterIteratorMo19304a.getAttributes().keySet().iterator();
                String strMo19311h = it.hasNext() ? this.f17446a.mo19311h(it.next(), sb2.toString()) : "literal";
                String string = sb2.toString();
                sb2.setLength(0);
                HashMap map = new HashMap();
                map.put("type", strMo19311h);
                map.put("value", string);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f17448c.mo524a());
        linkedHashMap.put("numberingSystem", this.f17452g);
        linkedHashMap.put("calendar", this.f17450e);
        linkedHashMap.put("timeZone", this.f17467v);
        InterfaceC4355b.g gVar = this.f17454i;
        if (gVar != InterfaceC4355b.g.UNDEFINED) {
            linkedHashMap.put("hourCycle", gVar.toString());
            InterfaceC4355b.g gVar2 = this.f17454i;
            if (gVar2 == InterfaceC4355b.g.H11 || gVar2 == InterfaceC4355b.g.H12) {
                linkedHashMap.put("hour12", Boolean.TRUE);
            } else {
                linkedHashMap.put("hour12", Boolean.FALSE);
            }
        }
        InterfaceC4355b.m mVar = this.f17456k;
        if (mVar != InterfaceC4355b.m.UNDEFINED) {
            linkedHashMap.put("weekday", mVar.toString());
        }
        InterfaceC4355b.d dVar = this.f17457l;
        if (dVar != InterfaceC4355b.d.UNDEFINED) {
            linkedHashMap.put("era", dVar.toString());
        }
        InterfaceC4355b.n nVar = this.f17458m;
        if (nVar != InterfaceC4355b.n.UNDEFINED) {
            linkedHashMap.put("year", nVar.toString());
        }
        InterfaceC4355b.i iVar = this.f17459n;
        if (iVar != InterfaceC4355b.i.UNDEFINED) {
            linkedHashMap.put("month", iVar.toString());
        }
        InterfaceC4355b.c cVar = this.f17460o;
        if (cVar != InterfaceC4355b.c.UNDEFINED) {
            linkedHashMap.put("day", cVar.toString());
        }
        InterfaceC4355b.f fVar = this.f17461p;
        if (fVar != InterfaceC4355b.f.UNDEFINED) {
            linkedHashMap.put("hour", fVar.toString());
        }
        InterfaceC4355b.h hVar = this.f17462q;
        if (hVar != InterfaceC4355b.h.UNDEFINED) {
            linkedHashMap.put("minute", hVar.toString());
        }
        InterfaceC4355b.j jVar = this.f17463r;
        if (jVar != InterfaceC4355b.j.UNDEFINED) {
            linkedHashMap.put("second", jVar.toString());
        }
        InterfaceC4355b.l lVar = this.f17464s;
        if (lVar != InterfaceC4355b.l.UNDEFINED) {
            linkedHashMap.put("timeZoneName", lVar.toString());
        }
        InterfaceC4355b.b bVar = this.f17465t;
        if (bVar != InterfaceC4355b.b.UNDEFINED) {
            linkedHashMap.put("dateStyle", bVar.toString());
        }
        InterfaceC4355b.k kVar = this.f17466u;
        if (kVar != InterfaceC4355b.k.UNDEFINED) {
            linkedHashMap.put("timeStyle", kVar.toString());
        }
        return linkedHashMap;
    }
}
