package p258V5;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: V5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2658c {

    /* JADX INFO: renamed from: s */
    private static final SimpleDateFormat[] f9389s;

    /* JADX INFO: renamed from: a */
    private String f9390a;

    /* JADX INFO: renamed from: b */
    private String f9391b;

    /* JADX INFO: renamed from: c */
    private long f9392c;

    /* JADX INFO: renamed from: d */
    private Date f9393d;

    /* JADX INFO: renamed from: e */
    private Date f9394e;

    /* JADX INFO: renamed from: f */
    private Date f9395f;

    /* JADX INFO: renamed from: g */
    private Date f9396g;

    /* JADX INFO: renamed from: h */
    private String f9397h;

    /* JADX INFO: renamed from: i */
    private boolean f9398i;

    /* JADX INFO: renamed from: j */
    private String f9399j;

    /* JADX INFO: renamed from: k */
    private String f9400k;

    /* JADX INFO: renamed from: l */
    private String f9401l;

    /* JADX INFO: renamed from: m */
    private String f9402m;

    /* JADX INFO: renamed from: n */
    private String f9403n;

    /* JADX INFO: renamed from: o */
    private int f9404o;

    /* JADX INFO: renamed from: p */
    private String f9405p;

    /* JADX INFO: renamed from: q */
    private Date f9406q;

    /* JADX INFO: renamed from: r */
    private int f9407r;

    static {
        Locale locale = Locale.US;
        f9389s = new SimpleDateFormat[]{new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", locale), new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", locale)};
    }

    public C2658c(JSONObject jSONObject) {
        this.f9390a = jSONObject.optString("id");
        this.f9391b = jSONObject.optString("containerId");
        this.f9392c = jSONObject.optLong("templateId");
        this.f9393d = m10278s(jSONObject.optString("createdAt"));
        this.f9394e = m10278s(jSONObject.optString("updatedAt"));
        this.f9395f = m10279t(jSONObject.optString("readAt"));
        this.f9396g = m10279t(jSONObject.optString("expiryDate"));
        this.f9397h = jSONObject.optString("customerId");
        this.f9398i = jSONObject.optBoolean("isVisitor");
        this.f9399j = jSONObject.optString("title");
        this.f9400k = jSONObject.optString(FirebaseAnalytics.Param.CONTENT);
        this.f9401l = jSONObject.optString("media");
        this.f9402m = jSONObject.optString(ImagesContract.URL);
        this.f9404o = jSONObject.optInt("campaignKind");
        this.f9403n = jSONObject.optString("payload");
        this.f9405p = jSONObject.optString("engagementId");
        this.f9406q = m10278s(jSONObject.optString("executionDateTime"));
        this.f9407r = jSONObject.optInt("messageLayoutType");
    }

    /* JADX INFO: renamed from: s */
    private static Date m10278s(String str) {
        if (str == null || str.isEmpty() || str.equals("null")) {
            return new Date(0L);
        }
        String strM10280u = m10280u(str);
        for (SimpleDateFormat simpleDateFormat : f9389s) {
            try {
                return simpleDateFormat.parse(strM10280u);
            } catch (ParseException unused) {
            }
        }
        return new Date(0L);
    }

    /* JADX INFO: renamed from: t */
    private static Date m10279t(String str) {
        if (str != null && !str.isEmpty() && !str.equals("null")) {
            String strM10280u = m10280u(str);
            for (SimpleDateFormat simpleDateFormat : f9389s) {
                try {
                    return simpleDateFormat.parse(strM10280u);
                } catch (ParseException unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    private static String m10280u(String str) {
        return str.replaceFirst("(\\.\\d{3})\\d+(Z|[+-]\\d{2}:\\d{2})", "$1$2");
    }

    /* JADX INFO: renamed from: a */
    public int m10281a() {
        return this.f9404o;
    }

    /* JADX INFO: renamed from: b */
    public String m10282b() {
        return this.f9391b;
    }

    /* JADX INFO: renamed from: c */
    public String m10283c() {
        return this.f9400k;
    }

    /* JADX INFO: renamed from: d */
    public Date m10284d() {
        return this.f9393d;
    }

    /* JADX INFO: renamed from: e */
    public String m10285e() {
        return this.f9397h;
    }

    /* JADX INFO: renamed from: f */
    public String m10286f() {
        return this.f9405p;
    }

    /* JADX INFO: renamed from: g */
    public Date m10287g() {
        return this.f9406q;
    }

    /* JADX INFO: renamed from: h */
    public Date m10288h() {
        return this.f9396g;
    }

    /* JADX INFO: renamed from: i */
    public String m10289i() {
        return this.f9390a;
    }

    /* JADX INFO: renamed from: j */
    public String m10290j() {
        return this.f9401l;
    }

    /* JADX INFO: renamed from: k */
    public int m10291k() {
        return this.f9407r;
    }

    /* JADX INFO: renamed from: l */
    public String m10292l() {
        return this.f9403n;
    }

    /* JADX INFO: renamed from: m */
    public Date m10293m() {
        return this.f9395f;
    }

    /* JADX INFO: renamed from: n */
    public long m10294n() {
        return this.f9392c;
    }

    /* JADX INFO: renamed from: o */
    public String m10295o() {
        return this.f9399j;
    }

    /* JADX INFO: renamed from: p */
    public Date m10296p() {
        return this.f9394e;
    }

    /* JADX INFO: renamed from: q */
    public String m10297q() {
        return this.f9402m;
    }

    /* JADX INFO: renamed from: r */
    public boolean m10298r() {
        return this.f9398i;
    }
}
