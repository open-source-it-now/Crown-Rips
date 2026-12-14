package p014B1;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p194Q1.AbstractC2061c;

/* JADX INFO: renamed from: B1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0124e {

    /* JADX INFO: renamed from: a */
    public static final C0124e f491a = new C0124e();

    private C0124e() {
    }

    /* JADX INFO: renamed from: a */
    public static final String m517a(InterfaceC0123d key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (!(key instanceof C0125f)) {
                return f491a.m519c(key);
            }
            List listM520d = ((C0125f) key).m520d();
            Intrinsics.checkNotNullExpressionValue(listM520d, "getCacheKeys(...)");
            C0124e c0124e = f491a;
            Object obj = listM520d.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return c0124e.m519c((InterfaceC0123d) obj);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final List m518b(InterfaceC0123d key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (!(key instanceof C0125f)) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(key.mo515b() ? key.mo516c() : f491a.m519c(key));
                return arrayList;
            }
            List listM520d = ((C0125f) key).m520d();
            Intrinsics.checkNotNullExpressionValue(listM520d, "getCacheKeys(...)");
            ArrayList arrayList2 = new ArrayList(listM520d.size());
            int size = listM520d.size();
            for (int i10 = 0; i10 < size; i10++) {
                C0124e c0124e = f491a;
                Object obj = listM520d.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                arrayList2.add(c0124e.m519c((InterfaceC0123d) obj));
            }
            return arrayList2;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    private final String m519c(InterfaceC0123d interfaceC0123d) {
        String strMo516c = interfaceC0123d.mo516c();
        Intrinsics.checkNotNullExpressionValue(strMo516c, "getUriString(...)");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = strMo516c.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strM7927a = AbstractC2061c.m7927a(bytes);
        Intrinsics.checkNotNullExpressionValue(strM7927a, "makeSHA1HashBase64(...)");
        return strM7927a;
    }
}
