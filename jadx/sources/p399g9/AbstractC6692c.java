package p399g9;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import p386f9.C6519n;
import p462l8.AbstractC8213r;
import p474m9.C8294g;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: g9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6692c {
    /* JADX INFO: renamed from: a */
    public static final Pair m29445a(InputStream inputStream) throws IOException {
        C6519n c6519nM28259X;
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        try {
            C6690a c6690aM29443a = C6690a.f26180g.m29443a(inputStream);
            if (c6690aM29443a.m29442h()) {
                C8294g c8294gM35659d = C8294g.m35659d();
                AbstractC6691b.m29444a(c8294gM35659d);
                c6519nM28259X = C6519n.m28259X(inputStream, c8294gM35659d);
            } else {
                c6519nM28259X = null;
            }
            Pair pairM35247a = AbstractC8213r.m35247a(c6519nM28259X, c6690aM29443a);
            AbstractC9148c.m39313a(inputStream, null);
            return pairM35247a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(inputStream, th);
                throw th2;
            }
        }
    }
}
