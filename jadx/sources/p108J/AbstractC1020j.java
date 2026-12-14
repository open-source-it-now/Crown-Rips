package p108J;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p024C.AbstractC0234m;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: J.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1020j {

    /* JADX INFO: renamed from: J.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final Uri f3365a;

        /* JADX INFO: renamed from: b */
        private final int f3366b;

        /* JADX INFO: renamed from: c */
        private final int f3367c;

        /* JADX INFO: renamed from: d */
        private final boolean f3368d;

        /* JADX INFO: renamed from: e */
        private final String f3369e;

        /* JADX INFO: renamed from: f */
        private final int f3370f;

        public b(Uri uri, int i10, int i11, boolean z10, int i12) {
            this(uri, i10, i11, z10, null, i12);
        }

        /* JADX INFO: renamed from: a */
        static b m3916a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        /* JADX INFO: renamed from: b */
        public int m3917b() {
            return this.f3370f;
        }

        /* JADX INFO: renamed from: c */
        public String m3918c() {
            if (m3924i()) {
                return this.f3365a.getAuthority();
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public int m3919d() {
            return this.f3366b;
        }

        /* JADX INFO: renamed from: e */
        public Uri m3920e() {
            return this.f3365a;
        }

        /* JADX INFO: renamed from: f */
        public String m3921f() {
            return this.f3369e;
        }

        /* JADX INFO: renamed from: g */
        public int m3922g() {
            return this.f3367c;
        }

        /* JADX INFO: renamed from: h */
        public boolean m3923h() {
            return this.f3368d;
        }

        /* JADX INFO: renamed from: i */
        public boolean m3924i() {
            return Objects.equals(this.f3365a.getScheme(), "systemfont");
        }

        public b(Uri uri, int i10, int i11, boolean z10, String str, int i12) {
            this.f3365a = (Uri) AbstractC1455f.m5377g(uri);
            this.f3366b = i10;
            this.f3367c = i11;
            this.f3368d = z10;
            this.f3369e = str;
            this.f3370f = i12;
        }

        public b(String str, String str2) {
            this.f3365a = new Uri.Builder().scheme("systemfont").authority(str).build();
            this.f3366b = 0;
            this.f3367c = 400;
            this.f3368d = false;
            this.f3369e = str2;
            this.f3370f = 0;
        }
    }

    /* JADX INFO: renamed from: J.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {
        /* JADX INFO: renamed from: a */
        public abstract void mo932a(int i10);

        /* JADX INFO: renamed from: b */
        public abstract void mo933b(Typeface typeface);
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m3907a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return AbstractC0234m.m923b(context, cancellationSignal, bVarArr, 0);
    }

    /* JADX INFO: renamed from: b */
    public static a m3908b(Context context, CancellationSignal cancellationSignal, C1016f c1016f) {
        return AbstractC1015e.m3881e(context, AbstractC1018h.m3896a(new Object[]{c1016f}), cancellationSignal);
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m3909c(Context context, List list, int i10, boolean z10, int i11, Handler handler, c cVar) {
        C1011a c1011a = new C1011a(cVar, AbstractC1021k.m3926b(handler));
        if (!z10) {
            return AbstractC1019i.m3900d(context, list, i10, null, c1011a);
        }
        if (list.size() <= 1) {
            return AbstractC1019i.m3901e(context, (C1016f) list.get(0), c1011a, i10, i11);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    /* JADX INFO: renamed from: J.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final int f3363a;

        /* JADX INFO: renamed from: b */
        private final List f3364b;

        public a(int i10, b[] bVarArr) {
            this.f3363a = i10;
            this.f3364b = Collections.singletonList(bVarArr);
        }

        /* JADX INFO: renamed from: a */
        static a m3910a(int i10, List list) {
            return new a(i10, list);
        }

        /* JADX INFO: renamed from: b */
        static a m3911b(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        /* JADX INFO: renamed from: c */
        public b[] m3912c() {
            return (b[]) this.f3364b.get(0);
        }

        /* JADX INFO: renamed from: d */
        public List m3913d() {
            return this.f3364b;
        }

        /* JADX INFO: renamed from: e */
        public int m3914e() {
            return this.f3363a;
        }

        /* JADX INFO: renamed from: f */
        boolean m3915f() {
            return this.f3364b.size() > 1;
        }

        a(int i10, List list) {
            this.f3363a = i10;
            this.f3364b = list;
        }
    }
}
