package p015B2;

import android.icu.text.Collator;
import android.icu.text.NumberingSystem;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: B2.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0139j {

    /* JADX INFO: renamed from: a */
    public static String f507a = "calendar";

    /* JADX INFO: renamed from: b */
    public static String f508b = "ca";

    /* JADX INFO: renamed from: c */
    public static String f509c = "numbers";

    /* JADX INFO: renamed from: d */
    public static String f510d = "nu";

    /* JADX INFO: renamed from: e */
    public static String f511e = "hours";

    /* JADX INFO: renamed from: f */
    public static String f512f = "hc";

    /* JADX INFO: renamed from: g */
    public static String f513g = "collation";

    /* JADX INFO: renamed from: h */
    public static String f514h = "co";

    /* JADX INFO: renamed from: i */
    public static String f515i = "colnumeric";

    /* JADX INFO: renamed from: j */
    public static String f516j = "kn";

    /* JADX INFO: renamed from: k */
    public static String f517k = "colcasefirst";

    /* JADX INFO: renamed from: l */
    public static String f518l = "kf";

    /* JADX INFO: renamed from: m */
    private static HashMap f519m = new a();

    /* JADX INFO: renamed from: n */
    private static HashMap f520n = new b();

    /* JADX INFO: renamed from: o */
    private static final Map f521o = new c();

    /* JADX INFO: renamed from: p */
    private static Map f522p = new d();

    /* JADX INFO: renamed from: q */
    private static Map f523q = new e();

    /* JADX INFO: renamed from: r */
    private static Map f524r = new f();

    /* JADX INFO: renamed from: B2.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends HashMap {
        a() {
            put(AbstractC0139j.f508b, AbstractC0139j.f507a);
            put(AbstractC0139j.f510d, AbstractC0139j.f509c);
            put(AbstractC0139j.f512f, AbstractC0139j.f511e);
            put(AbstractC0139j.f514h, AbstractC0139j.f513g);
            put(AbstractC0139j.f516j, AbstractC0139j.f515i);
            put(AbstractC0139j.f518l, AbstractC0139j.f517k);
        }
    }

    /* JADX INFO: renamed from: B2.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends HashMap {
        b() {
            put(AbstractC0139j.f507a, AbstractC0139j.f508b);
            put(AbstractC0139j.f509c, AbstractC0139j.f510d);
            put(AbstractC0139j.f511e, AbstractC0139j.f512f);
            put(AbstractC0139j.f513g, AbstractC0139j.f514h);
            put(AbstractC0139j.f515i, AbstractC0139j.f516j);
            put(AbstractC0139j.f517k, AbstractC0139j.f518l);
        }
    }

    /* JADX INFO: renamed from: B2.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends HashMap {
        c() {
            put("dictionary", "dict");
            put("phonebook", "phonebk");
            put("traditional", "trad");
            put("gb2312han", "gb2312");
        }
    }

    /* JADX INFO: renamed from: B2.j$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends HashMap {
        d() {
            put("gregorian", "gregory");
        }
    }

    /* JADX INFO: renamed from: B2.j$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends HashMap {
        e() {
            put("traditional", "traditio");
        }
    }

    /* JADX INFO: renamed from: B2.j$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f extends HashMap {
        f() {
            put("nu", new String[]{"adlm", "ahom", "arab", "arabext", "bali", "beng", "bhks", "brah", "cakm", "cham", "deva", "diak", "fullwide", "gong", "gonm", "gujr", "guru", "hanidec", "hmng", "hmnp", "java", "kali", "khmr", "knda", "lana", "lanatham", "laoo", "latn", "lepc", "limb", "mathbold", "mathdbl", "mathmono", "mathsanb", "mathsans", "mlym", "modi", "mong", "mroo", "mtei", "mymr", "mymrshan", "mymrtlng", "newa", "nkoo", "olck", "orya", "osma", "rohg", "saur", "segment", "shrd", "sind", "sinh", "sora", "sund", "takr", "talu", "tamldec", "telu", "thai", "tibt", "tirh", "vaii", "wara", "wcho"});
            put("co", new String[]{"big5han", "compat", "dict", DevicePublicKeyStringDef.DIRECT, "ducet", "emoji", "eor", "gb2312", "phonebk", "phonetic", "pinyin", "reformed", "searchjl", "stroke", "trad", "unihan", "zhuyin"});
            put("ca", new String[]{"buddhist", "chinese", "coptic", "dangi", "ethioaa", "ethiopic", "gregory", "hebrew", "indian", "islamic", "islamic-umalqura", "islamic-tbla", "islamic-civil", "islamic-rgsa", "iso8601", "japanese", "persian", "roc"});
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m564a(String str) {
        return f519m.containsKey(str) ? (String) f519m.get(str) : str;
    }

    /* JADX INFO: renamed from: b */
    public static String m565b(String str) {
        return f520n.containsKey(str) ? (String) f520n.get(str) : str;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m566c(String str, String str2, InterfaceC0131b interfaceC0131b) {
        ULocale uLocale = (ULocale) interfaceC0131b.mo531h();
        String[] availableNames = new String[0];
        if (str.equals("co")) {
            if (str2.equals("standard") || str2.equals(FirebaseAnalytics.Event.SEARCH)) {
                return false;
            }
            availableNames = Collator.getKeywordValuesForLocale("co", uLocale, false);
        } else if (str.equals("ca")) {
            availableNames = Calendar.getKeywordValuesForLocale("ca", uLocale, false);
        } else if (str.equals("nu")) {
            availableNames = NumberingSystem.getAvailableNames();
        }
        if (availableNames.length == 0) {
            return true;
        }
        return Arrays.asList(availableNames).contains(str2);
    }

    /* JADX INFO: renamed from: d */
    public static String m567d(String str) {
        return !f522p.containsKey(str) ? str : (String) f522p.get(str);
    }

    /* JADX INFO: renamed from: e */
    public static String m568e(String str) {
        Map map = f521o;
        return !map.containsKey(str) ? str : (String) map.get(str);
    }

    /* JADX INFO: renamed from: f */
    public static Object m569f(String str, Object obj) {
        if (str.equals("ca") && AbstractC0133d.m549m(obj)) {
            return m567d((String) obj);
        }
        if (str.equals("nu") && AbstractC0133d.m549m(obj)) {
            return m570g((String) obj);
        }
        if (str.equals("co") && AbstractC0133d.m549m(obj)) {
            return m568e((String) obj);
        }
        if (str.equals("kn") && AbstractC0133d.m549m(obj) && obj.equals("yes")) {
            return AbstractC0133d.m554r("true");
        }
        return ((str.equals("kn") || str.equals("kf")) && AbstractC0133d.m549m(obj) && obj.equals("no")) ? AbstractC0133d.m554r("false") : obj;
    }

    /* JADX INFO: renamed from: g */
    public static String m570g(String str) {
        return !f523q.containsKey(str) ? str : (String) f523q.get(str);
    }
}
