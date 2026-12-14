package p428j1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p430j3.C7754a;

/* JADX INFO: renamed from: j1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7746d {

    /* JADX INFO: renamed from: d */
    public static final a f30039d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final Set f30040e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a */
    private final String f30041a;

    /* JADX INFO: renamed from: b */
    private final String f30042b;

    /* JADX INFO: renamed from: c */
    private final List f30043c;

    /* JADX INFO: renamed from: j1.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final void m33733a(JSONObject jSONObject) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(key);
                if (jSONObjectOptJSONObject != null) {
                    String k10 = jSONObjectOptJSONObject.optString("k");
                    String v10 = jSONObjectOptJSONObject.optString("v");
                    Intrinsics.checkNotNullExpressionValue(k10, "k");
                    if (k10.length() != 0) {
                        Set setM33729a = C7746d.m33729a();
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        List listSplit$default = StringsKt.split$default(k10, new String[]{","}, false, 0, 6, null);
                        Intrinsics.checkNotNullExpressionValue(v10, "v");
                        setM33729a.add(new C7746d(key, listSplit$default, v10, null));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final Set m33734b() {
            HashSet hashSet = new HashSet();
            Iterator it = C7746d.m33729a().iterator();
            while (it.hasNext()) {
                hashSet.add(((C7746d) it.next()).m33731c());
            }
            return hashSet;
        }

        /* JADX INFO: renamed from: c */
        public final Set m33735c() {
            return new HashSet(C7746d.m33729a());
        }

        /* JADX INFO: renamed from: d */
        public final void m33736d(String rulesFromServer) {
            Intrinsics.checkNotNullParameter(rulesFromServer, "rulesFromServer");
            try {
                C7746d.m33729a().clear();
                m33733a(new JSONObject(rulesFromServer));
            } catch (JSONException unused) {
            }
        }

        private a() {
        }
    }

    public /* synthetic */ C7746d(String str, List list, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2);
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ Set m33729a() {
        if (C7754a.m33777c(C7746d.class)) {
            return null;
        }
        try {
            return f30040e;
        } catch (Throwable th) {
            C7754a.m33776b(th, C7746d.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final List m33730b() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return new ArrayList(this.f30043c);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m33731c() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return this.f30041a;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m33732d() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return this.f30042b;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    private C7746d(String str, List list, String str2) {
        this.f30041a = str;
        this.f30042b = str2;
        this.f30043c = list;
    }
}
