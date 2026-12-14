package p156N;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: N.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1628d {

    /* JADX INFO: renamed from: a */
    private final f f5385a;

    /* JADX INFO: renamed from: N.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final c f5386a;

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f5386a = new b(clipData, i10);
            } else {
                this.f5386a = new d(clipData, i10);
            }
        }

        /* JADX INFO: renamed from: a */
        public C1628d m6253a() {
            return this.f5386a.build();
        }

        /* JADX INFO: renamed from: b */
        public a m6254b(Bundle bundle) {
            this.f5386a.setExtras(bundle);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m6255c(int i10) {
            this.f5386a.mo6258b(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m6256d(Uri uri) {
            this.f5386a.mo6257a(uri);
            return this;
        }
    }

    /* JADX INFO: renamed from: N.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements c {

        /* JADX INFO: renamed from: a */
        private final ContentInfo.Builder f5387a;

        b(ClipData clipData, int i10) {
            this.f5387a = AbstractC1634g.m6291a(clipData, i10);
        }

        @Override // p156N.C1628d.c
        /* JADX INFO: renamed from: a */
        public void mo6257a(Uri uri) {
            this.f5387a.setLinkUri(uri);
        }

        @Override // p156N.C1628d.c
        /* JADX INFO: renamed from: b */
        public void mo6258b(int i10) {
            this.f5387a.setFlags(i10);
        }

        @Override // p156N.C1628d.c
        public C1628d build() {
            return new C1628d(new e(this.f5387a.build()));
        }

        @Override // p156N.C1628d.c
        public void setExtras(Bundle bundle) {
            this.f5387a.setExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: N.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface c {
        /* JADX INFO: renamed from: a */
        void mo6257a(Uri uri);

        /* JADX INFO: renamed from: b */
        void mo6258b(int i10);

        C1628d build();

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: N.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d implements c {

        /* JADX INFO: renamed from: a */
        ClipData f5388a;

        /* JADX INFO: renamed from: b */
        int f5389b;

        /* JADX INFO: renamed from: c */
        int f5390c;

        /* JADX INFO: renamed from: d */
        Uri f5391d;

        /* JADX INFO: renamed from: e */
        Bundle f5392e;

        d(ClipData clipData, int i10) {
            this.f5388a = clipData;
            this.f5389b = i10;
        }

        @Override // p156N.C1628d.c
        /* JADX INFO: renamed from: a */
        public void mo6257a(Uri uri) {
            this.f5391d = uri;
        }

        @Override // p156N.C1628d.c
        /* JADX INFO: renamed from: b */
        public void mo6258b(int i10) {
            this.f5390c = i10;
        }

        @Override // p156N.C1628d.c
        public C1628d build() {
            return new C1628d(new g(this));
        }

        @Override // p156N.C1628d.c
        public void setExtras(Bundle bundle) {
            this.f5392e = bundle;
        }
    }

    /* JADX INFO: renamed from: N.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e implements f {

        /* JADX INFO: renamed from: a */
        private final ContentInfo f5393a;

        e(ContentInfo contentInfo) {
            this.f5393a = AbstractC1626c.m6242a(AbstractC1455f.m5377g(contentInfo));
        }

        @Override // p156N.C1628d.f
        /* JADX INFO: renamed from: a */
        public ClipData mo6259a() {
            return this.f5393a.getClip();
        }

        @Override // p156N.C1628d.f
        /* JADX INFO: renamed from: b */
        public int mo6260b() {
            return this.f5393a.getFlags();
        }

        @Override // p156N.C1628d.f
        /* JADX INFO: renamed from: c */
        public ContentInfo mo6261c() {
            return this.f5393a;
        }

        @Override // p156N.C1628d.f
        /* JADX INFO: renamed from: j */
        public int mo6262j() {
            return this.f5393a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f5393a + "}";
        }
    }

    /* JADX INFO: renamed from: N.d$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface f {
        /* JADX INFO: renamed from: a */
        ClipData mo6259a();

        /* JADX INFO: renamed from: b */
        int mo6260b();

        /* JADX INFO: renamed from: c */
        ContentInfo mo6261c();

        /* JADX INFO: renamed from: j */
        int mo6262j();
    }

    /* JADX INFO: renamed from: N.d$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class g implements f {

        /* JADX INFO: renamed from: a */
        private final ClipData f5394a;

        /* JADX INFO: renamed from: b */
        private final int f5395b;

        /* JADX INFO: renamed from: c */
        private final int f5396c;

        /* JADX INFO: renamed from: d */
        private final Uri f5397d;

        /* JADX INFO: renamed from: e */
        private final Bundle f5398e;

        g(d dVar) {
            this.f5394a = (ClipData) AbstractC1455f.m5377g(dVar.f5388a);
            this.f5395b = AbstractC1455f.m5373c(dVar.f5389b, 0, 5, "source");
            this.f5396c = AbstractC1455f.m5376f(dVar.f5390c, 1);
            this.f5397d = dVar.f5391d;
            this.f5398e = dVar.f5392e;
        }

        @Override // p156N.C1628d.f
        /* JADX INFO: renamed from: a */
        public ClipData mo6259a() {
            return this.f5394a;
        }

        @Override // p156N.C1628d.f
        /* JADX INFO: renamed from: b */
        public int mo6260b() {
            return this.f5396c;
        }

        @Override // p156N.C1628d.f
        /* JADX INFO: renamed from: c */
        public ContentInfo mo6261c() {
            return null;
        }

        @Override // p156N.C1628d.f
        /* JADX INFO: renamed from: j */
        public int mo6262j() {
            return this.f5395b;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f5394a.getDescription());
            sb2.append(", source=");
            sb2.append(C1628d.m6247e(this.f5395b));
            sb2.append(", flags=");
            sb2.append(C1628d.m6246a(this.f5396c));
            if (this.f5397d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f5397d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f5398e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    C1628d(f fVar) {
        this.f5385a = fVar;
    }

    /* JADX INFO: renamed from: a */
    static String m6246a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    /* JADX INFO: renamed from: e */
    static String m6247e(int i10) {
        if (i10 == 0) {
            return "SOURCE_APP";
        }
        if (i10 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i10 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i10 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i10 != 4) {
            return i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    /* JADX INFO: renamed from: g */
    public static C1628d m6248g(ContentInfo contentInfo) {
        return new C1628d(new e(contentInfo));
    }

    /* JADX INFO: renamed from: b */
    public ClipData m6249b() {
        return this.f5385a.mo6259a();
    }

    /* JADX INFO: renamed from: c */
    public int m6250c() {
        return this.f5385a.mo6260b();
    }

    /* JADX INFO: renamed from: d */
    public int m6251d() {
        return this.f5385a.mo6262j();
    }

    /* JADX INFO: renamed from: f */
    public ContentInfo m6252f() {
        ContentInfo contentInfoMo6261c = this.f5385a.mo6261c();
        Objects.requireNonNull(contentInfoMo6261c);
        return AbstractC1626c.m6242a(contentInfoMo6261c);
    }

    public String toString() {
        return this.f5385a.toString();
    }
}
