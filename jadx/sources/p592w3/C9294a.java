package p592w3;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.util.SparseArray;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9294a {

    /* JADX INFO: renamed from: c */
    public static final b f34888c = new b(null);

    /* JADX INFO: renamed from: d */
    private static final String[] f34889d = {"", "_bold", "_italic", "_bold_italic"};

    /* JADX INFO: renamed from: e */
    private static final String[] f34890e = {".ttf", ".otf"};

    /* JADX INFO: renamed from: f */
    private static final C9294a f34891f = new C9294a();

    /* JADX INFO: renamed from: a */
    private final Map f34892a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    private final Map f34893b = new LinkedHashMap();

    /* JADX INFO: renamed from: w3.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final SparseArray f34894a = new SparseArray(4);

        /* JADX INFO: renamed from: a */
        public final Typeface m39810a(int i10) {
            return (Typeface) this.f34894a.get(i10);
        }

        /* JADX INFO: renamed from: b */
        public final void m39811b(int i10, Typeface typeface) {
            this.f34894a.put(i10, typeface);
        }
    }

    /* JADX INFO: renamed from: w3.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Typeface m39813b(String str, int i10, AssetManager assetManager) {
            if (assetManager != null) {
                String str2 = C9294a.f34889d[i10];
                for (String str3 : C9294a.f34890e) {
                    try {
                        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(assetManager, "fonts/" + str + str2 + str3);
                        Intrinsics.checkNotNullExpressionValue(typefaceCreateFromAsset, "createFromAsset(...)");
                        return typefaceCreateFromAsset;
                    } catch (RuntimeException unused) {
                    }
                }
            }
            Typeface typefaceCreate = Typeface.create(str, i10);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            return typefaceCreate;
        }

        /* JADX INFO: renamed from: c */
        public final C9294a m39814c() {
            return C9294a.f34891f;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: w3.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final a f34895c = new a(null);

        /* JADX INFO: renamed from: a */
        private final boolean f34896a;

        /* JADX INFO: renamed from: b */
        private final int f34897b;

        /* JADX INFO: renamed from: w3.a$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public /* synthetic */ c(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, (i12 & 2) != 0 ? -1 : i11);
        }

        /* JADX INFO: renamed from: a */
        public final Typeface m39815a(Typeface typeface) {
            Typeface typefaceCreate = Typeface.create(typeface, this.f34897b, this.f34896a);
            Intrinsics.m34619d(typefaceCreate);
            return typefaceCreate;
        }

        /* JADX INFO: renamed from: b */
        public final int m39816b() {
            if (this.f34897b < 700) {
                return this.f34896a ? 2 : 0;
            }
            return this.f34896a ? 3 : 1;
        }

        public c(int i10, int i11) {
            i10 = i10 == -1 ? 0 : i10;
            this.f34896a = (i10 & 2) != 0;
            this.f34897b = i11 == -1 ? (i10 & 1) != 0 ? 700 : 400 : i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Set m39805d() {
        return CollectionsKt.m34272Y0(this.f34893b.keySet());
    }

    /* JADX INFO: renamed from: e */
    public final Typeface m39806e(String fontFamilyName, int i10, int i11, AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        return m39808g(fontFamilyName, new c(i10, i11), assetManager);
    }

    /* JADX INFO: renamed from: f */
    public final Typeface m39807f(String fontFamilyName, int i10, AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        return m39808g(fontFamilyName, new c(i10, 0, 2, null), assetManager);
    }

    /* JADX INFO: renamed from: g */
    public final Typeface m39808g(String fontFamilyName, c typefaceStyle, AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        Intrinsics.checkNotNullParameter(typefaceStyle, "typefaceStyle");
        if (this.f34893b.containsKey(fontFamilyName)) {
            return typefaceStyle.m39815a((Typeface) this.f34893b.get(fontFamilyName));
        }
        Map map = this.f34892a;
        Object aVar = map.get(fontFamilyName);
        if (aVar == null) {
            aVar = new a();
            map.put(fontFamilyName, aVar);
        }
        a aVar2 = (a) aVar;
        int iM39816b = typefaceStyle.m39816b();
        Typeface typefaceM39810a = aVar2.m39810a(iM39816b);
        if (typefaceM39810a != null) {
            return typefaceM39810a;
        }
        Typeface typefaceM39813b = f34888c.m39813b(fontFamilyName, iM39816b, assetManager);
        aVar2.m39811b(iM39816b, typefaceM39813b);
        return typefaceM39813b;
    }

    /* JADX INFO: renamed from: h */
    public final void m39809h(String fontFamilyName, int i10, Typeface typeface) {
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        if (typeface != null) {
            Map map = this.f34892a;
            Object aVar = map.get(fontFamilyName);
            if (aVar == null) {
                aVar = new a();
                map.put(fontFamilyName, aVar);
            }
            ((a) aVar).m39811b(i10, typeface);
        }
    }
}
