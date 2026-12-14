package p383f6;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import org.json.JSONObject;
import p369e6.C6168a;

/* JADX INFO: renamed from: f6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6484e implements InterfaceC6482c {

    /* JADX INFO: renamed from: a */
    private Context f25026a;

    /* JADX INFO: renamed from: b */
    private int f25027b;

    /* JADX INFO: renamed from: f6.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f25028a;

        static {
            int[] iArr = new int[EnumC6480a.values().length];
            f25028a = iArr;
            try {
                iArr[EnumC6480a.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25028a[EnumC6480a.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25028a[EnumC6480a.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25028a[EnumC6480a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25028a[EnumC6480a.FATAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C6484e(Context context, int i10) {
        this.f25026a = context;
        this.f25027b = i10;
    }

    /* JADX INFO: renamed from: c */
    private JSONObject m27594c(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap(8);
        map.put("tenantId", Integer.valueOf(this.f25027b));
        map.put("appNs", this.f25026a.getPackageName());
        map.put("sdkEnv", "prod");
        map.put("sdkPlatform", "android");
        map.put(FirebaseAnalytics.Param.LEVEL, str3);
        map.put("logFileName", str);
        map.put("logMethodName", str2);
        map.put("message", str4);
        return new JSONObject(map);
    }

    /* JADX INFO: renamed from: d */
    private String m27595d(EnumC6480a enumC6480a) {
        int i10 = a.f25028a[enumC6480a.ordinal()];
        if (i10 == 1) {
            return "debug";
        }
        if (i10 == 2) {
            return "info";
        }
        if (i10 == 3) {
            return "warn";
        }
        if (i10 == 4) {
            return Constants.IPC_BUNDLE_KEY_SEND_ERROR;
        }
        if (i10 == 5) {
            return "fatal";
        }
        throw new IllegalStateException("parseLogLevelJsonValue is missing a switch case!");
    }

    @Override // p383f6.InterfaceC6482c
    /* JADX INFO: renamed from: a */
    public boolean mo27580a() {
        return false;
    }

    @Override // p383f6.InterfaceC6482c
    /* JADX INFO: renamed from: b */
    public void mo27581b(EnumC6480a enumC6480a, String str, String str2, String str3) {
        C6168a.m26454d().m26456f("https://mbaas-qa.optimove.net/", m27594c(str, str2, m27595d(enumC6480a), str3).toString()).m26459a("%s/%s", "report", "log").mo26458c();
    }

    /* JADX INFO: renamed from: e */
    public void m27596e(int i10) {
        this.f25027b = i10;
    }
}
