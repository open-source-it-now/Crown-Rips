package p320a7;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.facebook.react.AbstractActivityC4776p;
import com.facebook.react.C5015w;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.WorkletRuntimeInstaller;
import expo.modules.kotlin.views.C6303b;
import expo.modules.kotlin.views.C6321t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.reflect.InterfaceC8075o;
import kotlin.text.StringsKt;
import p190P9.AbstractC1951L0;
import p190P9.AbstractC2003i;
import p190P9.AbstractC2005j;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p259V6.C2688p;
import p259V6.InterfaceC2691s;
import p345c7.AbstractC4086i;
import p357d7.C6024e;
import p357d7.C6028i;
import p370e7.AbstractC6175g;
import p370e7.C6174f;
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
import p421i7.C6854l;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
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
import p596w7.AbstractC9302b;
import p596w7.C9301a;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: a7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m34231d2 = {"La7/a;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "Landroid/content/Context;", "n", "()Landroid/content/Context;", "context", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C3226a extends AbstractC6740c {

    /* JADX INFO: renamed from: a7.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f11477a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ long f11479c;

        /* JADX INFO: renamed from: a7.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9550a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f11480a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C3226a f11481b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ long f11482c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9550a(C3226a c3226a, long j10, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f11481b = c3226a;
                this.f11482c = j10;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new C9550a(this.f11481b, this.f11482c, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((C9550a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f11480a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                this.f11481b.mo29572a().m10349E().m35383h(this.f11482c);
                return Unit.f30640a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j10, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f11479c = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C3226a.this.new a(this.f11479c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f11477a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                AbstractC1951L0 abstractC1951L0M7740c = C1995f0.m7740c();
                C9550a c9550a = new C9550a(C3226a.this, this.f11479c, null);
                this.f11477a = 1;
                if (AbstractC2003i.m7749g(abstractC1951L0M7740c, c9550a, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: a7.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function2 {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m12522a(Object[] objArr, InterfaceC2691s promise) throws C6028i {
            C5015w c5015wM20725E;
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Activity activityM10348D = C3226a.this.mo29572a().m10348D();
            AbstractActivityC4776p abstractActivityC4776p = activityM10348D instanceof AbstractActivityC4776p ? (AbstractActivityC4776p) activityM10348D : null;
            if (abstractActivityC4776p == null || (c5015wM20725E = abstractActivityC4776p.m20725E()) == null) {
                return;
            }
            c5015wM20725E.m21991s();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C6028i {
            m12522a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: a7.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f11484a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: a7.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function1 {
        public d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C6028i {
            C5015w c5015wM20725E;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Activity activityM10348D = C3226a.this.mo29572a().m10348D();
            AbstractActivityC4776p abstractActivityC4776p = activityM10348D instanceof AbstractActivityC4776p ? (AbstractActivityC4776p) activityM10348D : null;
            if (abstractActivityC4776p != null && (c5015wM20725E = abstractActivityC4776p.m20725E()) != null) {
                c5015wM20725E.m21991s();
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: a7.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final e f11486a = new e();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: a7.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final f f11487a = new f();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: a7.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C9301a {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            String str = (String) objArr[1];
            String str2 = (String) obj;
            try {
                UUID uuidFromString = UUID.fromString(str);
                Intrinsics.m34619d(uuidFromString);
                return AbstractC9302b.m39840b(uuidFromString, str2).toString();
            } catch (IllegalArgumentException unused) {
                throw new C9301a(str);
            }
        }
    }

    /* JADX INFO: renamed from: a7.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final h f11488a = new h();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: a7.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final i f11489a = new i();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: a7.a$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements Function1 {
        public j() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            String[] strArrM26977a;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            String str = (String) objArr[1];
            C2688p c2688pM10427l = C3226a.this.mo29572a().m10345A().m10427l((String) obj);
            LinkedHashMap linkedHashMap = null;
            if (c2688pM10427l == null) {
                return null;
            }
            Map mapM29586h = c2688pM10427l.m10410e().m29586h();
            if (str == null) {
                str = "DEFAULT_MODULE_VIEW";
            }
            C6321t c6321t = (C6321t) mapM29586h.get(str);
            if (c6321t == null) {
                return null;
            }
            Set setKeySet = c6321t.m27011g().keySet();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(setKeySet, 10)), 16));
            for (Object obj2 : setKeySet) {
                linkedHashMap2.put(obj2, Boolean.TRUE);
            }
            C6303b c6303bM27007c = c6321t.m27007c();
            if (c6303bM27007c != null && (strArrM26977a = c6303bM27007c.m26977a()) != null) {
                linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(strArrM26977a.length), 16));
                for (String str2 : strArrM26977a) {
                    Pair pairM35247a = AbstractC8213r.m35247a(AbstractC4086i.m18480a(str2), AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", str2)));
                    linkedHashMap.put(pairM35247a.m34239c(), pairM35247a.m34240d());
                }
            }
            return AbstractC7944L.m34336l(AbstractC8213r.m35247a("validAttributes", linkedHashMap2), AbstractC8213r.m35247a("directEventTypes", linkedHashMap));
        }
    }

    /* JADX INFO: renamed from: a7.a$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final k f11491a = new k();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(JavaScriptObject.class);
        }
    }

    /* JADX INFO: renamed from: a7.a$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l implements Function1 {
        public l() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            long jM26907a = WorkletRuntimeInstaller.INSTANCE.m26907a((JavaScriptObject) objArr[0]);
            if (jM26907a == 0) {
                throw new IllegalStateException("Couldn't resolve the worklets UI runtime from the provided holder. Make sure `react-native-worklets` is installed and rebuild the app.");
            }
            AbstractC2005j.m7751b(null, C3226a.this.new a(jM26907a, null), 1, null);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: a7.a$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return UUID.randomUUID().toString();
        }
    }

    /* JADX INFO: renamed from: a7.a$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            List listSplit$default = StringsKt.split$default((CharSequence) CollectionsKt.m34288j0(StringsKt.split$default("57.0.26", new String[]{"-"}, false, 0, 6, null)), new String[]{"."}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
            }
            return AbstractC7944L.m34336l(AbstractC8213r.m35247a("version", "57.0.26"), AbstractC8213r.m35247a("major", Integer.valueOf(((Number) arrayList.get(0)).intValue())), AbstractC8213r.m35247a("minor", Integer.valueOf(((Number) arrayList.get(1)).intValue())), AbstractC8213r.m35247a("patch", Integer.valueOf(((Number) arrayList.get(2)).intValue())));
        }
    }

    /* JADX INFO: renamed from: a7.a$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class o implements Function1 {
        public o() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Uri.fromFile(C3226a.this.m12521n().getCacheDir()) + "/";
        }
    }

    /* JADX INFO: renamed from: a7.a$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class p implements Function1 {
        public p() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Uri.fromFile(C3226a.this.m12521n().getFilesDir()) + "/";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final Context m12521n() throws C6024e {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6024e();
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        Object objM35233b2;
        Object objM35233b3;
        Object objM35233b4;
        Object objM35233b5;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        Object objM35233b6;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            C6854l c6854l = new C6854l("expoModulesCoreVersion");
            C8770b[] c8770bArr = new C8770b[0];
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(Map.class);
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Map.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(Map.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(Map.class, c8760s2);
                c8760s = c8760s2;
            }
            c6854l.m29975b(new C6186r("get", c8770bArr, c8760s, new n()));
            c6741d.m29954o().put("expoModulesCoreVersion", c6854l);
            C6854l c6854l2 = new C6854l("cacheDir");
            C8770b[] c8770bArr2 = new C8770b[0];
            C8760S c8760s3 = (C8760S) c8762u.m37531a().get(String.class);
            if (c8760s3 == null) {
                InterfaceC8749G interfaceC8749GM37529a2 = AbstractC8761T.m37529a(String.class);
                if (interfaceC8749GM37529a2 == null) {
                    interfaceC8749GM37529a2 = AbstractC8761T.m37530b(String.class, null);
                }
                C8760S c8760s4 = new C8760S(interfaceC8749GM37529a2);
                c8762u.m37531a().put(String.class, c8760s4);
                c8760s3 = c8760s4;
            }
            c6854l2.m29975b(new C6186r("get", c8770bArr2, c8760s3, new o()));
            c6741d.m29954o().put("cacheDir", c6854l2);
            C6854l c6854l3 = new C6854l("documentsDir");
            C8770b[] c8770bArr3 = new C8770b[0];
            C8760S c8760s5 = (C8760S) c8762u.m37531a().get(String.class);
            if (c8760s5 == null) {
                InterfaceC8749G interfaceC8749GM37529a3 = AbstractC8761T.m37529a(String.class);
                if (interfaceC8749GM37529a3 == null) {
                    interfaceC8749GM37529a3 = AbstractC8761T.m37530b(String.class, null);
                }
                C8760S c8760s6 = new C8760S(interfaceC8749GM37529a3);
                c8762u.m37531a().put(String.class, c8760s6);
                c8760s5 = c8760s6;
            }
            c6854l3.m29975b(new C6186r("get", c8770bArr3, c8760s5, new p()));
            c6741d.m29954o().put("documentsDir", c6854l3);
            C8770b[] c8770bArr4 = new C8770b[0];
            C8760S c8760s7 = (C8760S) c8762u.m37531a().get(Object.class);
            if (c8760s7 == null) {
                InterfaceC8749G interfaceC8749GM37529a4 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a4 == null) {
                    interfaceC8749GM37529a4 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s8 = new C8760S(interfaceC8749GM37529a4);
                c8762u.m37531a().put(Object.class, c8760s8);
                c8760s7 = c8760s8;
            }
            c6741d.m29955p().put("uuidv4", new C6186r("uuidv4", c8770bArr4, c8760s7, new m()));
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), e.f11486a));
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
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), f.f11487a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr5 = {c8770b, c8770b2};
            C8762U c8762u2 = C8762U.f32813a;
            C8760S c8760s9 = (C8760S) c8762u2.m37531a().get(String.class);
            if (c8760s9 == null) {
                InterfaceC8749G interfaceC8749GM37529a5 = AbstractC8761T.m37529a(String.class);
                if (interfaceC8749GM37529a5 == null) {
                    interfaceC8749GM37529a5 = AbstractC8761T.m37530b(String.class, null);
                }
                C8760S c8760s10 = new C8760S(interfaceC8749GM37529a5);
                c8762u2.m37531a().put(String.class, c8760s10);
                c8760s9 = c8760s10;
            }
            c6741d.m29955p().put("uuidv5", new C6186r("uuidv5", c8770bArr5, c8760s9, new g()));
            InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
            C8770b c8770b3 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b3 == null) {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), h.f11488a));
                } catch (Throwable th3) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = null;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b3 = new C8770b(c8884dM38013c3, interfaceC8764WM29952m2);
            }
            C8770b c8770b4 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b4 == null) {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), i.f11489a));
                } catch (Throwable th4) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th4));
                }
                if (C8208m.m35237f(objM35233b4)) {
                    objM35233b4 = null;
                }
                C8884d c8884dM38013c4 = (C8884d) objM35233b4;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b4 = new C8770b(c8884dM38013c4, interfaceC8764WM29952m2);
            }
            C8770b[] c8770bArr6 = {c8770b3, c8770b4};
            C8762U c8762u3 = C8762U.f32813a;
            C8760S c8760s11 = (C8760S) c8762u3.m37531a().get(Map.class);
            if (c8760s11 == null) {
                InterfaceC8749G interfaceC8749GM37529a6 = AbstractC8761T.m37529a(Map.class);
                if (interfaceC8749GM37529a6 == null) {
                    interfaceC8749GM37529a6 = AbstractC8761T.m37530b(Map.class, null);
                }
                C8760S c8760s12 = new C8760S(interfaceC8749GM37529a6);
                c8762u3.m37531a().put(Map.class, c8760s12);
                c8760s11 = c8760s12;
            }
            c6741d.m29955p().put("getViewConfig", new C6186r("getViewConfig", c8770bArr6, c8760s11, new j()));
            if (Intrinsics.m34617b(String.class, InterfaceC2691s.class)) {
                c6174f = new C6174f("reloadAppAsync", new C8770b[0], new b());
            } else {
                InterfaceC8764W interfaceC8764WM29952m3 = c6741d.m29952m();
                C8770b c8770b5 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b5 == null) {
                    try {
                        C8208m.a aVar9 = C8208m.f31136b;
                        objM35233b5 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), c.f11484a));
                    } catch (Throwable th5) {
                        C8208m.a aVar10 = C8208m.f31136b;
                        objM35233b5 = C8208m.m35233b(AbstractC8209n.m35241a(th5));
                    }
                    if (C8208m.m35237f(objM35233b5)) {
                        objM35233b5 = null;
                    }
                    C8884d c8884dM38013c5 = (C8884d) objM35233b5;
                    if (c8884dM38013c5 == null) {
                        c8884dM38013c5 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                    }
                    c8770b5 = new C8770b(c8884dM38013c5, interfaceC8764WM29952m3);
                }
                C8770b[] c8770bArr7 = {c8770b5};
                d dVar = new d();
                if (Intrinsics.m34617b(Unit.class, Integer.TYPE)) {
                    c6182n = new C6180l("reloadAppAsync", c8770bArr7, dVar);
                } else if (Intrinsics.m34617b(Unit.class, Boolean.TYPE)) {
                    c6182n = new C6176h("reloadAppAsync", c8770bArr7, dVar);
                } else if (Intrinsics.m34617b(Unit.class, Double.TYPE)) {
                    c6182n = new C6177i("reloadAppAsync", c8770bArr7, dVar);
                } else if (Intrinsics.m34617b(Unit.class, Float.TYPE)) {
                    c6182n = new C6178j("reloadAppAsync", c8770bArr7, dVar);
                } else {
                    c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("reloadAppAsync", c8770bArr7, dVar) : new C6187s("reloadAppAsync", c8770bArr7, dVar);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("reloadAppAsync", c6174f);
            InterfaceC8764W interfaceC8764WM29952m4 = c6741d.m29952m();
            C8770b c8770b6 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(JavaScriptObject.class), Boolean.FALSE));
            if (c8770b6 == null) {
                try {
                    C8208m.a aVar11 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(JavaScriptObject.class, false, null)), k.f11491a));
                } catch (Throwable th6) {
                    C8208m.a aVar12 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(AbstractC8209n.m35241a(th6));
                }
                if (C8208m.m35237f(objM35233b6)) {
                    objM35233b6 = null;
                }
                C8884d c8884dM38013c6 = (C8884d) objM35233b6;
                if (c8884dM38013c6 == null) {
                    c8884dM38013c6 = AbstractC8887g.m38013c(C8010F.m34609l(JavaScriptObject.class));
                }
                c8770b6 = new C8770b(c8884dM38013c6, interfaceC8764WM29952m4);
            }
            C8770b[] c8770bArr8 = {c8770b6};
            C8762U c8762u4 = C8762U.f32813a;
            C8760S c8760s13 = (C8760S) c8762u4.m37531a().get(Unit.class);
            if (c8760s13 == null) {
                InterfaceC8749G interfaceC8749GM37529a7 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a7 == null) {
                    interfaceC8749GM37529a7 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s14 = new C8760S(interfaceC8749GM37529a7);
                c8762u4.m37531a().put(Unit.class, c8760s14);
                c8760s13 = c8760s14;
            }
            c6741d.m29955p().put("installOnUIRuntime", new C6186r("installOnUIRuntime", c8770bArr8, c8760s13, new l()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th7) {
            AbstractC9476a.m40300d();
            throw th7;
        }
    }
}
