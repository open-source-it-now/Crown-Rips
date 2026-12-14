package com.facebook.hermes.intl;

import android.icu.text.DateFormat;
import android.icu.text.NumberingSystem;
import android.icu.text.SimpleDateFormat;
import android.icu.util.Calendar;
import android.icu.util.TimeZone;
import android.icu.util.ULocale;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import p015B2.AbstractC0133d;
import p015B2.AbstractC0139j;
import p015B2.C0135f;
import p015B2.InterfaceC0131b;

/* JADX INFO: renamed from: com.facebook.hermes.intl.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4362i implements InterfaceC4355b {

    /* JADX INFO: renamed from: a */
    private DateFormat f17634a = null;

    /* JADX INFO: renamed from: com.facebook.hermes.intl.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f17635a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f17636b;

        static {
            int[] iArr = new int[InterfaceC4355b.k.values().length];
            f17636b = iArr;
            try {
                iArr[InterfaceC4355b.k.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17636b[InterfaceC4355b.k.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17636b[InterfaceC4355b.k.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17636b[InterfaceC4355b.k.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17636b[InterfaceC4355b.k.UNDEFINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[InterfaceC4355b.b.values().length];
            f17635a = iArr2;
            try {
                iArr2[InterfaceC4355b.b.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17635a[InterfaceC4355b.b.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17635a[InterfaceC4355b.b.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f17635a[InterfaceC4355b.b.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f17635a[InterfaceC4355b.b.UNDEFINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.hermes.intl.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {
        /* JADX INFO: renamed from: a */
        public static String m19378a(String str) {
            StringBuilder sb2 = new StringBuilder();
            boolean z10 = false;
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt == '\'') {
                    z10 = !z10;
                } else if (!z10 && ((cCharAt >= 'A' && cCharAt <= 'Z') || (cCharAt >= 'a' && cCharAt <= 'z'))) {
                    sb2.append(str.charAt(i10));
                }
            }
            return sb2.toString();
        }
    }

    C4362i() {
    }

    /* JADX INFO: renamed from: i */
    private static String m19373i(InterfaceC0131b interfaceC0131b, InterfaceC4355b.b bVar, InterfaceC4355b.k kVar) {
        if (bVar == InterfaceC4355b.b.UNDEFINED) {
            return ((SimpleDateFormat) DateFormat.getTimeInstance(m19377m(kVar), (ULocale) interfaceC0131b.mo531h())).toLocalizedPattern();
        }
        return kVar == InterfaceC4355b.k.UNDEFINED ? ((SimpleDateFormat) DateFormat.getDateInstance(m19376l(bVar), (ULocale) interfaceC0131b.mo531h())).toLocalizedPattern() : ((SimpleDateFormat) DateFormat.getDateTimeInstance(m19376l(bVar), m19377m(kVar), (ULocale) interfaceC0131b.mo531h())).toLocalizedPattern();
    }

    /* JADX INFO: renamed from: j */
    private static String m19374j(InterfaceC0131b interfaceC0131b, InterfaceC4355b.m mVar, InterfaceC4355b.d dVar, InterfaceC4355b.n nVar, InterfaceC4355b.i iVar, InterfaceC4355b.c cVar, InterfaceC4355b.f fVar, InterfaceC4355b.h hVar, InterfaceC4355b.j jVar, InterfaceC4355b.l lVar, InterfaceC4355b.g gVar, InterfaceC4355b.b bVar, InterfaceC4355b.k kVar, Object obj) {
        StringBuilder sb2 = new StringBuilder();
        if (bVar == InterfaceC4355b.b.UNDEFINED && kVar == InterfaceC4355b.k.UNDEFINED) {
            sb2.append(mVar.m19332b());
            sb2.append(dVar.m19316b());
            sb2.append(nVar.m19334b());
            sb2.append(iVar.m19325b());
            sb2.append(cVar.m19314b());
            if (gVar == InterfaceC4355b.g.H11 || gVar == InterfaceC4355b.g.H12) {
                sb2.append(fVar.m19319b());
            } else {
                sb2.append(fVar.m19320c());
            }
            sb2.append(hVar.m19323b());
            sb2.append(jVar.m19327b());
            sb2.append(lVar.m19330b());
        } else {
            sb2.append(m19373i(interfaceC0131b, bVar, kVar));
            HashMap mapMo525b = interfaceC0131b.mo525b();
            if (mapMo525b.containsKey("hc")) {
                String str = (String) mapMo525b.get("hc");
                if (str == "h11" || str == "h12") {
                    m19375k(sb2, new char[]{'H', 'K', 'k'}, 'h');
                } else if (str == "h23" || str == "h24") {
                    m19375k(sb2, new char[]{'h', 'H', 'K'}, 'k');
                }
            }
            if (gVar == InterfaceC4355b.g.H11 || gVar == InterfaceC4355b.g.H12) {
                m19375k(sb2, new char[]{'H', 'K', 'k'}, 'h');
            } else if (gVar == InterfaceC4355b.g.H23 || gVar == InterfaceC4355b.g.H24) {
                m19375k(sb2, new char[]{'h', 'H', 'K'}, 'k');
            }
            if (!AbstractC0133d.m550n(obj) && !AbstractC0133d.m546j(obj)) {
                if (AbstractC0133d.m541e(obj)) {
                    m19375k(sb2, new char[]{'H', 'K', 'k'}, 'h');
                } else {
                    m19375k(sb2, new char[]{'h', 'H', 'K'}, 'k');
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    private static void m19375k(StringBuilder sb2, char[] cArr, char c10) {
        for (int i10 = 0; i10 < sb2.length(); i10++) {
            for (char c11 : cArr) {
                if (sb2.charAt(i10) == c11) {
                    sb2.setCharAt(i10, c10);
                    break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    static int m19376l(InterfaceC4355b.b bVar) throws C0135f {
        int i10 = a.f17635a[bVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        throw new C0135f("Invalid DateStyle: " + bVar.toString());
    }

    /* JADX INFO: renamed from: m */
    static int m19377m(InterfaceC4355b.k kVar) throws C0135f {
        int i10 = a.f17636b[kVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        throw new C0135f("Invalid DateStyle: " + kVar.toString());
    }

    @Override // com.facebook.hermes.intl.InterfaceC4355b
    /* JADX INFO: renamed from: a */
    public AttributedCharacterIterator mo19304a(double d10) {
        return this.f17634a.formatToCharacterIterator(Double.valueOf(d10));
    }

    @Override // com.facebook.hermes.intl.InterfaceC4355b
    /* JADX INFO: renamed from: b */
    public String mo19305b(double d10) {
        return this.f17634a.format(new Date((long) d10));
    }

    @Override // com.facebook.hermes.intl.InterfaceC4355b
    /* JADX INFO: renamed from: c */
    public String mo19306c(InterfaceC0131b interfaceC0131b) {
        return NumberingSystem.getInstance((ULocale) interfaceC0131b.mo531h()).getName();
    }

    @Override // com.facebook.hermes.intl.InterfaceC4355b
    /* JADX INFO: renamed from: d */
    public void mo19307d(InterfaceC0131b interfaceC0131b, String str, String str2, InterfaceC4355b.e eVar, InterfaceC4355b.m mVar, InterfaceC4355b.d dVar, InterfaceC4355b.n nVar, InterfaceC4355b.i iVar, InterfaceC4355b.c cVar, InterfaceC4355b.f fVar, InterfaceC4355b.h hVar, InterfaceC4355b.j jVar, InterfaceC4355b.l lVar, InterfaceC4355b.g gVar, Object obj, InterfaceC4355b.b bVar, InterfaceC4355b.k kVar, Object obj2) throws C0135f {
        Calendar calendar;
        InterfaceC0131b interfaceC0131b2;
        String strM19374j = m19374j(interfaceC0131b, mVar, dVar, nVar, iVar, cVar, fVar, hVar, jVar, lVar, gVar, bVar, kVar, obj2);
        if (str.isEmpty()) {
            calendar = null;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(AbstractC0133d.m544h(str));
            InterfaceC0131b interfaceC0131bMo528e = interfaceC0131b.mo528e();
            interfaceC0131bMo528e.mo530g("ca", arrayList);
            calendar = Calendar.getInstance((ULocale) interfaceC0131bMo528e.mo531h());
        }
        if (str2.isEmpty()) {
            interfaceC0131b2 = interfaceC0131b;
        } else {
            try {
                if (NumberingSystem.getInstanceByName(AbstractC0133d.m544h(str2)) == null) {
                    throw new C0135f("Invalid numbering system: " + str2);
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(AbstractC0133d.m544h(str2));
                interfaceC0131b2 = interfaceC0131b;
                interfaceC0131b2.mo530g("nu", arrayList2);
            } catch (RuntimeException unused) {
                throw new C0135f("Invalid numbering system: " + str2);
            }
        }
        if (calendar != null) {
            this.f17634a = DateFormat.getPatternInstance(calendar, strM19374j, (ULocale) interfaceC0131b2.mo531h());
        } else {
            this.f17634a = DateFormat.getPatternInstance(strM19374j, (ULocale) interfaceC0131b2.mo531h());
        }
        if (AbstractC0133d.m550n(obj) || AbstractC0133d.m546j(obj)) {
            return;
        }
        this.f17634a.setTimeZone(TimeZone.getTimeZone(AbstractC0133d.m544h(obj)));
    }

    @Override // com.facebook.hermes.intl.InterfaceC4355b
    /* JADX INFO: renamed from: e */
    public String mo19308e(InterfaceC0131b interfaceC0131b) {
        return AbstractC0139j.m567d(DateFormat.getDateInstance(3, (ULocale) interfaceC0131b.mo531h()).getCalendar().getType());
    }

    @Override // com.facebook.hermes.intl.InterfaceC4355b
    /* JADX INFO: renamed from: f */
    public InterfaceC4355b.g mo19309f(InterfaceC0131b interfaceC0131b) {
        try {
            String strM19378a = b.m19378a(((SimpleDateFormat) DateFormat.getTimeInstance(0, (ULocale) interfaceC0131b.mo531h())).toPattern());
            if (strM19378a.contains(String.valueOf('h'))) {
                return InterfaceC4355b.g.H12;
            }
            if (strM19378a.contains(String.valueOf('K'))) {
                return InterfaceC4355b.g.H11;
            }
            return strM19378a.contains(String.valueOf('H')) ? InterfaceC4355b.g.H23 : InterfaceC4355b.g.H24;
        } catch (ClassCastException unused) {
            return InterfaceC4355b.g.H24;
        }
    }

    @Override // com.facebook.hermes.intl.InterfaceC4355b
    /* JADX INFO: renamed from: g */
    public String mo19310g(InterfaceC0131b interfaceC0131b) {
        return Calendar.getInstance((ULocale) interfaceC0131b.mo531h()).getTimeZone().getID();
    }

    @Override // com.facebook.hermes.intl.InterfaceC4355b
    /* JADX INFO: renamed from: h */
    public String mo19311h(AttributedCharacterIterator.Attribute attribute, String str) {
        if (attribute == DateFormat.Field.DAY_OF_WEEK) {
            return "weekday";
        }
        if (attribute == DateFormat.Field.ERA) {
            return "era";
        }
        if (attribute == DateFormat.Field.YEAR) {
            try {
                Double.parseDouble(str);
                return "year";
            } catch (NumberFormatException unused) {
                return "yearName";
            }
        }
        if (attribute == DateFormat.Field.MONTH) {
            return "month";
        }
        if (attribute == DateFormat.Field.DAY_OF_MONTH) {
            return "day";
        }
        if (attribute == DateFormat.Field.HOUR0 || attribute == DateFormat.Field.HOUR1 || attribute == DateFormat.Field.HOUR_OF_DAY0 || attribute == DateFormat.Field.HOUR_OF_DAY1) {
            return "hour";
        }
        if (attribute == DateFormat.Field.MINUTE) {
            return "minute";
        }
        if (attribute == DateFormat.Field.SECOND) {
            return "second";
        }
        if (attribute == DateFormat.Field.TIME_ZONE) {
            return "timeZoneName";
        }
        if (attribute == DateFormat.Field.AM_PM) {
            return "dayPeriod";
        }
        return attribute.toString().equals("android.icu.text.DateFormat$Field(related year)") ? "relatedYear" : "literal";
    }
}
