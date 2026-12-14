package p415i1;

import android.content.Context;
import android.os.Bundle;
import com.facebook.C4326Q;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6132b;
import p366e3.C6149s;
import p430j3.C7754a;
import p478n1.C8320a;
import p566u1.C9106i;

/* JADX INFO: renamed from: i1.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6802V {

    /* JADX INFO: renamed from: f */
    public static final a f26999f = new a(null);

    /* JADX INFO: renamed from: g */
    private static final String f27000g = C6802V.class.getSimpleName();

    /* JADX INFO: renamed from: h */
    private static final int f27001h = 1000;

    /* JADX INFO: renamed from: a */
    private final C6132b f27002a;

    /* JADX INFO: renamed from: b */
    private final String f27003b;

    /* JADX INFO: renamed from: c */
    private List f27004c;

    /* JADX INFO: renamed from: d */
    private final List f27005d;

    /* JADX INFO: renamed from: e */
    private int f27006e;

    /* JADX INFO: renamed from: i1.V$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C6802V(C6132b attributionIdentifiers, String anonymousAppDeviceGUID) {
        Intrinsics.checkNotNullParameter(attributionIdentifiers, "attributionIdentifiers");
        Intrinsics.checkNotNullParameter(anonymousAppDeviceGUID, "anonymousAppDeviceGUID");
        this.f27002a = attributionIdentifiers;
        this.f27003b = anonymousAppDeviceGUID;
        this.f27004c = new ArrayList();
        this.f27005d = new ArrayList();
    }

    /* JADX INFO: renamed from: f */
    private final void m29747f(C4326Q c4326q, Context context, int i10, JSONArray jSONArray, JSONArray jSONArray2, boolean z10) {
        JSONObject jSONObject;
        try {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                jSONObject = C9106i.m39162a(C9106i.a.CUSTOM_APP_EVENTS, this.f27002a, this.f27003b, z10, context);
                if (this.f27006e > 0) {
                    jSONObject.put("num_skipped_events", i10);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            c4326q.m19053G(jSONObject);
            Bundle bundleM19066u = c4326q.m19066u();
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "events.toString()");
            bundleM19066u.putString("custom_events", string);
            if (C6149s.m26313g(C6149s.b.IapLoggingLib5To7)) {
                bundleM19066u.putString("operational_parameters", jSONArray2.toString());
            }
            c4326q.m19057K(string);
            c4326q.m19056J(bundleM19066u);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m29748a(C6810e event) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.f27004c.size() + this.f27005d.size() >= f27001h) {
                this.f27006e++;
            } else {
                this.f27004c.add(event);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m29749b(boolean z10) {
        if (C7754a.m33777c(this)) {
            return;
        }
        if (z10) {
            try {
                this.f27004c.addAll(this.f27005d);
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return;
            }
        }
        this.f27005d.clear();
        this.f27006e = 0;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized int m29750c() {
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            return this.f27004c.size();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized List m29751d() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            List list = this.f27004c;
            this.f27004c = new ArrayList();
            return list;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m29752e(C4326Q request, Context applicationContext, boolean z10, boolean z11) {
        Throwable th;
        Throwable th2;
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            try {
                synchronized (this) {
                    try {
                        int i10 = this.f27006e;
                        C8320a.m35825d(this.f27004c);
                        this.f27005d.addAll(this.f27004c);
                        this.f27004c.clear();
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        for (C6810e c6810e : this.f27005d) {
                            try {
                                if (z10 || !c6810e.m29788h()) {
                                    jSONArray.put(c6810e.m29785e());
                                    jSONArray2.put(c6810e.m29787g());
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                            }
                        }
                        if (jSONArray.length() != 0) {
                            Unit unit = Unit.f30640a;
                            m29747f(request, applicationContext, i10, jSONArray, jSONArray2, z11);
                            return jSONArray.length();
                        }
                        try {
                            return 0;
                        } catch (Throwable th4) {
                            th = th4;
                            C7754a.m33776b(th, this);
                            return 0;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                    throw th2;
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
                C7754a.m33776b(th, this);
                return 0;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
