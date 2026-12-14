package p200Q7;

import android.net.Uri;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p212R7.EnumC2167a;

/* JADX INFO: renamed from: Q7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2076a {

    /* JADX INFO: renamed from: a */
    private String f7168a;

    /* JADX INFO: renamed from: b */
    private String f7169b;

    /* JADX INFO: renamed from: c */
    private long f7170c;

    /* JADX INFO: renamed from: d */
    private Uri f7171d;

    /* JADX INFO: renamed from: e */
    private JSONObject f7172e;

    /* JADX INFO: renamed from: f */
    private JSONObject f7173f;

    /* JADX INFO: renamed from: g */
    private JSONObject f7174g;

    /* JADX INFO: renamed from: h */
    private Date f7175h;

    /* JADX INFO: renamed from: i */
    private String f7176i;

    /* JADX INFO: renamed from: j */
    private byte[] f7177j;

    /* JADX INFO: renamed from: k */
    private EnumC2167a f7178k = EnumC2167a.SHA256;

    /* JADX INFO: renamed from: l */
    private String f7179l;

    /* JADX INFO: renamed from: m */
    private boolean f7180m;

    /* JADX INFO: renamed from: n */
    private boolean f7181n;

    /* JADX INFO: renamed from: o */
    private String f7182o;

    /* JADX INFO: renamed from: p */
    private String f7183p;

    /* JADX INFO: renamed from: q */
    private String f7184q;

    /* JADX INFO: renamed from: r */
    private Float f7185r;

    /* JADX INFO: renamed from: s */
    private Float[] f7186s;

    public C2076a(String str, String str2) {
        this.f7168a = str;
        this.f7169b = str2;
    }

    /* JADX INFO: renamed from: A */
    public final void m7996A(JSONObject jSONObject) {
        this.f7172e = jSONObject;
    }

    /* JADX INFO: renamed from: B */
    public final void m7997B(long j10) {
        this.f7170c = j10;
    }

    /* JADX INFO: renamed from: C */
    public final void m7998C(boolean z10) {
        this.f7181n = z10;
    }

    /* JADX INFO: renamed from: D */
    public final void m7999D(boolean z10) {
        this.f7180m = z10;
    }

    /* JADX INFO: renamed from: E */
    public final void m8000E(JSONObject jSONObject) {
        this.f7174g = jSONObject;
    }

    /* JADX INFO: renamed from: F */
    public final void m8001F(String str) {
        this.f7176i = str;
    }

    /* JADX INFO: renamed from: G */
    public final void m8002G(String str) {
        this.f7183p = str;
    }

    /* JADX INFO: renamed from: H */
    public final void m8003H(String str) {
        this.f7184q = str;
    }

    /* JADX INFO: renamed from: I */
    public final void m8004I(Float f10) {
        this.f7185r = f10;
    }

    /* JADX INFO: renamed from: J */
    public final void m8005J(Float[] fArr) {
        this.f7186s = fArr;
    }

    /* JADX INFO: renamed from: K */
    public final void m8006K(Uri uri) {
        this.f7171d = uri;
    }

    /* JADX INFO: renamed from: a */
    public final Date m8007a() {
        return this.f7175h;
    }

    /* JADX INFO: renamed from: b */
    public final String m8008b() {
        return this.f7182o;
    }

    /* JADX INFO: renamed from: c */
    public final String m8009c() {
        return this.f7179l;
    }

    /* JADX INFO: renamed from: d */
    public final JSONObject m8010d() {
        return this.f7173f;
    }

    /* JADX INFO: renamed from: e */
    public final String m8011e() {
        String str = this.f7169b;
        if (str == null) {
            return "";
        }
        if (StringsKt.m35015K(str, ".", false, 2, null)) {
            return str;
        }
        return "." + str;
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m8012f() {
        return this.f7177j;
    }

    /* JADX INFO: renamed from: g */
    public final EnumC2167a m8013g() {
        return this.f7178k;
    }

    /* JADX INFO: renamed from: h */
    public final JSONObject m8014h() {
        return this.f7172e;
    }

    /* JADX INFO: renamed from: i */
    public final long m8015i() {
        return this.f7170c;
    }

    /* JADX INFO: renamed from: j */
    public final String m8016j() {
        return this.f7168a;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m8017k() {
        return this.f7180m;
    }

    /* JADX INFO: renamed from: l */
    public final JSONObject m8018l() {
        return this.f7174g;
    }

    /* JADX INFO: renamed from: m */
    public final String m8019m() {
        return this.f7176i;
    }

    /* JADX INFO: renamed from: n */
    public final String m8020n() {
        return this.f7183p;
    }

    /* JADX INFO: renamed from: o */
    public final String m8021o() {
        return this.f7184q;
    }

    /* JADX INFO: renamed from: p */
    public final Float m8022p() {
        return this.f7185r;
    }

    /* JADX INFO: renamed from: q */
    public final Float[] m8023q() {
        return this.f7186s;
    }

    /* JADX INFO: renamed from: r */
    public final String m8024r() {
        return this.f7169b;
    }

    /* JADX INFO: renamed from: s */
    public final Uri m8025s() {
        return this.f7171d;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m8026t() {
        return this.f7181n;
    }

    /* JADX INFO: renamed from: u */
    public final void m8027u(Date date) {
        this.f7175h = date;
    }

    /* JADX INFO: renamed from: v */
    public final void m8028v(String str) {
        this.f7182o = str;
    }

    /* JADX INFO: renamed from: w */
    public final void m8029w(String str) {
        this.f7179l = str;
    }

    /* JADX INFO: renamed from: x */
    public final void m8030x(JSONObject jSONObject) {
        this.f7173f = jSONObject;
    }

    /* JADX INFO: renamed from: y */
    public final void m8031y(byte[] bArr) {
        this.f7177j = bArr;
    }

    /* JADX INFO: renamed from: z */
    public final void m8032z(EnumC2167a enumC2167a) {
        Intrinsics.checkNotNullParameter(enumC2167a, "<set-?>");
        this.f7178k = enumC2167a;
    }
}
