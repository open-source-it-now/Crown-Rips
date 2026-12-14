package p122K1;

import android.webkit.MimeTypeMap;
import java.util.Map;
import p098I1.C0920g;

/* JADX INFO: renamed from: K1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1180b {

    /* JADX INFO: renamed from: a */
    private static final MimeTypeMap f3817a = MimeTypeMap.getSingleton();

    /* JADX INFO: renamed from: b */
    private static final Map f3818b = C0920g.m3487of("image/heif", "heif", "image/heic", "heic");

    /* JADX INFO: renamed from: c */
    private static final Map f3819c = C0920g.m3487of("heif", "image/heif", "heic", "image/heic");

    /* JADX INFO: renamed from: a */
    public static String m4410a(String str) {
        String str2 = (String) f3819c.get(str);
        return str2 != null ? str2 : f3817a.getMimeTypeFromExtension(str);
    }
}
