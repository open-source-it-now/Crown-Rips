package p481n4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p012B.AbstractC0100k;

/* JADX INFO: renamed from: n4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8332c {

    /* JADX INFO: renamed from: a */
    public static final C8332c f31576a = new C8332c();

    /* JADX INFO: renamed from: b */
    private static final Map f31577b = new HashMap();

    private C8332c() {
    }

    /* JADX INFO: renamed from: a */
    private final int m35877a(Context context, String str) {
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        f31577b.put(str, Integer.valueOf(identifier));
        return identifier;
    }

    /* JADX INFO: renamed from: b */
    public static final synchronized void m35878b() {
        f31577b.clear();
    }

    /* JADX INFO: renamed from: c */
    public static final Drawable m35879c(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iM35880d = m35880d(context, str);
        if (iM35880d > 0) {
            return AbstractC0100k.m436f(context.getResources(), iM35880d, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final int m35880d(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || str.length() == 0) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strE = StringsKt.m35009E(lowerCase, "-", "_", false, 4, null);
        try {
            return Integer.parseInt(strE);
        } catch (NumberFormatException unused) {
            synchronized (f31576a) {
                try {
                    Integer num = (Integer) f31577b.get(strE);
                    return num != null ? num.intValue() : f31576a.m35877a(context, strE);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Uri m35881e(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iM35880d = m35880d(context, str);
        if (iM35880d > 0) {
            Uri uriBuild = new Uri.Builder().scheme("res").path(String.valueOf(iM35880d)).build();
            Intrinsics.m34619d(uriBuild);
            return uriBuild;
        }
        Uri uri = Uri.EMPTY;
        Intrinsics.m34619d(uri);
        return uri;
    }
}
