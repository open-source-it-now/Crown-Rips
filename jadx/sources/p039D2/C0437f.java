package p039D2;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0437f {

    /* JADX INFO: renamed from: a */
    public static final C0437f f1520a = new C0437f();

    private C0437f() {
    }

    /* JADX INFO: renamed from: a */
    public static final byte[] m1696a(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            Charset charsetForName = Charset.forName("ASCII");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = value.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("ASCII not found!", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m1697b(byte[] byteArray, byte[] pattern, int i10) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (pattern.length + i10 > byteArray.length) {
            return false;
        }
        Iterable iterableI = AbstractC7967j.m34448I(pattern);
        if ((iterableI instanceof Collection) && ((Collection) iterableI).isEmpty()) {
            return true;
        }
        Iterator it = iterableI.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC7941I) it).nextInt();
            if (byteArray[i10 + iNextInt] != pattern[iNextInt]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m1698c(byte[] byteArray, byte[] pattern) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        return m1697b(byteArray, pattern, 0);
    }
}
