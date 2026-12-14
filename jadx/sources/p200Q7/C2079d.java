package p200Q7;

import android.net.Uri;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p212R7.EnumC2168b;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: Q7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2079d {

    /* JADX INFO: renamed from: a */
    private UUID f7194a;

    /* JADX INFO: renamed from: b */
    private Date f7195b;

    /* JADX INFO: renamed from: c */
    private String f7196c;

    /* JADX INFO: renamed from: d */
    private String f7197d;

    /* JADX INFO: renamed from: e */
    private JSONObject f7198e;

    /* JADX INFO: renamed from: f */
    private Uri f7199f;

    /* JADX INFO: renamed from: g */
    private Map f7200g;

    /* JADX INFO: renamed from: h */
    private Long f7201h;

    /* JADX INFO: renamed from: i */
    private EnumC2168b f7202i;

    /* JADX INFO: renamed from: j */
    private boolean f7203j;

    /* JADX INFO: renamed from: k */
    private Date f7204k;

    /* JADX INFO: renamed from: l */
    private int f7205l;

    /* JADX INFO: renamed from: m */
    private int f7206m;

    public C2079d(UUID id, Date commitTime, String runtimeVersion, String scopeKey, JSONObject manifest, Uri uri, Map map) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(commitTime, "commitTime");
        Intrinsics.checkNotNullParameter(runtimeVersion, "runtimeVersion");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        this.f7194a = id;
        this.f7195b = commitTime;
        this.f7196c = runtimeVersion;
        this.f7197d = scopeKey;
        this.f7198e = manifest;
        this.f7199f = uri;
        this.f7200g = map;
        this.f7202i = EnumC2168b.PENDING;
        this.f7204k = new Date();
    }

    /* JADX INFO: renamed from: a */
    public final String m8041a() {
        String string = new JSONObject(AbstractC7944L.m34336l(AbstractC8213r.m35247a("id", this.f7194a.toString()), AbstractC8213r.m35247a("status", this.f7202i.name()))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final Date m8042b() {
        return this.f7195b;
    }

    /* JADX INFO: renamed from: c */
    public final int m8043c() {
        return this.f7206m;
    }

    /* JADX INFO: renamed from: d */
    public final UUID m8044d() {
        return this.f7194a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8045e() {
        return this.f7203j;
    }

    /* JADX INFO: renamed from: f */
    public final Date m8046f() {
        return this.f7204k;
    }

    /* JADX INFO: renamed from: g */
    public final Long m8047g() {
        return this.f7201h;
    }

    /* JADX INFO: renamed from: h */
    public final String m8048h() {
        String string = this.f7194a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: i */
    public final JSONObject m8049i() {
        return this.f7198e;
    }

    /* JADX INFO: renamed from: j */
    public final Map m8050j() {
        return this.f7200g;
    }

    /* JADX INFO: renamed from: k */
    public final String m8051k() {
        return this.f7196c;
    }

    /* JADX INFO: renamed from: l */
    public final String m8052l() {
        return this.f7197d;
    }

    /* JADX INFO: renamed from: m */
    public final EnumC2168b m8053m() {
        return this.f7202i;
    }

    /* JADX INFO: renamed from: n */
    public final int m8054n() {
        return this.f7205l;
    }

    /* JADX INFO: renamed from: o */
    public final Uri m8055o() {
        return this.f7199f;
    }

    /* JADX INFO: renamed from: p */
    public final void m8056p(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.f7195b = date;
    }

    /* JADX INFO: renamed from: q */
    public final void m8057q(int i10) {
        this.f7206m = i10;
    }

    /* JADX INFO: renamed from: r */
    public final void m8058r(boolean z10) {
        this.f7203j = z10;
    }

    /* JADX INFO: renamed from: s */
    public final void m8059s(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.f7204k = date;
    }

    /* JADX INFO: renamed from: t */
    public final void m8060t(Long l10) {
        this.f7201h = l10;
    }

    /* JADX INFO: renamed from: u */
    public final void m8061u(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f7197d = str;
    }

    /* JADX INFO: renamed from: v */
    public final void m8062v(EnumC2168b enumC2168b) {
        Intrinsics.checkNotNullParameter(enumC2168b, "<set-?>");
        this.f7202i = enumC2168b;
    }

    /* JADX INFO: renamed from: w */
    public final void m8063w(int i10) {
        this.f7205l = i10;
    }
}
