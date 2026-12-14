package p260V7;

import android.content.Context;
import expo.modules.updates.C6360d;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import p188P7.AbstractC1923e;
import p190P9.InterfaceC1956O;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p284X7.C2845a;
import p284X7.C2848d;
import p284X7.C2855k;
import p284X7.InterfaceC2861q;
import p321a8.C3237h;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p573u8.AbstractC9147b;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: V7.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2718u extends AbstractC2707j {

    /* JADX INFO: renamed from: w */
    public static final a f9703w = new a(null);

    /* JADX INFO: renamed from: x */
    private static final String f9704x = C2718u.class.getSimpleName();

    /* JADX INFO: renamed from: t */
    private final C2705h f9705t;

    /* JADX INFO: renamed from: u */
    private final C2079d f9706u;

    /* JADX INFO: renamed from: v */
    private final C2708k f9707v;

    /* JADX INFO: renamed from: V7.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: V7.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9543a extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            Object f9708a;

            /* JADX INFO: renamed from: b */
            Object f9709b;

            /* JADX INFO: renamed from: c */
            Object f9710c;

            /* JADX INFO: renamed from: d */
            /* synthetic */ Object f9711d;

            /* JADX INFO: renamed from: f */
            int f9713f;

            C9543a(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f9711d = obj;
                this.f9713f |= Integer.MIN_VALUE;
                return a.this.m10590c(null, null, null, null, null, null, null, null, this);
            }
        }

        /* JADX INFO: renamed from: V7.u$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class b extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            /* synthetic */ Object f9714a;

            /* JADX INFO: renamed from: c */
            int f9716c;

            b(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f9714a = obj;
                this.f9716c |= Integer.MIN_VALUE;
                return a.this.m10592e(null, null, null, null, null, null, null, null, this);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        /* JADX INFO: renamed from: c */
        public final Object m10590c(Context context, C6360d c6360d, C2766g c2766g, UpdatesDatabase updatesDatabase, C3237h c3237h, File file, C2079d c2079d, AbstractC2720w.c cVar, InterfaceC8486c interfaceC8486c) {
            C9543a c9543a;
            C2766g c2766g2;
            Exception exc;
            C2766g c2766g3;
            UpdatesDatabase updatesDatabase2;
            AbstractC2720w.c cVar2;
            if (interfaceC8486c instanceof C9543a) {
                c9543a = (C9543a) interfaceC8486c;
                int i10 = c9543a.f9713f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c9543a.f9713f = i10 - Integer.MIN_VALUE;
                } else {
                    c9543a = new C9543a(interfaceC8486c);
                }
            } else {
                c9543a = new C9543a(interfaceC8486c);
            }
            C9543a c9543a2 = c9543a;
            Object objM10526o = c9543a2.f9711d;
            Object objE = AbstractC8638b.m37196e();
            int i11 = c9543a2.f9713f;
            boolean z10 = false;
            if (i11 == 0) {
                AbstractC8209n.m35242b(objM10526o);
                if (!c6360d.m27154j()) {
                    return AbstractC7993b.m34579a(false);
                }
                C2848d c2848dM11129b = C2845a.f10201a.m11129b(context, c6360d);
                Intrinsics.m34619d(c2848dM11129b);
                C2079d c2079dMo11138d = c2848dM11129b.mo11138d();
                if (!c3237h.m12559d(cVar, c2079dMo11138d, c2079d, C2855k.f10241a.m11160f(updatesDatabase, c6360d))) {
                    return AbstractC7993b.m34579a(false);
                }
                c2079dMo11138d.m8056p(cVar.m10597b());
                try {
                    c2766g2 = c2766g;
                    try {
                        C2699b c2699b = new C2699b(context, c6360d, c2766g2, updatesDatabase, file, (InterfaceC1956O) null, 32, (DefaultConstructorMarker) null);
                        Function1 function1 = new Function1() { // from class: V7.t
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C2718u.a.m10591d((C2721x) obj);
                            }
                        };
                        c2766g2 = c2766g;
                        c9543a2.f9708a = c2766g2;
                        c9543a2.f9709b = updatesDatabase;
                        c9543a2.f9710c = cVar;
                        c9543a2.f9713f = 1;
                        objM10526o = c2699b.m10526o(function1, c9543a2);
                        if (objM10526o == objE) {
                            return objE;
                        }
                        c2766g3 = c2766g2;
                        updatesDatabase2 = updatesDatabase;
                        cVar2 = cVar;
                    } catch (Exception e10) {
                        e = e10;
                        exc = e;
                        c2766g2.m10733f("Embedded update erroneously null when applying roll back to embedded directive", exc, EnumC2761b.UpdateFailedToLoad);
                    }
                } catch (Exception e11) {
                    e = e11;
                    c2766g2 = c2766g;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar2 = (AbstractC2720w.c) c9543a2.f9710c;
                updatesDatabase2 = (UpdatesDatabase) c9543a2.f9709b;
                c2766g3 = (C2766g) c9543a2.f9708a;
                try {
                    AbstractC8209n.m35242b(objM10526o);
                } catch (Exception e12) {
                    exc = e12;
                    c2766g2 = c2766g3;
                    c2766g2.m10733f("Embedded update erroneously null when applying roll back to embedded directive", exc, EnumC2761b.UpdateFailedToLoad);
                }
            }
            C2079d c2079dM10534b = ((AbstractC2707j.d) objM10526o).m10534b();
            AbstractC1923e abstractC1923eMo27201Q = updatesDatabase2.mo27201Q();
            Intrinsics.m34619d(c2079dM10534b);
            abstractC1923eMo27201Q.m7474v(c2079dM10534b, cVar2.m10597b());
            z10 = true;
            return AbstractC7993b.m34579a(z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final AbstractC2707j.e m10591d(C2721x it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new AbstractC2707j.e(true);
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        /* JADX INFO: renamed from: e */
        public final Object m10592e(Context context, C6360d c6360d, C2766g c2766g, UpdatesDatabase updatesDatabase, C3237h c3237h, File file, C2079d c2079d, AbstractC2707j.d dVar, InterfaceC8486c interfaceC8486c) {
            b bVar;
            if (interfaceC8486c instanceof b) {
                bVar = (b) interfaceC8486c;
                int i10 = bVar.f9716c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f9716c = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(interfaceC8486c);
                }
            } else {
                bVar = new b(interfaceC8486c);
            }
            b bVar2 = bVar;
            Object objM10590c = bVar2.f9714a;
            Object objE = AbstractC8638b.m37196e();
            int i11 = bVar2.f9716c;
            if (i11 == 0) {
                AbstractC8209n.m35242b(objM10590c);
                C2079d c2079dM10534b = dVar.m10534b();
                AbstractC2720w abstractC2720wM10533a = dVar.m10533a();
                if (abstractC2720wM10533a == null || !(abstractC2720wM10533a instanceof AbstractC2720w.c)) {
                    return new C2714q(c2079dM10534b, false);
                }
                bVar2.f9716c = 1;
                objM10590c = m10590c(context, c6360d, c2766g, updatesDatabase, c3237h, file, c2079d, (AbstractC2720w.c) abstractC2720wM10533a, bVar2);
                if (objM10590c == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(objM10590c);
            }
            return new C2714q(null, ((Boolean) objM10590c).booleanValue());
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2718u(Context context, C6360d configuration, C2766g logger, UpdatesDatabase database, C2705h mFileDownloader, File updatesDirectory, C2079d c2079d, C2708k loaderFiles, InterfaceC1956O scope) {
        super(context, configuration, logger, database, updatesDirectory, loaderFiles, scope);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(mFileDownloader, "mFileDownloader");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(loaderFiles, "loaderFiles");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f9705t = mFileDownloader;
        this.f9706u = c2079d;
        this.f9707v = loaderFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m10586x(C2718u c2718u, C2076a c2076a, double d10) {
        c2718u.m10523i(c2076a, d10);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final Unit m10587y(C2718u c2718u, C6360d c6360d, C2076a launchAsset, File destination) throws IOException {
        List listMo11136b;
        Object next;
        Intrinsics.checkNotNullParameter(launchAsset, "launchAsset");
        Intrinsics.checkNotNullParameter(destination, "destination");
        InterfaceC2861q interfaceC2861qM10541e = c2718u.f9707v.m10541e(c2718u.m10524l(), c6360d);
        if (interfaceC2861qM10541e != null && (listMo11136b = interfaceC2861qM10541e.mo11136b()) != null) {
            Iterator it = listMo11136b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m34617b(((C2076a) next).m8016j(), launchAsset.m8016j()));
            C2076a c2076a = (C2076a) next;
            if (c2076a != null) {
                String strM8008b = c2076a.m8008b();
                if (strM8008b == null) {
                    throw new IOException("Embedded launch asset " + launchAsset.m8016j() + " has no APK asset filename");
                }
                InputStream inputStreamOpen = c2718u.m10524l().getAssets().open(strM8008b);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(destination);
                    try {
                        Intrinsics.m34619d(inputStreamOpen);
                        AbstractC9147b.m39311b(inputStreamOpen, fileOutputStream, 0, 2, null);
                        Unit unit = Unit.f30640a;
                        AbstractC9148c.m39313a(fileOutputStream, null);
                        AbstractC9148c.m39313a(inputStreamOpen, null);
                        return Unit.f30640a;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC9148c.m39313a(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC9148c.m39313a(inputStreamOpen, th3);
                        throw th4;
                    }
                }
            }
        }
        throw new IOException("No embedded asset matches launch asset " + launchAsset.m8016j());
    }

    @Override // p260V7.AbstractC2707j
    /* JADX INFO: renamed from: p */
    protected Object mo10455p(final C2076a c2076a, File file, final C6360d c6360d, C2079d c2079d, C2079d c2079d2, InterfaceC8486c interfaceC8486c) throws JSONException {
        return this.f9705t.m10494l(c2076a, file, C2705h.f9524h.m10499a(this.f9706u, c2079d2, c2079d), this.f9706u, c2079d, new Function1() { // from class: V7.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C2718u.m10586x(this.f9699a, c2076a, ((Double) obj).doubleValue());
            }
        }, new Function2() { // from class: V7.s
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C2718u.m10587y(this.f9701a, c6360d, (C2076a) obj, (File) obj2);
            }
        }, interfaceC8486c);
    }

    @Override // p260V7.AbstractC2707j
    /* JADX INFO: renamed from: q */
    protected Object mo10456q(UpdatesDatabase updatesDatabase, C6360d c6360d, InterfaceC8486c interfaceC8486c) {
        InterfaceC2861q interfaceC2861qM10541e = this.f9707v.m10541e(m10524l(), c6360d);
        return this.f9705t.m10496r(C2705h.f9524h.m10500b(updatesDatabase, c6360d, this.f9706u, interfaceC2861qM10541e != null ? interfaceC2861qM10541e.mo11138d() : null), interfaceC8486c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2718u(Context context, C6360d configuration, C2766g logger, UpdatesDatabase database, C2705h fileDownloader, File updatesDirectory, C2079d c2079d, InterfaceC1956O scope) {
        this(context, configuration, logger, database, fileDownloader, updatesDirectory, c2079d, new C2708k(), scope);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(scope, "scope");
    }
}
