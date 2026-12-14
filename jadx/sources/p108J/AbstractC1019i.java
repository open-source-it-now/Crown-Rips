package p108J;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.collection.C3497k;
import androidx.collection.C3503q;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p024C.AbstractC0234m;
import p144M.InterfaceC1450a;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: J.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1019i {

    /* JADX INFO: renamed from: a */
    static final C3497k f3347a = new C3497k(16);

    /* JADX INFO: renamed from: b */
    private static final ExecutorService f3348b = AbstractC1021k.m3925a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c */
    static final Object f3349c = new Object();

    /* JADX INFO: renamed from: d */
    static final C3503q f3350d = new C3503q();

    /* JADX INFO: renamed from: J.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Callable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f3351a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f3352b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C1016f f3353c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f3354d;

        a(String str, Context context, C1016f c1016f, int i10) {
            this.f3351a = str;
            this.f3352b = context;
            this.f3353c = c1016f;
            this.f3354d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return AbstractC1019i.m3899c(this.f3351a, this.f3352b, AbstractC1018h.m3896a(new Object[]{this.f3353c}), this.f3354d);
        }
    }

    /* JADX INFO: renamed from: J.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements InterfaceC1450a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C1011a f3355a;

        b(C1011a c1011a) {
            this.f3355a = c1011a;
        }

        @Override // p144M.InterfaceC1450a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f3355a.m3869b(eVar);
        }
    }

    /* JADX INFO: renamed from: J.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements Callable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f3356a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f3357b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f3358c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f3359d;

        c(String str, Context context, List list, int i10) {
            this.f3356a = str;
            this.f3357b = context;
            this.f3358c = list;
            this.f3359d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return AbstractC1019i.m3899c(this.f3356a, this.f3357b, this.f3358c, this.f3359d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: renamed from: J.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements InterfaceC1450a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f3360a;

        d(String str) {
            this.f3360a = str;
        }

        @Override // p144M.InterfaceC1450a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (AbstractC1019i.f3349c) {
                try {
                    C3503q c3503q = AbstractC1019i.f3350d;
                    ArrayList arrayList = (ArrayList) c3503q.get(this.f3360a);
                    if (arrayList == null) {
                        return;
                    }
                    c3503q.remove(this.f3360a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ((InterfaceC1450a) arrayList.get(i10)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m3897a(List list, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(((C1016f) list.get(i11)).m3889d());
            sb2.append("-");
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    private static int m3898b(AbstractC1020j.a aVar) {
        int i10 = 1;
        if (aVar.m3914e() != 0) {
            return aVar.m3914e() != 1 ? -3 : -2;
        }
        AbstractC1020j.b[] bVarArrM3912c = aVar.m3912c();
        if (bVarArrM3912c != null && bVarArrM3912c.length != 0) {
            i10 = 0;
            for (AbstractC1020j.b bVar : bVarArrM3912c) {
                int iM3917b = bVar.m3917b();
                if (iM3917b != 0) {
                    if (iM3917b < 0) {
                        return -3;
                    }
                    return iM3917b;
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    static e m3899c(String str, Context context, List list, int i10) {
        AbstractC9476a.m40298b("getFontSync");
        try {
            C3497k c3497k = f3347a;
            Typeface typeface = (Typeface) c3497k.get(str);
            if (typeface != null) {
                e eVar = new e(typeface);
                AbstractC9476a.m40300d();
                return eVar;
            }
            try {
                AbstractC1020j.a aVarM3881e = AbstractC1015e.m3881e(context, list, null);
                int iM3898b = m3898b(aVarM3881e);
                if (iM3898b != 0) {
                    e eVar2 = new e(iM3898b);
                    AbstractC9476a.m40300d();
                    return eVar2;
                }
                Typeface typefaceM924c = aVarM3881e.m3915f() ? AbstractC0234m.m924c(context, null, aVarM3881e.m3913d(), i10) : AbstractC0234m.m923b(context, null, aVarM3881e.m3912c(), i10);
                if (typefaceM924c == null) {
                    e eVar3 = new e(-3);
                    AbstractC9476a.m40300d();
                    return eVar3;
                }
                c3497k.put(str, typefaceM924c);
                e eVar4 = new e(typefaceM924c);
                AbstractC9476a.m40300d();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                AbstractC9476a.m40300d();
                return eVar5;
            }
        } catch (Throwable th) {
            AbstractC9476a.m40300d();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    static Typeface m3900d(Context context, List list, int i10, Executor executor, C1011a c1011a) {
        String strM3897a = m3897a(list, i10);
        Typeface typeface = (Typeface) f3347a.get(strM3897a);
        if (typeface != null) {
            c1011a.m3869b(new e(typeface));
            return typeface;
        }
        b bVar = new b(c1011a);
        synchronized (f3349c) {
            try {
                C3503q c3503q = f3350d;
                ArrayList arrayList = (ArrayList) c3503q.get(strM3897a);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                c3503q.put(strM3897a, arrayList2);
                c cVar = new c(strM3897a, context, list, i10);
                if (executor == null) {
                    executor = f3348b;
                }
                AbstractC1021k.m3927c(executor, cVar, new d(strM3897a));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    static Typeface m3901e(Context context, C1016f c1016f, C1011a c1011a, int i10, int i11) {
        String strM3897a = m3897a(AbstractC1018h.m3896a(new Object[]{c1016f}), i10);
        Typeface typeface = (Typeface) f3347a.get(strM3897a);
        if (typeface != null) {
            c1011a.m3869b(new e(typeface));
            return typeface;
        }
        if (i11 == -1) {
            e eVarM3899c = m3899c(strM3897a, context, AbstractC1018h.m3896a(new Object[]{c1016f}), i10);
            c1011a.m3869b(eVarM3899c);
            return eVarM3899c.f3361a;
        }
        try {
            e eVar = (e) AbstractC1021k.m3928d(f3348b, new a(strM3897a, context, c1016f, i10), i11);
            c1011a.m3869b(eVar);
            return eVar.f3361a;
        } catch (InterruptedException unused) {
            c1011a.m3869b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: renamed from: J.i$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e {

        /* JADX INFO: renamed from: a */
        final Typeface f3361a;

        /* JADX INFO: renamed from: b */
        final int f3362b;

        e(int i10) {
            this.f3361a = null;
            this.f3362b = i10;
        }

        /* JADX INFO: renamed from: a */
        boolean m3906a() {
            return this.f3362b == 0;
        }

        e(Typeface typeface) {
            this.f3361a = typeface;
            this.f3362b = 0;
        }
    }
}
