package p163N6;

import java.util.regex.Pattern;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: N6.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1727l {

    /* JADX INFO: renamed from: a */
    private static final String f5729a = C1726k.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public static final String m6790b(String str) {
        if (str == null) {
            return null;
        }
        return StringsKt.m35015K(str, "file:///", false, 2, null) ? str : Pattern.compile("^file:/*").matcher(str).replaceAll("file:///");
    }
}
