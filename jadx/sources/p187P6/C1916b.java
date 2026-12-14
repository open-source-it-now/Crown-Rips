package p187P6;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.net.Uri;
import expo.modules.kotlin.exception.CodedException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p357d7.C6029j;
import p370e7.AbstractC6175g;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6186r;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.AbstractC8761T;
import p523q7.C8760S;
import p523q7.C8762U;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8749G;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p592w3.C9294a;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: P6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34231d2 = {"LP6/b;", "Lh7/c;", "<init>", "()V", "", "", "p", "()Ljava/util/List;", "Lh7/e;", "e", "()Lh7/e;", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "context", "expo-font_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class C1916b extends AbstractC6740c {

    /* JADX INFO: renamed from: P6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f6829a = new a();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: P6.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f6830a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: P6.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function1 {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8009E f6832b;

        public c(C8009E c8009e) {
            this.f6832b = c8009e;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws CodedException {
            Typeface typefaceCreateFromFile;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            String str = (String) objArr[1];
            String str2 = (String) obj;
            Context contextM10378z = C1916b.this.mo29572a().m10378z();
            if (contextM10378z == null) {
                throw new C6029j();
            }
            if (StringsKt.m35015K(str, "asset://", false, 2, null)) {
                AssetManager assets = contextM10378z.getAssets();
                String strSubstring = str.substring(9);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                typefaceCreateFromFile = Typeface.createFromAsset(assets, strSubstring);
                Intrinsics.m34619d(typefaceCreateFromFile);
            } else {
                String path = Uri.parse(str).getPath();
                if (path == null) {
                    throw new C1915a(str);
                }
                File file = new File(path);
                if (file.length() == 0) {
                    throw new CodedException("Font file for " + str2 + " is empty. Make sure the local file path is correctly populated.", null, 2, null);
                }
                typefaceCreateFromFile = Typeface.createFromFile(file);
                Intrinsics.m34619d(typefaceCreateFromFile);
            }
            C9294a.f34888c.m39814c().m39809h(str2, 0, typefaceCreateFromFile);
            C8009E c8009e = this.f6832b;
            Set setX0 = CollectionsKt.m34270X0(C1916b.m7404n(c8009e, C1916b.this));
            setX0.add(str2);
            c8009e.f30725a = CollectionsKt.m34262T0(setX0);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: P6.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C8009E f6833a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C1916b f6834b;

        public d(C8009E c8009e, C1916b c1916b) {
            this.f6833a = c8009e;
            this.f6834b = c1916b;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return C1916b.m7404n(this.f6833a, this.f6834b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final List m7404n(C8009E c8009e, C1916b c1916b) throws IOException {
        List list = (List) c8009e.f30725a;
        if (list != null) {
            return list;
        }
        List listM7406p = c1916b.m7406p();
        c8009e.f30725a = listM7406p;
        return listM7406p;
    }

    /* JADX INFO: renamed from: o */
    private final Context m7405o() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6029j();
    }

    /* JADX INFO: renamed from: p */
    private final List m7406p() throws IOException {
        List listMo34826b;
        AssetManager assets = m7405o().getAssets();
        Regex regex = new Regex("^(.+?)(_bold|_italic|_bold_italic)?\\.(ttf|otf)$");
        Set setM39805d = C9294a.f34888c.m39814c().m39805d();
        String[] list = assets.list("fonts/");
        List listM = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                Intrinsics.m34619d(str);
                MatchResult matchResultM34831b = Regex.m34831b(regex, str, 0, 2, null);
                String str2 = (matchResultM34831b == null || (listMo34826b = matchResultM34831b.mo34826b()) == null) ? null : (String) listMo34826b.get(1);
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            listM = arrayList;
        }
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        Set setZ0 = CollectionsKt.m34274Z0(setM39805d, listM);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setZ0) {
            if (!StringsKt.m34894f0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        Object objM35233b2;
        AbstractC6175g c6182n;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            C8009E c8009e = new C8009E();
            c6741d.m29562r("ExpoFontLoader");
            C8770b[] c8770bArr = new C8770b[0];
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(Object.class);
            Object obj = null;
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(Object.class, c8760s2);
                c8760s = c8760s2;
            }
            c6741d.m29955p().put("getLoadedFonts", new C6186r("getLoadedFonts", c8770bArr, c8760s, new d(c8009e, this)));
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), a.f6829a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
            }
            C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b2 == null) {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), b.f6830a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (!C8208m.m35237f(objM35233b2)) {
                    obj = objM35233b2;
                }
                C8884d c8884dM38013c2 = (C8884d) obj;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr2 = {c8770b, c8770b2};
            c cVar = new c(c8009e);
            if (Intrinsics.m34617b(Unit.class, Integer.TYPE)) {
                c6182n = new C6180l("loadAsync", c8770bArr2, cVar);
            } else if (Intrinsics.m34617b(Unit.class, Boolean.TYPE)) {
                c6182n = new C6176h("loadAsync", c8770bArr2, cVar);
            } else if (Intrinsics.m34617b(Unit.class, Double.TYPE)) {
                c6182n = new C6177i("loadAsync", c8770bArr2, cVar);
            } else if (Intrinsics.m34617b(Unit.class, Float.TYPE)) {
                c6182n = new C6178j("loadAsync", c8770bArr2, cVar);
            } else {
                c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("loadAsync", c8770bArr2, cVar) : new C6187s("loadAsync", c8770bArr2, cVar);
            }
            c6741d.m29950k().put("loadAsync", c6182n);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th3) {
            AbstractC9476a.m40300d();
            throw th3;
        }
    }
}
