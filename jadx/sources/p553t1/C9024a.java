package p553t1;

import android.os.Bundle;
import com.facebook.C4322M;
import java.util.HashSet;
import org.json.JSONArray;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6153w;
import p430j3.C7754a;

/* JADX INFO: renamed from: t1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9024a {

    /* JADX INFO: renamed from: b */
    private static boolean f33847b;

    /* JADX INFO: renamed from: a */
    public static final C9024a f33846a = new C9024a();

    /* JADX INFO: renamed from: c */
    private static HashSet f33848c = new HashSet();

    private C9024a() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m38670a() {
        if (C7754a.m33777c(C9024a.class)) {
            return;
        }
        try {
            if (f33847b) {
                return;
            }
            f33846a.m38671b();
            f33847b = !f33848c.isEmpty();
        } catch (Throwable th) {
            C7754a.m33776b(th, C9024a.class);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m38671b() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            if (c6153wM25914v == null) {
                return;
            }
            f33848c = m38672c(c6153wM25914v.m26338b());
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: c */
    private final HashSet m38672c(JSONArray jSONArray) {
        try {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                HashSet hashSetM26106m = C6124U.m26106m(jSONArray);
                return hashSetM26106m == null ? new HashSet() : hashSetM26106m;
            } catch (Exception unused) {
                return new HashSet();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m38673d(Bundle bundle) {
        if (C7754a.m33777c(C9024a.class)) {
            return;
        }
        try {
            if (f33847b && bundle != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : f33848c) {
                    if (bundle.containsKey(str)) {
                        bundle.remove(str);
                        jSONArray.put(str);
                    }
                }
                if (jSONArray.length() > 0) {
                    bundle.putString("_bannedParams", jSONArray.toString());
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9024a.class);
        }
    }
}
