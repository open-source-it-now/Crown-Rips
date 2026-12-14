package expo.modules.constants;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import expo.modules.interfaces.constants.ConstantsInterface;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import p462l8.AbstractC8213r;
import p484n7.InterfaceC8342a;
import p524q8.AbstractC8800a;
import p573u8.AbstractC9148c;
import p573u8.AbstractC9163r;
import p634z6.AbstractC9498b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8342a(clazz = ConstantsInterface.class)
@Metadata(m34230d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\b\u0017\u0018\u0000 !2\u00020\u0001:\u0002\u0006\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0015R\u0014\u0010\u001d\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0015R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u001f¨\u0006\""}, m34231d2 = {"Lexpo/modules/constants/ConstantsService;", "Lexpo/modules/interfaces/constants/ConstantsInterface;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "b", "Landroid/content/Context;", "", "c", "I", "getStatusBarHeightInternal", "()I", "setStatusBarHeightInternal", "(I)V", "statusBarHeightInternal", "", "d", "Ljava/lang/String;", "sessionId", "a", "()Ljava/lang/String;", "appConfig", "", "", "getConstants", "()Ljava/util/Map;", "constants", "deviceName", "systemVersion", "", "()Ljava/util/List;", "systemFonts", "e", "expo-constants_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class ConstantsService implements ConstantsInterface {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int statusBarHeightInternal;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String sessionId;

    /* JADX INFO: renamed from: expo.modules.constants.ConstantsService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final int m26624b(float f10, Context context) {
            return (int) (f10 / (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: expo.modules.constants.ConstantsService$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum EnumC6213b {
        BARE("bare"),
        STANDALONE("standalone"),
        STORE_CLIENT("storeClient");


        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumEntries f23674f = AbstractC8800a.m37687a(m26625a());

        /* JADX INFO: renamed from: a */
        private final String f23675a;

        EnumC6213b(String str) {
            this.f23675a = str;
        }

        /* JADX INFO: renamed from: b */
        public final String m26626b() {
            return this.f23675a;
        }
    }

    public ConstantsService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        numValueOf = numValueOf.intValue() <= 0 ? null : numValueOf;
        this.statusBarHeightInternal = numValueOf != null ? INSTANCE.m26624b(context.getResources().getDimensionPixelSize(numValueOf.intValue()), context) : 0;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.sessionId = string;
    }

    /* JADX INFO: renamed from: a */
    private final String m26619a() {
        try {
            InputStream inputStreamOpen = this.context.getAssets().open("app.config");
            try {
                Intrinsics.m34619d(inputStreamOpen);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                try {
                    String strM39357h = AbstractC9163r.m39357h(bufferedReader);
                    AbstractC9148c.m39313a(bufferedReader, null);
                    AbstractC9148c.m39313a(inputStreamOpen, null);
                    return strM39357h;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC9148c.m39313a(inputStreamOpen, th3);
                    throw th4;
                }
            }
        } catch (FileNotFoundException unused) {
            return null;
        } catch (Exception e10) {
            Log.e(AbstractC9498b.f35491a, "Error reading embedded app config", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m26620b() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        return MODEL;
    }

    /* JADX INFO: renamed from: c */
    public List m26621c() {
        return CollectionsKt.m34530p("normal", "notoserif", "sans-serif", "sans-serif-light", "sans-serif-thin", "sans-serif-condensed", "sans-serif-medium", "serif", "Roboto", "monospace");
    }

    /* JADX INFO: renamed from: d */
    public String m26622d() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        return RELEASE;
    }

    @Override // expo.modules.interfaces.constants.ConstantsInterface
    public Map getConstants() {
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("sessionId", this.sessionId), AbstractC8213r.m35247a("executionEnvironment", EnumC6213b.BARE.m26626b()), AbstractC8213r.m35247a("statusBarHeight", Integer.valueOf(this.statusBarHeightInternal)), AbstractC8213r.m35247a("deviceName", m26620b()), AbstractC8213r.m35247a("systemFonts", m26621c()), AbstractC8213r.m35247a("systemVersion", m26622d()), AbstractC8213r.m35247a("manifest", m26619a()), AbstractC8213r.m35247a("platform", AbstractC7944L.m34330f(AbstractC8213r.m35247a("android", AbstractC7944L.m34333i()))));
    }
}
