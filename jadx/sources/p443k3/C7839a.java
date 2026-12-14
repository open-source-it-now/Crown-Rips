package p443k3;

import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p393g3.C6662k;

/* JADX INFO: renamed from: k3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7839a {

    /* JADX INFO: renamed from: d */
    public static final a f30390d = new a(null);

    /* JADX INFO: renamed from: a */
    private String f30391a;

    /* JADX INFO: renamed from: b */
    private String f30392b;

    /* JADX INFO: renamed from: c */
    private Long f30393c;

    /* JADX INFO: renamed from: k3.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C7839a(String str) {
        this.f30393c = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.f30392b = str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("error_log_");
        Long l10 = this.f30393c;
        Intrinsics.m34620e(l10, "null cannot be cast to non-null type kotlin.Long");
        stringBuffer.append(l10.longValue());
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer()\n         …)\n            .toString()");
        this.f30391a = string;
    }

    /* JADX INFO: renamed from: a */
    public final void m34049a() {
        C6662k.m29174d(this.f30391a);
    }

    /* JADX INFO: renamed from: b */
    public final int m34050b(C7839a data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Long l10 = this.f30393c;
        if (l10 == null) {
            return -1;
        }
        long jLongValue = l10.longValue();
        Long l11 = data.f30393c;
        if (l11 != null) {
            return Intrinsics.m34622g(l11.longValue(), jLongValue);
        }
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m34051c() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l10 = this.f30393c;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            jSONObject.put("error_message", this.f30392b);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m34052d() {
        return (this.f30392b == null || this.f30393c == null) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public final void m34053e() {
        if (m34052d()) {
            C6662k.m29190t(this.f30391a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectM34051c = m34051c();
        if (jSONObjectM34051c == null) {
            return super.toString();
        }
        String string = jSONObjectM34051c.toString();
        Intrinsics.checkNotNullExpressionValue(string, "params.toString()");
        return string;
    }

    public C7839a(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        this.f30391a = name;
        JSONObject jSONObjectM29188r = C6662k.m29188r(name, true);
        if (jSONObjectM29188r != null) {
            this.f30393c = Long.valueOf(jSONObjectM29188r.optLong("timestamp", 0L));
            this.f30392b = jSONObjectM29188r.optString("error_message", null);
        }
    }
}
