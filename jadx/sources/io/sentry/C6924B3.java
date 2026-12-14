package io.sentry;

import io.sentry.protocol.C7538C;
import io.sentry.protocol.C7539D;
import io.sentry.util.AbstractC7706w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.B3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6924B3 {

    /* JADX INFO: renamed from: a */
    private final C6919A3 f27496a;

    public C6924B3(C6919A3 c6919a3) {
        this.f27496a = (C6919A3) AbstractC7706w.m33458c(c6919a3, "The SentryStackTraceFactory is required.");
    }

    /* JADX INFO: renamed from: d */
    private C7539D m30254d(boolean z10, StackTraceElement[] stackTraceElementArr, Thread thread, boolean z11) {
        List listM30242a;
        C7539D c7539d = new C7539D();
        c7539d.m32614w(thread.getName());
        c7539d.m32615x(Integer.valueOf(thread.getPriority()));
        c7539d.m32612u(Long.valueOf(thread.getId()));
        c7539d.m32610s(Boolean.valueOf(thread.isDaemon()));
        c7539d.m32617z(thread.getState().name());
        c7539d.m32608q(Boolean.valueOf(z10));
        if (z11 && (listM30242a = this.f27496a.m30242a(stackTraceElementArr, false)) != null && !listM30242a.isEmpty()) {
            C7538C c7538c = new C7538C(listM30242a);
            c7538c.m32587i(Boolean.TRUE);
            c7539d.m32616y(c7538c);
        }
        return c7539d;
    }

    /* JADX INFO: renamed from: a */
    List m30255a(boolean z10) {
        HashMap map = new HashMap();
        Thread threadCurrentThread = Thread.currentThread();
        map.put(threadCurrentThread, threadCurrentThread.getStackTrace());
        return m30257c(map, null, false, z10);
    }

    /* JADX INFO: renamed from: b */
    List m30256b(List list, boolean z10, boolean z11) {
        return m30257c(Thread.getAllStackTraces(), list, z10, z11);
    }

    /* JADX INFO: renamed from: c */
    List m30257c(Map map, List list, boolean z10, boolean z11) {
        Thread threadCurrentThread = Thread.currentThread();
        if (map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!map.containsKey(threadCurrentThread)) {
            map.put(threadCurrentThread, threadCurrentThread.getStackTrace());
        }
        for (Map.Entry entry : map.entrySet()) {
            Thread thread = (Thread) entry.getKey();
            arrayList.add(m30254d((thread == threadCurrentThread && !z10) || !(list == null || !list.contains(Long.valueOf(thread.getId())) || z10), (StackTraceElement[]) entry.getValue(), (Thread) entry.getKey(), z11));
        }
        return arrayList;
    }
}
