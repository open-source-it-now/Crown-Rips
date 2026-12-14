package p555t3;

import android.net.Uri;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: t3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9036b extends RuntimeException {

    /* JADX INFO: renamed from: b */
    public static final a f33891b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final String f33892c = "\n\nTry the following to fix the issue:\n\\u2022 Ensure that Metro is running\n\\u2022 Ensure that your device/emulator is connected to your machine and has USB debugging enabled - run 'adb devices' to see a list of connected devices\n\\u2022 Ensure Airplane Mode is disabled\n\\u2022 If you're on a physical device connected to the same machine, run 'adb reverse tcp:<PORT> tcp:<PORT> to forward requests from your device\n\\u2022 If your device is on the same Wi-Fi network, set 'Debug server host & port for device' in 'Dev settings' to your machine's IP address and the port of the local dev server - e.g. 10.0.1.1:<PORT>\n\n";

    /* JADX INFO: renamed from: a */
    private final String f33893a;

    /* JADX INFO: renamed from: t3.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        private final String m38740d(String str) {
            List listM;
            List listM34837g = new Regex("/").m34837g(str, 0);
            if (listM34837g.isEmpty()) {
                listM = CollectionsKt.m34527m();
            } else {
                ListIterator listIterator = listM34837g.listIterator(listM34837g.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listM = CollectionsKt.m34255M0(listM34837g, listIterator.nextIndex() + 1);
                    }
                }
                listM = CollectionsKt.m34527m();
            }
            return (String) AbstractC7967j.m34499o0((String[]) listM.toArray(new String[0]));
        }

        /* JADX INFO: renamed from: a */
        public final C9036b m38741a(String url, String reason, String extra, Throwable th) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(extra, "extra");
            return new C9036b(reason + StringsKt.m35009E(C9036b.f33892c, "<PORT>", String.valueOf(Uri.parse(url).getPort()), false, 4, null) + extra, th);
        }

        /* JADX INFO: renamed from: b */
        public final C9036b m38742b(String url, String reason, Throwable th) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return m38741a(url, reason, "", th);
        }

        /* JADX INFO: renamed from: c */
        public final C9036b m38743c(String str, String str2) {
            if (str2 != null && str2.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("filename");
                    String string2 = jSONObject.getString("message");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    Intrinsics.m34619d(string);
                    return new C9036b(string2, m38740d(string), jSONObject.getInt("lineNumber"), jSONObject.getInt("column"), null);
                } catch (JSONException e10) {
                    AbstractC1026a.m3945G("ReactNative", "Could not parse DebugServerException from: " + str2, e10);
                }
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ C9036b(String str, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i10, i11);
    }

    private C9036b(String str, String str2, int i10, int i11) {
        super(str + "\n  at " + str2 + ":" + i10 + ":" + i11);
        this.f33893a = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9036b(String description) {
        super(description);
        Intrinsics.checkNotNullParameter(description, "description");
        this.f33893a = description;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9036b(String detailMessage, Throwable th) {
        super(detailMessage, th);
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        this.f33893a = detailMessage;
    }
}
