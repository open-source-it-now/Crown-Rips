package com.facebook.hermes.intl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p015B2.AbstractC0130a;
import p015B2.AbstractC0132c;
import p015B2.AbstractC0133d;
import p015B2.C0135f;
import p015B2.InterfaceC0131b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class NumberFormat {

    /* JADX INFO: renamed from: v */
    private static String[] f17468v = {"acre", "bit", "byte", "celsius", "centimeter", "day", "degree", "fahrenheit", "fluid-ounce", "foot", "gallon", "gigabit", "gigabyte", "gram", "hectare", "hour", "inch", "kilobit", "kilobyte", "kilogram", "kilometer", "liter", "megabit", "megabyte", "meter", "mile", "mile-scandinavian", "milliliter", "millimeter", "millisecond", "minute", "month", "ounce", "percent", "petabyte", "pound", "second", "stone", "terabit", "terabyte", "week", "yard", "year"};

    /* JADX INFO: renamed from: a */
    private InterfaceC4356c.h f17469a;

    /* JADX INFO: renamed from: f */
    private InterfaceC4356c.i f17474f;

    /* JADX INFO: renamed from: m */
    private InterfaceC4356c.f f17481m;

    /* JADX INFO: renamed from: p */
    private boolean f17484p;

    /* JADX INFO: renamed from: s */
    private InterfaceC4356c.b f17487s;

    /* JADX INFO: renamed from: b */
    private String f17470b = null;

    /* JADX INFO: renamed from: c */
    private InterfaceC4356c.c f17471c = InterfaceC4356c.c.SYMBOL;

    /* JADX INFO: renamed from: d */
    private InterfaceC4356c.d f17472d = InterfaceC4356c.d.STANDARD;

    /* JADX INFO: renamed from: e */
    private String f17473e = null;

    /* JADX INFO: renamed from: g */
    private boolean f17475g = true;

    /* JADX INFO: renamed from: h */
    private int f17476h = -1;

    /* JADX INFO: renamed from: i */
    private int f17477i = -1;

    /* JADX INFO: renamed from: j */
    private int f17478j = -1;

    /* JADX INFO: renamed from: k */
    private int f17479k = -1;

    /* JADX INFO: renamed from: l */
    private int f17480l = -1;

    /* JADX INFO: renamed from: n */
    private InterfaceC4356c.g f17482n = InterfaceC4356c.g.AUTO;

    /* JADX INFO: renamed from: q */
    private String f17485q = null;

    /* JADX INFO: renamed from: r */
    private InterfaceC4356c.e f17486r = null;

    /* JADX INFO: renamed from: t */
    private InterfaceC0131b f17488t = null;

    /* JADX INFO: renamed from: u */
    private InterfaceC0131b f17489u = null;

    /* JADX INFO: renamed from: o */
    private InterfaceC4356c f17483o = new C4363j();

    public NumberFormat(List<String> list, Map<String, Object> map) throws C0135f {
        m19286a(list, map);
        this.f17483o.mo19346l(this.f17488t, this.f17484p ? "" : this.f17485q, this.f17469a, this.f17472d, this.f17486r, this.f17487s).mo19340f(this.f17470b, this.f17471c).mo19344j(this.f17475g).mo19343i(this.f17476h).mo19341g(this.f17481m, this.f17479k, this.f17480l).mo19345k(this.f17481m, this.f17477i, this.f17478j).mo19339e(this.f17482n).mo19338d(this.f17473e, this.f17474f);
    }

    /* JADX INFO: renamed from: a */
    private void m19286a(List list, Map map) throws C0135f {
        Object objM552p;
        Object objM552p2;
        Object objM553q = AbstractC0133d.m553q();
        AbstractC4360g.a aVar = AbstractC4360g.a.STRING;
        AbstractC0133d.m539c(objM553q, "localeMatcher", AbstractC4360g.m19370c(map, "localeMatcher", aVar, AbstractC0130a.f497a, "best fit"));
        Object objM19370c = AbstractC4360g.m19370c(map, "numberingSystem", aVar, AbstractC0133d.m540d(), AbstractC0133d.m540d());
        if (!AbstractC0133d.m550n(objM19370c) && !m19287b(AbstractC0133d.m544h(objM19370c))) {
            throw new C0135f("Invalid numbering system !");
        }
        AbstractC0133d.m539c(objM553q, "nu", objM19370c);
        HashMap mapM19367a = AbstractC4359f.m19367a(list, objM553q, Collections.singletonList("nu"));
        InterfaceC0131b interfaceC0131b = (InterfaceC0131b) AbstractC0133d.m543g(mapM19367a).get("locale");
        this.f17488t = interfaceC0131b;
        this.f17489u = interfaceC0131b.mo528e();
        Object objM537a = AbstractC0133d.m537a(mapM19367a, "nu");
        if (AbstractC0133d.m546j(objM537a)) {
            this.f17484p = true;
            this.f17485q = this.f17483o.mo19337c(this.f17488t);
        } else {
            this.f17484p = false;
            this.f17485q = AbstractC0133d.m544h(objM537a);
        }
        m19293h(map);
        if (this.f17469a == InterfaceC4356c.h.CURRENCY) {
            double dM19379n = C4363j.m19379n(this.f17470b);
            objM552p = AbstractC0133d.m552p(dM19379n);
            objM552p2 = AbstractC0133d.m552p(dM19379n);
        } else {
            objM552p = AbstractC0133d.m552p(0.0d);
            objM552p2 = this.f17469a == InterfaceC4356c.h.PERCENT ? AbstractC0133d.m552p(0.0d) : AbstractC0133d.m552p(3.0d);
        }
        this.f17486r = (InterfaceC4356c.e) AbstractC4360g.m19371d(InterfaceC4356c.e.class, AbstractC0133d.m544h(AbstractC4360g.m19370c(map, "notation", aVar, new String[]{"standard", "scientific", "engineering", "compact"}, "standard")));
        m19292g(map, objM552p, objM552p2);
        Object objM19370c2 = AbstractC4360g.m19370c(map, "compactDisplay", aVar, new String[]{"short", "long"}, "short");
        if (this.f17486r == InterfaceC4356c.e.COMPACT) {
            this.f17487s = (InterfaceC4356c.b) AbstractC4360g.m19371d(InterfaceC4356c.b.class, AbstractC0133d.m544h(objM19370c2));
        }
        this.f17475g = AbstractC0133d.m541e(AbstractC4360g.m19370c(map, "useGrouping", AbstractC4360g.a.BOOLEAN, AbstractC0133d.m540d(), AbstractC0133d.m551o(true)));
        this.f17482n = (InterfaceC4356c.g) AbstractC4360g.m19371d(InterfaceC4356c.g.class, AbstractC0133d.m544h(AbstractC4360g.m19370c(map, "signDisplay", aVar, new String[]{"auto", "never", "always", "exceptZero"}, "auto")));
    }

    /* JADX INFO: renamed from: b */
    private boolean m19287b(String str) {
        return AbstractC0132c.m536e(str, 0, str.length() - 1);
    }

    /* JADX INFO: renamed from: c */
    private boolean m19288c(String str) {
        return Arrays.binarySearch(f17468v, str) >= 0;
    }

    /* JADX INFO: renamed from: d */
    private boolean m19289d(String str) {
        return m19291f(str).matches("^[A-Z][A-Z][A-Z]$");
    }

    /* JADX INFO: renamed from: e */
    private boolean m19290e(String str) {
        if (m19288c(str)) {
            return true;
        }
        int iIndexOf = str.indexOf("-per-");
        return iIndexOf >= 0 && str.indexOf("-per-", iIndexOf + 1) < 0 && m19288c(str.substring(0, iIndexOf)) && m19288c(str.substring(iIndexOf + 5));
    }

    /* JADX INFO: renamed from: f */
    private String m19291f(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 'a' || cCharAt > 'z') {
                sb2.append(cCharAt);
            } else {
                sb2.append((char) (cCharAt - ' '));
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    private void m19292g(Map map, Object obj, Object obj2) throws C0135f {
        Object objM19369b = AbstractC4360g.m19369b(map, "minimumIntegerDigits", AbstractC0133d.m552p(1.0d), AbstractC0133d.m552p(21.0d), AbstractC0133d.m552p(1.0d));
        Object objM537a = AbstractC0133d.m537a(map, "minimumFractionDigits");
        Object objM537a2 = AbstractC0133d.m537a(map, "maximumFractionDigits");
        Object objM537a3 = AbstractC0133d.m537a(map, "minimumSignificantDigits");
        Object objM537a4 = AbstractC0133d.m537a(map, "maximumSignificantDigits");
        this.f17476h = (int) Math.floor(AbstractC0133d.m542f(objM19369b));
        if (!AbstractC0133d.m550n(objM537a3) || !AbstractC0133d.m550n(objM537a4)) {
            this.f17481m = InterfaceC4356c.f.SIGNIFICANT_DIGITS;
            Object objM19368a = AbstractC4360g.m19368a("minimumSignificantDigits", objM537a3, AbstractC0133d.m552p(1.0d), AbstractC0133d.m552p(21.0d), AbstractC0133d.m552p(1.0d));
            Object objM19368a2 = AbstractC4360g.m19368a("maximumSignificantDigits", objM537a4, objM19368a, AbstractC0133d.m552p(21.0d), AbstractC0133d.m552p(21.0d));
            this.f17479k = (int) Math.floor(AbstractC0133d.m542f(objM19368a));
            this.f17480l = (int) Math.floor(AbstractC0133d.m542f(objM19368a2));
            return;
        }
        if (AbstractC0133d.m550n(objM537a) && AbstractC0133d.m550n(objM537a2)) {
            InterfaceC4356c.e eVar = this.f17486r;
            if (eVar == InterfaceC4356c.e.COMPACT) {
                this.f17481m = InterfaceC4356c.f.COMPACT_ROUNDING;
                return;
            }
            if (eVar == InterfaceC4356c.e.ENGINEERING) {
                this.f17481m = InterfaceC4356c.f.FRACTION_DIGITS;
                this.f17478j = 5;
                return;
            } else {
                this.f17481m = InterfaceC4356c.f.FRACTION_DIGITS;
                this.f17477i = (int) Math.floor(AbstractC0133d.m542f(obj));
                this.f17478j = (int) Math.floor(AbstractC0133d.m542f(obj2));
                return;
            }
        }
        this.f17481m = InterfaceC4356c.f.FRACTION_DIGITS;
        Object objM19368a3 = AbstractC4360g.m19368a("minimumFractionDigits", objM537a, AbstractC0133d.m552p(0.0d), AbstractC0133d.m552p(20.0d), AbstractC0133d.m540d());
        Object objM19368a4 = AbstractC4360g.m19368a("maximumFractionDigits", objM537a2, AbstractC0133d.m552p(0.0d), AbstractC0133d.m552p(20.0d), AbstractC0133d.m540d());
        if (AbstractC0133d.m550n(objM19368a3)) {
            objM19368a3 = AbstractC0133d.m552p(Math.min(AbstractC0133d.m542f(obj), AbstractC0133d.m542f(objM19368a4)));
        } else if (AbstractC0133d.m550n(objM19368a4)) {
            objM19368a4 = AbstractC0133d.m552p(Math.max(AbstractC0133d.m542f(obj2), AbstractC0133d.m542f(objM19368a3)));
        } else if (AbstractC0133d.m542f(objM19368a3) > AbstractC0133d.m542f(objM19368a4)) {
            throw new C0135f("minimumFractionDigits is greater than maximumFractionDigits");
        }
        this.f17477i = (int) Math.floor(AbstractC0133d.m542f(objM19368a3));
        this.f17478j = (int) Math.floor(AbstractC0133d.m542f(objM19368a4));
    }

    /* JADX INFO: renamed from: h */
    private void m19293h(Map map) throws C0135f {
        AbstractC4360g.a aVar = AbstractC4360g.a.STRING;
        this.f17469a = (InterfaceC4356c.h) AbstractC4360g.m19371d(InterfaceC4356c.h.class, AbstractC0133d.m544h(AbstractC4360g.m19370c(map, "style", aVar, new String[]{"decimal", "percent", FirebaseAnalytics.Param.CURRENCY, "unit"}, "decimal")));
        Object objM19370c = AbstractC4360g.m19370c(map, FirebaseAnalytics.Param.CURRENCY, aVar, AbstractC0133d.m540d(), AbstractC0133d.m540d());
        if (AbstractC0133d.m550n(objM19370c)) {
            if (this.f17469a == InterfaceC4356c.h.CURRENCY) {
                throw new C0135f("Expected currency style !");
            }
        } else if (!m19289d(AbstractC0133d.m544h(objM19370c))) {
            throw new C0135f("Malformed currency code !");
        }
        Object objM19370c2 = AbstractC4360g.m19370c(map, "currencyDisplay", aVar, new String[]{"symbol", "narrowSymbol", "code", AppMeasurementSdk.ConditionalUserProperty.NAME}, "symbol");
        Object objM19370c3 = AbstractC4360g.m19370c(map, "currencySign", aVar, new String[]{"accounting", "standard"}, "standard");
        Object objM19370c4 = AbstractC4360g.m19370c(map, "unit", aVar, AbstractC0133d.m540d(), AbstractC0133d.m540d());
        if (AbstractC0133d.m550n(objM19370c4)) {
            if (this.f17469a == InterfaceC4356c.h.UNIT) {
                throw new C0135f("Expected unit !");
            }
        } else if (!m19290e(AbstractC0133d.m544h(objM19370c4))) {
            throw new C0135f("Malformed unit identifier !");
        }
        Object objM19370c5 = AbstractC4360g.m19370c(map, "unitDisplay", aVar, new String[]{"long", "short", "narrow"}, "short");
        InterfaceC4356c.h hVar = this.f17469a;
        if (hVar == InterfaceC4356c.h.CURRENCY) {
            this.f17470b = m19291f(AbstractC0133d.m544h(objM19370c));
            this.f17471c = (InterfaceC4356c.c) AbstractC4360g.m19371d(InterfaceC4356c.c.class, AbstractC0133d.m544h(objM19370c2));
            this.f17472d = (InterfaceC4356c.d) AbstractC4360g.m19371d(InterfaceC4356c.d.class, AbstractC0133d.m544h(objM19370c3));
        } else if (hVar == InterfaceC4356c.h.UNIT) {
            this.f17473e = AbstractC0133d.m544h(objM19370c4);
            this.f17474f = (InterfaceC4356c.i) AbstractC4360g.m19371d(InterfaceC4356c.i.class, AbstractC0133d.m544h(objM19370c5));
        }
    }

    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        String strM544h = AbstractC0133d.m544h(AbstractC4360g.m19370c(map, "localeMatcher", AbstractC4360g.a.STRING, AbstractC0130a.f497a, "best fit"));
        String[] strArr = new String[list.size()];
        return strM544h.equals("best fit") ? Arrays.asList(AbstractC4358e.m19362d((String[]) list.toArray(strArr))) : Arrays.asList(AbstractC4358e.m19366h((String[]) list.toArray(strArr)));
    }

    public String format(double d10) {
        return this.f17483o.mo19336b(d10);
    }

    public List<Map<String, String>> formatToParts(double d10) {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator attributedCharacterIteratorMo19335a = this.f17483o.mo19335a(d10);
        StringBuilder sb2 = new StringBuilder();
        for (char cFirst = attributedCharacterIteratorMo19335a.first(); cFirst != 65535; cFirst = attributedCharacterIteratorMo19335a.next()) {
            sb2.append(cFirst);
            if (attributedCharacterIteratorMo19335a.getIndex() + 1 == attributedCharacterIteratorMo19335a.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = attributedCharacterIteratorMo19335a.getAttributes().keySet().iterator();
                String strMo19342h = it.hasNext() ? this.f17483o.mo19342h(it.next(), d10) : "literal";
                String string = sb2.toString();
                sb2.setLength(0);
                HashMap map = new HashMap();
                map.put("type", strMo19342h);
                map.put("value", string);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f17489u.mo524a());
        linkedHashMap.put("numberingSystem", this.f17485q);
        linkedHashMap.put("style", this.f17469a.toString());
        InterfaceC4356c.h hVar = this.f17469a;
        if (hVar == InterfaceC4356c.h.CURRENCY) {
            linkedHashMap.put(FirebaseAnalytics.Param.CURRENCY, this.f17470b);
            linkedHashMap.put("currencyDisplay", this.f17471c.toString());
            linkedHashMap.put("currencySign", this.f17472d.toString());
        } else if (hVar == InterfaceC4356c.h.UNIT) {
            linkedHashMap.put("unit", this.f17473e);
            linkedHashMap.put("unitDisplay", this.f17474f.toString());
        }
        int i10 = this.f17476h;
        if (i10 != -1) {
            linkedHashMap.put("minimumIntegerDigits", Integer.valueOf(i10));
        }
        InterfaceC4356c.f fVar = this.f17481m;
        if (fVar == InterfaceC4356c.f.SIGNIFICANT_DIGITS) {
            int i11 = this.f17480l;
            if (i11 != -1) {
                linkedHashMap.put("maximumSignificantDigits", Integer.valueOf(i11));
            }
            int i12 = this.f17479k;
            if (i12 != -1) {
                linkedHashMap.put("minimumSignificantDigits", Integer.valueOf(i12));
            }
        } else if (fVar == InterfaceC4356c.f.FRACTION_DIGITS) {
            int i13 = this.f17477i;
            if (i13 != -1) {
                linkedHashMap.put("minimumFractionDigits", Integer.valueOf(i13));
            }
            int i14 = this.f17478j;
            if (i14 != -1) {
                linkedHashMap.put("maximumFractionDigits", Integer.valueOf(i14));
            }
        }
        linkedHashMap.put("useGrouping", Boolean.valueOf(this.f17475g));
        linkedHashMap.put("notation", this.f17486r.toString());
        if (this.f17486r == InterfaceC4356c.e.COMPACT) {
            linkedHashMap.put("compactDisplay", this.f17487s.toString());
        }
        linkedHashMap.put("signDisplay", this.f17482n.toString());
        return linkedHashMap;
    }
}
