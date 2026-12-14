package com.google.protobuf;

import android.support.v4.media.session.AbstractC3267b;
import java.util.Collections;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.google.protobuf.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5782j {

    /* JADX INFO: renamed from: b */
    private static boolean f22365b = true;

    /* JADX INFO: renamed from: c */
    private static volatile C5782j f22366c;

    /* JADX INFO: renamed from: d */
    static final C5782j f22367d = new C5782j(true);

    /* JADX INFO: renamed from: a */
    private final Map f22368a = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: com.google.protobuf.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final Object f22369a;

        /* JADX INFO: renamed from: b */
        private final int f22370b;

        a(Object obj, int i10) {
            this.f22369a = obj;
            this.f22370b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f22369a == aVar.f22369a && this.f22370b == aVar.f22370b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f22369a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f22370b;
        }
    }

    C5782j(boolean z10) {
    }

    /* JADX INFO: renamed from: b */
    public static C5782j m24905b() {
        C5782j c5782jM24902a;
        if (!f22365b) {
            return f22367d;
        }
        C5782j c5782j = f22366c;
        if (c5782j != null) {
            return c5782j;
        }
        synchronized (C5782j.class) {
            try {
                c5782jM24902a = f22366c;
                if (c5782jM24902a == null) {
                    c5782jM24902a = AbstractC5781i.m24902a();
                    f22366c = c5782jM24902a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5782jM24902a;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC5788p.c m24906a(InterfaceC5746D interfaceC5746D, int i10) {
        AbstractC3267b.m12643a(this.f22368a.get(new a(interfaceC5746D, i10)));
        return null;
    }
}
