package p393g3;

import android.os.Build;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;

/* JADX INFO: renamed from: g3.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6654c {

    /* JADX INFO: renamed from: h */
    public static final b f25979h = new b(null);

    /* JADX INFO: renamed from: a */
    private String f25980a;

    /* JADX INFO: renamed from: b */
    private c f25981b;

    /* JADX INFO: renamed from: c */
    private JSONArray f25982c;

    /* JADX INFO: renamed from: d */
    private String f25983d;

    /* JADX INFO: renamed from: e */
    private String f25984e;

    /* JADX INFO: renamed from: f */
    private String f25985f;

    /* JADX INFO: renamed from: g */
    private Long f25986g;

    /* JADX INFO: renamed from: g3.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f25987a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public static final C6654c m29156a(String str, String str2) {
            return new C6654c(str, str2, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: renamed from: b */
        public static final C6654c m29157b(Throwable th, c t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            return new C6654c(th, t10, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: renamed from: c */
        public static final C6654c m29158c(JSONArray features) {
            Intrinsics.checkNotNullParameter(features, "features");
            return new C6654c(features, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: renamed from: d */
        public static final C6654c m29159d(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return new C6654c(file, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: renamed from: g3.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final c m29161b(String str) {
            if (StringsKt.m35015K(str, "crash_log_", false, 2, null)) {
                return c.CrashReport;
            }
            if (StringsKt.m35015K(str, "shield_log_", false, 2, null)) {
                return c.CrashShield;
            }
            if (StringsKt.m35015K(str, "thread_check_log_", false, 2, null)) {
                return c.ThreadCheck;
            }
            if (StringsKt.m35015K(str, "analysis_log_", false, 2, null)) {
                return c.Analysis;
            }
            return StringsKt.m35015K(str, "anr_log_", false, 2, null) ? c.AnrReport : c.Unknown;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: g3.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        Unknown,
        Analysis,
        AnrReport,
        CrashReport,
        CrashShield,
        ThreadCheck;

        /* JADX INFO: renamed from: g3.c$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f25995a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.Analysis.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.AnrReport.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.CrashReport.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[c.CrashShield.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[c.ThreadCheck.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f25995a = iArr;
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m29163b() {
            int i10 = a.f25995a[ordinal()];
            if (i10 == 1) {
                return "analysis_log_";
            }
            if (i10 == 2) {
                return "anr_log_";
            }
            if (i10 == 3) {
                return "crash_log_";
            }
            if (i10 != 4) {
                return i10 != 5 ? "Unknown" : "thread_check_log_";
            }
            return "shield_log_";
        }

        @Override // java.lang.Enum
        public String toString() {
            int i10 = a.f25995a[ordinal()];
            if (i10 == 1) {
                return "Analysis";
            }
            if (i10 == 2) {
                return "AnrReport";
            }
            if (i10 == 3) {
                return "CrashReport";
            }
            if (i10 != 4) {
                return i10 != 5 ? "Unknown" : "ThreadCheck";
            }
            return "CrashShield";
        }
    }

    /* JADX INFO: renamed from: g3.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25996a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.Analysis.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.AnrReport.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.CrashReport.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.CrashShield.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.ThreadCheck.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f25996a = iArr;
        }
    }

    public /* synthetic */ C6654c(File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(file);
    }

    /* JADX INFO: renamed from: c */
    private final JSONObject m29149c() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = this.f25982c;
            if (jSONArray != null) {
                jSONObject.put("feature_names", jSONArray);
            }
            Long l10 = this.f25986g;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private final JSONObject m29150d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_model", Build.MODEL);
            String str = this.f25983d;
            if (str != null) {
                jSONObject.put("app_version", str);
            }
            Long l10 = this.f25986g;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            String str2 = this.f25984e;
            if (str2 != null) {
                jSONObject.put("reason", str2);
            }
            String str3 = this.f25985f;
            if (str3 != null) {
                jSONObject.put("callstack", str3);
            }
            c cVar = this.f25981b;
            if (cVar != null) {
                jSONObject.put("type", cVar);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private final JSONObject m29151e() {
        c cVar = this.f25981b;
        int i10 = cVar == null ? -1 : d.f25996a[cVar.ordinal()];
        if (i10 == 1) {
            return m29149c();
        }
        if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
            return m29150d();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m29152a() {
        C6662k.m29174d(this.f25980a);
    }

    /* JADX INFO: renamed from: b */
    public final int m29153b(C6654c data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Long l10 = this.f25986g;
        if (l10 == null) {
            return -1;
        }
        long jLongValue = l10.longValue();
        Long l11 = data.f25986g;
        if (l11 != null) {
            return Intrinsics.m34622g(l11.longValue(), jLongValue);
        }
        return 1;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m29154f() {
        c cVar = this.f25981b;
        int i10 = cVar == null ? -1 : d.f25996a[cVar.ordinal()];
        if (i10 == 1) {
            return (this.f25982c == null || this.f25986g == null) ? false : true;
        }
        if (i10 != 2) {
            return ((i10 != 3 && i10 != 4 && i10 != 5) || this.f25985f == null || this.f25986g == null) ? false : true;
        }
        return (this.f25985f == null || this.f25984e == null || this.f25986g == null) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public final void m29155g() {
        if (m29154f()) {
            C6662k.m29190t(this.f25980a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectM29151e = m29151e();
        if (jSONObjectM29151e == null) {
            String string = new JSONObject().toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONObject().toString()");
            return string;
        }
        String string2 = jSONObjectM29151e.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "params.toString()");
        return string2;
    }

    public /* synthetic */ C6654c(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public /* synthetic */ C6654c(Throwable th, c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, cVar);
    }

    public /* synthetic */ C6654c(JSONArray jSONArray, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONArray);
    }

    private C6654c(JSONArray jSONArray) {
        this.f25981b = c.Analysis;
        this.f25986g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.f25982c = jSONArray;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("analysis_log_");
        stringBuffer.append(String.valueOf(this.f25986g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer()\n         …)\n            .toString()");
        this.f25980a = string;
    }

    private C6654c(Throwable th, c cVar) {
        this.f25981b = cVar;
        this.f25983d = C6124U.m26126w();
        this.f25984e = C6662k.m29175e(th);
        this.f25985f = C6662k.m29178h(th);
        this.f25986g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cVar.m29163b());
        stringBuffer.append(String.valueOf(this.f25986g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer().append(t.…ppend(\".json\").toString()");
        this.f25980a = string;
    }

    private C6654c(String str, String str2) {
        this.f25981b = c.AnrReport;
        this.f25983d = C6124U.m26126w();
        this.f25984e = str;
        this.f25985f = str2;
        this.f25986g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("anr_log_");
        stringBuffer.append(String.valueOf(this.f25986g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer()\n         …)\n            .toString()");
        this.f25980a = string;
    }

    private C6654c(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        this.f25980a = name;
        this.f25981b = f25979h.m29161b(name);
        JSONObject jSONObjectM29188r = C6662k.m29188r(this.f25980a, true);
        if (jSONObjectM29188r != null) {
            this.f25986g = Long.valueOf(jSONObjectM29188r.optLong("timestamp", 0L));
            this.f25983d = jSONObjectM29188r.optString("app_version", null);
            this.f25984e = jSONObjectM29188r.optString("reason", null);
            this.f25985f = jSONObjectM29188r.optString("callstack", null);
            this.f25982c = jSONObjectM29188r.optJSONArray("feature_names");
        }
    }
}
