package io.sentry.cache.tape;

import java.io.Closeable;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.cache.tape.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7383c implements Iterable, Closeable {

    /* JADX INFO: renamed from: io.sentry.cache.tape.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo31969a(Object obj, OutputStream outputStream);

        /* JADX INFO: renamed from: b */
        Object mo31970b(byte[] bArr);
    }

    /* JADX INFO: renamed from: A */
    public static AbstractC7383c m31976A(C7384d c7384d, a aVar) {
        return new C7382b(c7384d, aVar);
    }

    /* JADX INFO: renamed from: Y0 */
    public static AbstractC7383c m31977Y0() {
        return new C7381a();
    }

    public void clear() {
        mo31974m1(size());
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo31973g(Object obj);

    /* JADX INFO: renamed from: i */
    public List m31978i() {
        return m31979k1(size());
    }

    /* JADX INFO: renamed from: k1 */
    public List m31979k1(int i10) {
        int iMin = Math.min(i10, size());
        ArrayList arrayList = new ArrayList(iMin);
        Iterator it = iterator();
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(it.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: m1 */
    public abstract void mo31974m1(int i10);

    public abstract int size();
}
