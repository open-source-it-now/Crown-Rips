package p546s5;

import com.google.android.gms.common.api.Api;
import java.util.Iterator;

/* JADX INFO: renamed from: s5.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8987p {

    /* JADX INFO: renamed from: a */
    private final AbstractC8974c f33727a;

    /* JADX INFO: renamed from: b */
    private final boolean f33728b;

    /* JADX INFO: renamed from: c */
    private final e f33729c;

    /* JADX INFO: renamed from: d */
    private final int f33730d;

    /* JADX INFO: renamed from: s5.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC8974c f33731a;

        /* JADX INFO: renamed from: s5.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9642a extends d {
            C9642a(C8987p c8987p, CharSequence charSequence) {
                super(c8987p, charSequence);
            }

            @Override // p546s5.C8987p.d
            /* JADX INFO: renamed from: f */
            int mo38526f(int i10) {
                return i10 + 1;
            }

            @Override // p546s5.C8987p.d
            /* JADX INFO: renamed from: g */
            int mo38527g(int i10) {
                return a.this.f33731a.mo38469b(this.f33737c, i10);
            }
        }

        a(AbstractC8974c abstractC8974c) {
            this.f33731a = abstractC8974c;
        }

        @Override // p546s5.C8987p.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d mo38524a(C8987p c8987p, CharSequence charSequence) {
            return new C9642a(c8987p, charSequence);
        }
    }

    /* JADX INFO: renamed from: s5.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f33733a;

        /* JADX INFO: renamed from: s5.p$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends d {
            a(C8987p c8987p, CharSequence charSequence) {
                super(c8987p, charSequence);
            }

            @Override // p546s5.C8987p.d
            /* JADX INFO: renamed from: f */
            public int mo38526f(int i10) {
                return i10 + b.this.f33733a.length();
            }

            @Override // p546s5.C8987p.d
            /* JADX INFO: renamed from: g */
            public int mo38527g(int i10) {
                int length = b.this.f33733a.length();
                int length2 = this.f33737c.length() - length;
                while (i10 <= length2) {
                    for (int i11 = 0; i11 < length; i11++) {
                        if (this.f33737c.charAt(i11 + i10) != b.this.f33733a.charAt(i11)) {
                            i10++;
                        }
                    }
                    return i10;
                }
                return -1;
            }
        }

        b(String str) {
            this.f33733a = str;
        }

        @Override // p546s5.C8987p.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d mo38524a(C8987p c8987p, CharSequence charSequence) {
            return new a(c8987p, charSequence);
        }
    }

    /* JADX INFO: renamed from: s5.p$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements Iterable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CharSequence f33735a;

        c(CharSequence charSequence) {
            this.f33735a = charSequence;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return C8987p.this.m38521j(this.f33735a);
        }

        public String toString() {
            C8978g c8978gM38472f = C8978g.m38472f(", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            StringBuilder sbM38474b = c8978gM38472f.m38474b(sb2, this);
            sbM38474b.append(']');
            return sbM38474b.toString();
        }
    }

    /* JADX INFO: renamed from: s5.p$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class d extends AbstractC8973b {

        /* JADX INFO: renamed from: c */
        final CharSequence f33737c;

        /* JADX INFO: renamed from: d */
        final AbstractC8974c f33738d;

        /* JADX INFO: renamed from: e */
        final boolean f33739e;

        /* JADX INFO: renamed from: f */
        int f33740f = 0;

        /* JADX INFO: renamed from: i */
        int f33741i;

        protected d(C8987p c8987p, CharSequence charSequence) {
            this.f33738d = c8987p.f33727a;
            this.f33739e = c8987p.f33728b;
            this.f33741i = c8987p.f33730d;
            this.f33737c = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p546s5.AbstractC8973b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String mo38462b() {
            int i10 = this.f33740f;
            while (true) {
                int i11 = this.f33740f;
                if (i11 == -1) {
                    return (String) m38463c();
                }
                int iMo38527g = mo38527g(i11);
                if (iMo38527g == -1) {
                    iMo38527g = this.f33737c.length();
                    this.f33740f = -1;
                } else {
                    this.f33740f = mo38526f(iMo38527g);
                }
                int i12 = this.f33740f;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f33740f = i13;
                    if (i13 > this.f33737c.length()) {
                        this.f33740f = -1;
                    }
                } else {
                    while (i10 < iMo38527g && this.f33738d.mo38470d(this.f33737c.charAt(i10))) {
                        i10++;
                    }
                    while (iMo38527g > i10 && this.f33738d.mo38470d(this.f33737c.charAt(iMo38527g - 1))) {
                        iMo38527g--;
                    }
                    if (!this.f33739e || i10 != iMo38527g) {
                        int i14 = this.f33741i;
                        if (i14 == 1) {
                            iMo38527g = this.f33737c.length();
                            this.f33740f = -1;
                            while (iMo38527g > i10 && this.f33738d.mo38470d(this.f33737c.charAt(iMo38527g - 1))) {
                                iMo38527g--;
                            }
                        } else {
                            this.f33741i = i14 - 1;
                        }
                        return this.f33737c.subSequence(i10, iMo38527g).toString();
                    }
                    i10 = this.f33740f;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        abstract int mo38526f(int i10);

        /* JADX INFO: renamed from: g */
        abstract int mo38527g(int i10);
    }

    /* JADX INFO: renamed from: s5.p$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface e {
        /* JADX INFO: renamed from: a */
        Iterator mo38524a(C8987p c8987p, CharSequence charSequence);
    }

    private C8987p(e eVar) {
        this(eVar, false, AbstractC8974c.m38467e(), Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    /* JADX INFO: renamed from: f */
    public static C8987p m38518f(char c10) {
        return m38520h(AbstractC8974c.m38466c(c10));
    }

    /* JADX INFO: renamed from: g */
    public static C8987p m38519g(String str) {
        AbstractC8985n.m38499e(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? m38518f(str.charAt(0)) : new C8987p(new b(str));
    }

    /* JADX INFO: renamed from: h */
    public static C8987p m38520h(AbstractC8974c abstractC8974c) {
        AbstractC8985n.m38504j(abstractC8974c);
        return new C8987p(new a(abstractC8974c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public Iterator m38521j(CharSequence charSequence) {
        return this.f33729c.mo38524a(this, charSequence);
    }

    /* JADX INFO: renamed from: e */
    public C8987p m38522e() {
        return new C8987p(this.f33729c, true, this.f33727a, this.f33730d);
    }

    /* JADX INFO: renamed from: i */
    public Iterable m38523i(CharSequence charSequence) {
        AbstractC8985n.m38504j(charSequence);
        return new c(charSequence);
    }

    private C8987p(e eVar, boolean z10, AbstractC8974c abstractC8974c, int i10) {
        this.f33729c = eVar;
        this.f33728b = z10;
        this.f33727a = abstractC8974c;
        this.f33730d = i10;
    }
}
