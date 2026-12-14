package io.sentry.android.core.internal.tombstone;

import android.support.v4.media.session.AbstractC3267b;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.C7023V2;
import io.sentry.EnumC7422f3;
import io.sentry.protocol.C7537B;
import io.sentry.protocol.C7538C;
import io.sentry.protocol.C7539D;
import io.sentry.protocol.C7551d;
import io.sentry.protocol.C7559l;
import io.sentry.protocol.C7560m;
import io.sentry.protocol.C7569s;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: io.sentry.android.core.internal.tombstone.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7158a implements Closeable {

    /* JADX INFO: renamed from: a */
    private final InputStream f28216a;

    /* JADX INFO: renamed from: b */
    private final Map f28217b;

    public C7158a(InputStream inputStream) {
        HashMap map = new HashMap();
        this.f28217b = map;
        this.f28216a = inputStream;
        map.put("SIGILL", "IllegalInstruction");
        map.put("SIGTRAP", "Trap");
        map.put("SIGABRT", "Abort");
        map.put("SIGBUS", "BusError");
        map.put("SIGFPE", "FloatingPointException");
        map.put("SIGSEGV", "Segfault");
    }

    /* JADX INFO: renamed from: c */
    private C7560m m31215c(C7170m c7170m) {
        String str;
        C7560m c7560m = new C7560m();
        C7168k c7168kM31241K = c7170m.m31241K();
        String strJoin = String.join(" ", c7170m.m31238H());
        if (!c7170m.m31244N()) {
            c7560m.m32855f(String.format(Locale.ROOT, "Fatal exit pid = %d (%s)", Integer.valueOf(c7170m.m31240J()), strJoin));
            return c7560m;
        }
        String strM31237G = c7170m.m31237G();
        Locale locale = Locale.ROOT;
        if (strM31237G.isEmpty()) {
            str = "";
        } else {
            str = strM31237G + ": ";
        }
        c7560m.m32855f(String.format(locale, "%sFatal signal %s (%d), %s (%d), pid = %d (%s)", str, c7168kM31241K.m31226J(), Integer.valueOf(c7168kM31241K.m31227K()), c7168kM31241K.m31225H(), Integer.valueOf(c7168kM31241K.m31224G()), Integer.valueOf(c7170m.m31240J()), strJoin));
        return c7560m;
    }

    /* JADX INFO: renamed from: g */
    private C7551d m31216g(C7170m c7170m) {
        ArrayList arrayList = new ArrayList();
        Iterator it = c7170m.m31239I().iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
        C7551d c7551d = new C7551d();
        c7551d.m32720e(arrayList);
        return c7551d;
    }

    /* JADX INFO: renamed from: h */
    private List m31217h(C7170m c7170m) {
        C7569s c7569s = new C7569s();
        if (c7170m.m31244N()) {
            C7168k c7168kM31241K = c7170m.m31241K();
            c7569s.m32944p(c7168kM31241K.m31226J());
            c7569s.m32946r((String) this.f28217b.get(c7168kM31241K.m31226J()));
            c7569s.m32940l(m31218i(c7168kM31241K));
        }
        c7569s.m32943o(Long.valueOf(c7170m.m31243M()));
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(c7569s);
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    private static C7559l m31218i(C7168k c7168k) {
        C7559l c7559l = new C7559l();
        c7559l.m32847r("signalhandler");
        c7559l.m32843n(Boolean.FALSE);
        c7559l.m32846q(Boolean.TRUE);
        HashMap map = new HashMap();
        map.put("number", Integer.valueOf(c7168k.m31227K()));
        map.put(AppMeasurementSdk.ConditionalUserProperty.NAME, c7168k.m31226J());
        map.put("code", Integer.valueOf(c7168k.m31224G()));
        map.put("code_name", c7168k.m31225H());
        c7559l.m32844o(map);
        return c7559l;
    }

    /* JADX INFO: renamed from: j */
    private static C7538C m31219j(C7169l c7169l) {
        ArrayList arrayList = new ArrayList();
        Iterator it = c7169l.m31230G().iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            new C7537B();
            throw null;
        }
        C7538C c7538c = new C7538C();
        c7538c.m32584f(arrayList);
        c7538c.m32585g(C7538C.b.NONE);
        HashMap map = new HashMap();
        Iterator it2 = c7169l.m31233K().iterator();
        if (it2.hasNext()) {
            AbstractC3267b.m12643a(it2.next());
            throw null;
        }
        c7538c.m32586h(map);
        return c7538c;
    }

    /* JADX INFO: renamed from: o */
    private List m31220o(C7170m c7170m, C7569s c7569s) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : c7170m.m31242L().entrySet()) {
            C7169l c7169l = (C7169l) entry.getValue();
            C7539D c7539d = new C7539D();
            c7539d.m32612u(Long.valueOf(((Integer) entry.getKey()).intValue()));
            c7539d.m32614w(c7169l.m31232J());
            C7538C c7538cM31219j = m31219j(c7169l);
            c7539d.m32616y(c7538cM31219j);
            if (c7170m.m31243M() == c7169l.m31231I()) {
                c7539d.m32608q(Boolean.TRUE);
                c7569s.m32942n(c7538cM31219j);
            }
            arrayList.add(c7539d);
        }
        return arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f28216a.close();
    }

    /* JADX INFO: renamed from: p */
    public C7023V2 m31221p() {
        C7170m c7170mM31236P = C7170m.m31236P(this.f28216a);
        C7023V2 c7023v2 = new C7023V2();
        c7023v2.m30760C0(EnumC7422f3.FATAL);
        c7023v2.m32371Y("native");
        c7023v2.m30761D0(m31215c(c7170mM31236P));
        c7023v2.m32366T(m31216g(c7170mM31236P));
        c7023v2.m30758A0(m31217h(c7170mM31236P));
        List listM30767p0 = c7023v2.m30767p0();
        Objects.requireNonNull(listM30767p0);
        c7023v2.m30763F0(m31220o(c7170mM31236P, (C7569s) listM30767p0.get(0)));
        return c7023v2;
    }
}
