package p335b8;

import android.os.Bundle;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.http2.Http2;
import org.json.JSONObject;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: b8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4002b {

    /* JADX INFO: renamed from: r */
    public static final a f16552r = new a(null);

    /* JADX INFO: renamed from: s */
    private static final Lazy f16553s = AbstractC8202g.m35228a(new Function0() { // from class: b8.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4002b.m18229b();
        }
    });

    /* JADX INFO: renamed from: a */
    private final boolean f16554a;

    /* JADX INFO: renamed from: b */
    private final boolean f16555b;

    /* JADX INFO: renamed from: c */
    private final boolean f16556c;

    /* JADX INFO: renamed from: d */
    private final boolean f16557d;

    /* JADX INFO: renamed from: e */
    private final boolean f16558e;

    /* JADX INFO: renamed from: f */
    private final boolean f16559f;

    /* JADX INFO: renamed from: g */
    private final int f16560g;

    /* JADX INFO: renamed from: h */
    private final JSONObject f16561h;

    /* JADX INFO: renamed from: i */
    private final JSONObject f16562i;

    /* JADX INFO: renamed from: j */
    private final C4003c f16563j;

    /* JADX INFO: renamed from: k */
    private final C4004d f16564k;

    /* JADX INFO: renamed from: l */
    private final C4004d f16565l;

    /* JADX INFO: renamed from: m */
    private final double f16566m;

    /* JADX INFO: renamed from: n */
    private final Date f16567n;

    /* JADX INFO: renamed from: o */
    private final int f16568o;

    /* JADX INFO: renamed from: p */
    private final Date f16569p;

    /* JADX INFO: renamed from: q */
    private final Date f16570q;

    /* JADX INFO: renamed from: b8.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SimpleDateFormat m18237a() {
            return (SimpleDateFormat) C4002b.f16553s.getValue();
        }

        private a() {
        }
    }

    private C4002b(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i10, JSONObject jSONObject, JSONObject jSONObject2, C4003c c4003c, C4004d c4004d, C4004d c4004d2, double d10, Date date, int i11, Date date2, Date date3) {
        this.f16554a = z10;
        this.f16555b = z11;
        this.f16556c = z12;
        this.f16557d = z13;
        this.f16558e = z14;
        this.f16559f = z15;
        this.f16560g = i10;
        this.f16561h = jSONObject;
        this.f16562i = jSONObject2;
        this.f16563j = c4003c;
        this.f16564k = c4004d;
        this.f16565l = c4004d2;
        this.f16566m = d10;
        this.f16567n = date;
        this.f16568o = i11;
        this.f16569p = date2;
        this.f16570q = date3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final SimpleDateFormat m18229b() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    /* JADX INFO: renamed from: d */
    public final C4002b m18232d(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, double d10, boolean z15, int i10, JSONObject jSONObject, JSONObject jSONObject2, C4003c c4003c, C4004d c4004d, C4004d c4004d2, Date date, Date date2, Date date3) {
        return new C4002b(z10, z11, z12, z13, z14, z15, i10, jSONObject, jSONObject2, c4003c, c4004d, c4004d2, d10, date, this.f16568o + 1, date2, date3);
    }

    /* JADX INFO: renamed from: f */
    public final Bundle m18233f() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isStartupProcedureRunning", this.f16554a);
        bundle.putBoolean("isUpdateAvailable", this.f16555b);
        bundle.putBoolean("isUpdatePending", this.f16556c);
        bundle.putBoolean("isChecking", this.f16557d);
        bundle.putBoolean("isDownloading", this.f16558e);
        bundle.putBoolean("isRestarting", this.f16559f);
        bundle.putInt("restartCount", this.f16560g);
        bundle.putInt("sequenceNumber", this.f16568o);
        bundle.putDouble("downloadProgress", this.f16566m);
        JSONObject jSONObject = this.f16561h;
        if (jSONObject != null) {
            bundle.putString("latestManifestString", jSONObject.toString());
        }
        JSONObject jSONObject2 = this.f16562i;
        if (jSONObject2 != null) {
            bundle.putString("downloadedManifestString", jSONObject2.toString());
        }
        if (this.f16563j != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("commitTime", this.f16563j.m18238a());
            Unit unit = Unit.f30640a;
            bundle.putBundle("rollback", bundle2);
        }
        if (this.f16564k != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("message", this.f16564k.m18241b());
            bundle.putBundle("checkError", bundle3);
        }
        if (this.f16565l != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putString("message", this.f16565l.m18241b());
            bundle.putBundle("downloadError", bundle4);
        }
        if (this.f16567n != null) {
            bundle.putString("lastCheckForUpdateTimeString", f16552r.m18237a().format(this.f16567n));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: g */
    public final double m18234g() {
        return this.f16566m;
    }

    /* JADX INFO: renamed from: h */
    public final Map m18235h() {
        Map mapM = AbstractC7944L.m34337m(AbstractC8213r.m35247a("isStartupProcedureRunning", Boolean.valueOf(this.f16554a)), AbstractC8213r.m35247a("isUpdateAvailable", Boolean.valueOf(this.f16555b)), AbstractC8213r.m35247a("isUpdatePending", Boolean.valueOf(this.f16556c)), AbstractC8213r.m35247a("isChecking", Boolean.valueOf(this.f16557d)), AbstractC8213r.m35247a("isDownloading", Boolean.valueOf(this.f16558e)), AbstractC8213r.m35247a("isRestarting", Boolean.valueOf(this.f16559f)), AbstractC8213r.m35247a("restartCount", Integer.valueOf(this.f16560g)), AbstractC8213r.m35247a("downloadProgress", Double.valueOf(this.f16566m)), AbstractC8213r.m35247a("sequenceNumber", Integer.valueOf(this.f16568o)));
        JSONObject jSONObject = this.f16561h;
        if (jSONObject != null) {
            mapM.put("latestManifest", jSONObject);
        }
        JSONObject jSONObject2 = this.f16562i;
        if (jSONObject2 != null) {
            mapM.put("downloadedManifest", jSONObject2);
        }
        C4003c c4003c = this.f16563j;
        if (c4003c != null) {
            mapM.put("rollback", c4003c.m18239b());
        }
        C4004d c4004d = this.f16564k;
        if (c4004d != null) {
            mapM.put("checkError", c4004d.m18240a());
        }
        C4004d c4004d2 = this.f16565l;
        if (c4004d2 != null) {
            mapM.put("downloadError", c4004d2.m18240a());
        }
        Date date = this.f16567n;
        if (date != null) {
            mapM.put("lastCheckForUpdateTime", date);
        }
        Date date2 = this.f16569p;
        if (date2 != null) {
            mapM.put("downloadStartTime", Long.valueOf(date2.getTime()));
        }
        Date date3 = this.f16570q;
        if (date3 != null) {
            mapM.put("downloadFinishTime", Long.valueOf(date3.getTime()));
        }
        return mapM;
    }

    /* JADX INFO: renamed from: i */
    public final C4002b m18236i() {
        return new C4002b(false, false, false, false, false, false, this.f16560g + 1, null, null, null, null, null, 0.0d, null, this.f16568o + 1, null, null, 114623, null);
    }

    /* synthetic */ C4002b(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i10, JSONObject jSONObject, JSONObject jSONObject2, C4003c c4003c, C4004d c4004d, C4004d c4004d2, double d10, Date date, int i11, Date date2, Date date3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? false : z10, (i12 & 2) != 0 ? false : z11, (i12 & 4) != 0 ? false : z12, (i12 & 8) != 0 ? false : z13, (i12 & 16) != 0 ? false : z14, (i12 & 32) != 0 ? false : z15, (i12 & 64) != 0 ? 0 : i10, (i12 & 128) != 0 ? null : jSONObject, (i12 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : jSONObject2, (i12 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : c4003c, (i12 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : c4004d, (i12 & 2048) != 0 ? null : c4004d2, (i12 & 4096) != 0 ? 0.0d : d10, (i12 & 8192) != 0 ? null : date, i11, (32768 & i12) != 0 ? null : date2, (i12 & 65536) != 0 ? null : date3);
    }

    public /* synthetic */ C4002b(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i10, JSONObject jSONObject, JSONObject jSONObject2, C4003c c4003c, C4004d c4004d, C4004d c4004d2, double d10, Date date, Date date2, Date date3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? false : z12, (i11 & 8) != 0 ? false : z13, (i11 & 16) != 0 ? false : z14, (i11 & 32) != 0 ? false : z15, (i11 & 64) == 0 ? i10 : 0, (i11 & 128) != 0 ? null : jSONObject, (i11 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : jSONObject2, (i11 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : c4003c, (i11 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : c4004d, (i11 & 2048) != 0 ? null : c4004d2, (i11 & 4096) != 0 ? 0.0d : d10, (i11 & 8192) != 0 ? null : date, (i11 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : date2, (i11 & 32768) != 0 ? null : date3);
    }

    public C4002b(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i10, JSONObject jSONObject, JSONObject jSONObject2, C4003c c4003c, C4004d c4004d, C4004d c4004d2, double d10, Date date, Date date2, Date date3) {
        this(z10, z11, z12, z13, z14, z15, i10, jSONObject, jSONObject2, c4003c, c4004d, c4004d2, d10, date, 0, date2, date3);
    }
}
