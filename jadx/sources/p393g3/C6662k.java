package p393g3;

import com.facebook.C4322M;
import com.facebook.C4326Q;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;

/* JADX INFO: renamed from: g3.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6662k {

    /* JADX INFO: renamed from: a */
    public static final C6662k f25998a = new C6662k();

    private C6662k() {
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m29174d(String str) {
        File fileM29176f = m29176f();
        if (fileM29176f == null || str == null) {
            return false;
        }
        return new File(fileM29176f, str).delete();
    }

    /* JADX INFO: renamed from: e */
    public static final String m29175e(Throwable th) {
        if (th == null) {
            return null;
        }
        return th.getCause() == null ? th.toString() : String.valueOf(th.getCause());
    }

    /* JADX INFO: renamed from: f */
    public static final File m29176f() {
        File file = new File(C4322M.m19014m().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final String m29177g(Thread thread) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        StackTraceElement[] stackTrace = thread.getStackTrace();
        JSONArray jSONArray = new JSONArray();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            jSONArray.put(stackTraceElement.toString());
        }
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: h */
    public static final String m29178h(Throwable th) {
        Throwable th2 = null;
        if (th == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        while (th != null && th != th2) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "t.stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                jSONArray.put(stackTraceElement.toString());
            }
            th2 = th;
            th = th.getCause();
        }
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m29179i(StackTraceElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        String className = element.getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "element.className");
        if (StringsKt.m35015K(className, "com.facebook", false, 2, null)) {
            return true;
        }
        String className2 = element.getClassName();
        Intrinsics.checkNotNullExpressionValue(className2, "element.className");
        return StringsKt.m35015K(className2, "com.meta", false, 2, null);
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m29180j(Throwable th) {
        if (th == null) {
            return false;
        }
        Throwable th2 = null;
        while (th != null && th != th2) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "t.stackTrace");
            for (StackTraceElement element : stackTrace) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                if (m29179i(element)) {
                    return true;
                }
            }
            th2 = th;
            th = th.getCause();
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m29181k(Thread thread) {
        StackTraceElement[] stackTrace;
        if (thread != null && (stackTrace = thread.getStackTrace()) != null) {
            for (StackTraceElement element : stackTrace) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                if (m29179i(element)) {
                    String className = element.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className, "element.className");
                    if (!StringsKt.m35015K(className, "com.facebook.appevents.codeless", false, 2, null)) {
                        String className2 = element.getClassName();
                        Intrinsics.checkNotNullExpressionValue(className2, "element.className");
                        if (!StringsKt.m35015K(className2, "com.facebook.appevents.suggestedevents", false, 2, null)) {
                            return true;
                        }
                    }
                    String methodName = element.getMethodName();
                    Intrinsics.checkNotNullExpressionValue(methodName, "element.methodName");
                    if (StringsKt.m35015K(methodName, "onClick", false, 2, null)) {
                        continue;
                    } else {
                        String methodName2 = element.getMethodName();
                        Intrinsics.checkNotNullExpressionValue(methodName2, "element.methodName");
                        if (StringsKt.m35015K(methodName2, "onItemClick", false, 2, null)) {
                            continue;
                        } else {
                            String methodName3 = element.getMethodName();
                            Intrinsics.checkNotNullExpressionValue(methodName3, "element.methodName");
                            if (!StringsKt.m35015K(methodName3, "onTouch", false, 2, null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static final File[] m29182l() {
        File fileM29176f = m29176f();
        if (fileM29176f == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileM29176f.listFiles(new FilenameFilter() { // from class: g3.i
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return C6662k.m29183m(file, str);
            }
        });
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m29183m(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return new Regex(str).m34834d(name);
    }

    /* JADX INFO: renamed from: n */
    public static final File[] m29184n() {
        File fileM29176f = m29176f();
        if (fileM29176f == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileM29176f.listFiles(new FilenameFilter() { // from class: g3.j
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return C6662k.m29185o(file, str);
            }
        });
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m29185o(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return new Regex(str).m34834d(name);
    }

    /* JADX INFO: renamed from: p */
    public static final File[] m29186p() {
        File fileM29176f = m29176f();
        if (fileM29176f == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileM29176f.listFiles(new FilenameFilter() { // from class: g3.h
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return C6662k.m29187q(file, str);
            }
        });
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m29187q(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return new Regex(str).m34834d(name);
    }

    /* JADX INFO: renamed from: r */
    public static final JSONObject m29188r(String str, boolean z10) {
        File fileM29176f = m29176f();
        if (fileM29176f != null && str != null) {
            try {
                return new JSONObject(C6124U.m26127w0(new FileInputStream(new File(fileM29176f, str))));
            } catch (Exception unused) {
                if (z10) {
                    m29174d(str);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static final void m29189s(String str, JSONArray reports, C4326Q.b bVar) {
        Intrinsics.checkNotNullParameter(reports, "reports");
        if (reports.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, reports.toString());
            JSONObject jSONObjectM26052D = C6124U.m26052D();
            if (jSONObjectM26052D != null) {
                Iterator<String> itKeys = jSONObjectM26052D.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectM26052D.get(next));
                }
            }
            C4326Q.c cVar = C4326Q.f17270n;
            C8014J c8014j = C8014J.f30729a;
            String str2 = String.format("%s/instruments", Arrays.copyOf(new Object[]{C4322M.m19015n()}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
            cVar.m19097A(null, str2, jSONObject, bVar).m19060l();
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m29190t(String str, String str2) {
        File fileM29176f = m29176f();
        if (fileM29176f == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileM29176f, str));
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }
}
