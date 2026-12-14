package p443k3;

import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p393g3.C6662k;

/* JADX INFO: renamed from: k3.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7843e {

    /* JADX INFO: renamed from: a */
    public static final C7843e f30395a = new C7843e();

    private C7843e() {
    }

    /* JADX INFO: renamed from: d */
    public static final void m34057d() {
        if (C4322M.m19018q()) {
            m34061h();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final File[] m34058e() {
        File fileM29176f = C6662k.m29176f();
        if (fileM29176f == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileM29176f.listFiles(new FilenameFilter() { // from class: k3.d
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return C7843e.m34059f(file, str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "reportDir.listFiles { _,…OR_REPORT_PREFIX)))\n    }");
        return fileArrListFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m34059f(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return new Regex(str).m34834d(name);
    }

    /* JADX INFO: renamed from: g */
    public static final void m34060g(String str) {
        try {
            new C7839a(str).m34053e();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m34061h() {
        if (C6124U.m26085b0()) {
            return;
        }
        File[] fileArrM34058e = m34058e();
        final ArrayList arrayList = new ArrayList();
        for (File file : fileArrM34058e) {
            C7839a c7839a = new C7839a(file);
            if (c7839a.m34052d()) {
                arrayList.add(c7839a);
            }
        }
        CollectionsKt.m34542B(arrayList, new Comparator() { // from class: k3.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C7843e.m34062i((C7839a) obj, (C7839a) obj2);
            }
        });
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < arrayList.size() && i10 < 1000; i10++) {
            jSONArray.put(arrayList.get(i10));
        }
        C6662k.m29189s("error_reports", jSONArray, new C4326Q.b() { // from class: k3.c
            @Override // com.facebook.C4326Q.b
            /* JADX INFO: renamed from: a */
            public final void mo19030a(C4331W c4331w) {
                C7843e.m34063j(arrayList, c4331w);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final int m34062i(C7839a c7839a, C7839a o10) {
        Intrinsics.checkNotNullExpressionValue(o10, "o2");
        return c7839a.m34050b(o10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m34063j(ArrayList validReports, C4331W response) {
        JSONObject jSONObjectM19160d;
        Intrinsics.checkNotNullParameter(validReports, "$validReports");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (response.m19158b() == null && (jSONObjectM19160d = response.m19160d()) != null && jSONObjectM19160d.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                Iterator it = validReports.iterator();
                while (it.hasNext()) {
                    ((C7839a) it.next()).m34049a();
                }
            }
        } catch (JSONException unused) {
        }
    }
}
