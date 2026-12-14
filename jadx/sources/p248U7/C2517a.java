package p248U7;

import android.content.Context;
import android.net.Uri;
import expo.modules.updates.C6360d;
import expo.modules.updates.C6374g;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p188P7.AbstractC1919a;
import p188P7.AbstractC1923e;
import p190P9.AbstractC1994f;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1956O;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p212R7.EnumC2168b;
import p260V7.C2705h;
import p260V7.C2708k;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p284X7.C2845a;
import p284X7.C2848d;
import p284X7.C2855k;
import p321a8.C3237h;
import p346c8.C4088a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: U7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2517a implements InterfaceC2518b {

    /* JADX INFO: renamed from: p */
    public static final a f8914p = new a(null);

    /* JADX INFO: renamed from: q */
    private static final String f8915q = C2517a.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final Context f8916a;

    /* JADX INFO: renamed from: b */
    private final C6360d f8917b;

    /* JADX INFO: renamed from: c */
    private final File f8918c;

    /* JADX INFO: renamed from: d */
    private final C2705h f8919d;

    /* JADX INFO: renamed from: e */
    private final C3237h f8920e;

    /* JADX INFO: renamed from: f */
    private final C2766g f8921f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC1956O f8922g;

    /* JADX INFO: renamed from: h */
    private final boolean f8923h;

    /* JADX INFO: renamed from: i */
    private final C2708k f8924i;

    /* JADX INFO: renamed from: j */
    private C2079d f8925j;

    /* JADX INFO: renamed from: k */
    private String f8926k;

    /* JADX INFO: renamed from: l */
    private String f8927l;

    /* JADX INFO: renamed from: m */
    private Map f8928m;

    /* JADX INFO: renamed from: n */
    private Exception f8929n;

    /* JADX INFO: renamed from: o */
    private boolean f8930o;

    /* JADX INFO: renamed from: U7.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: U7.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8931a;

        /* JADX INFO: renamed from: b */
        Object f8932b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f8933c;

        /* JADX INFO: renamed from: e */
        int f8935e;

        b(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8933c = obj;
            this.f8935e |= Integer.MIN_VALUE;
            return C2517a.this.m9782g(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: U7.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8936a;

        /* JADX INFO: renamed from: b */
        Object f8937b;

        /* JADX INFO: renamed from: c */
        Object f8938c;

        /* JADX INFO: renamed from: d */
        Object f8939d;

        /* JADX INFO: renamed from: e */
        /* synthetic */ Object f8940e;

        /* JADX INFO: renamed from: i */
        int f8942i;

        c(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8940e = obj;
            this.f8942i |= Integer.MIN_VALUE;
            return C2517a.this.m9784i(null, this);
        }
    }

    /* JADX INFO: renamed from: U7.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8943a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C2076a f8945c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ UpdatesDatabase f8946d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C2848d f8947e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ JSONObject f8948f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C2076a c2076a, UpdatesDatabase updatesDatabase, C2848d c2848d, JSONObject jSONObject, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f8945c = c2076a;
            this.f8946d = updatesDatabase;
            this.f8947e = c2848d;
            this.f8948f = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C2517a.this.new d(this.f8945c, this.f8946d, this.f8947e, this.f8948f, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((d) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            d dVar;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8943a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                C2517a c2517a = C2517a.this;
                C2076a c2076a = this.f8945c;
                UpdatesDatabase updatesDatabase = this.f8946d;
                C2848d c2848d = this.f8947e;
                JSONObject jSONObject = this.f8948f;
                this.f8943a = 1;
                dVar = this;
                obj = c2517a.m9782g(c2076a, updatesDatabase, c2848d, jSONObject, dVar);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                dVar = this;
            }
            return new Pair(dVar.f8945c, (File) obj);
        }
    }

    public C2517a(Context context, C6360d configuration, File updatesDirectory, C2705h fileDownloader, C3237h selectionPolicy, C2766g logger, InterfaceC1956O scope, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(selectionPolicy, "selectionPolicy");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f8916a = context;
        this.f8917b = configuration;
        this.f8918c = updatesDirectory;
        this.f8919d = fileDownloader;
        this.f8920e = selectionPolicy;
        this.f8921f = logger;
        this.f8922g = scope;
        this.f8923h = z10;
        this.f8924i = new C2708k();
    }

    /* JADX INFO: renamed from: a */
    private final Map m9776a() {
        List<C2076a> listM;
        C2848d c2848dM11129b = C2845a.f10201a.m11129b(this.f8916a, this.f8917b);
        if (c2848dM11129b == null || (listM = c2848dM11129b.mo11136b()) == null) {
            listM = CollectionsKt.m34527m();
        }
        C2766g.m10726k(this.f8921f, "embeddedAssetFileMap: embeddedAssets count = " + listM.size(), null, 2, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C2076a c2076a : listM) {
            if (!c2076a.m8026t()) {
                if (this.f8923h) {
                    String strM27264c = C6374g.f24218a.m27264c(c2076a);
                    c2076a.m8001F(strM27264c);
                    File file = new File(this.f8918c, strM27264c);
                    if (!file.exists()) {
                        this.f8924i.m10537a(c2076a, file, this.f8916a);
                    }
                    if (file.exists()) {
                        linkedHashMap.put(c2076a, Uri.fromFile(file).toString());
                        C2766g.m10726k(this.f8921f, "embeddedAssetFileMap: " + c2076a.m8016j() + "," + c2076a.m8024r() + " => " + linkedHashMap.get(c2076a), null, 2, null);
                    } else {
                        Exception exc = new Exception("Missing embedded asset");
                        this.f8921f.m10733f("embeddedAssetFileMap: no file for " + c2076a.m8016j() + "," + c2076a.m8024r(), exc, EnumC2761b.AssetsFailedToLoad);
                    }
                } else {
                    String strM18487a = C4088a.f16794a.m18487a(c2076a);
                    if (strM18487a != null) {
                        c2076a.m8001F(strM18487a);
                        linkedHashMap.put(c2076a, strM18487a);
                        C2766g.m10726k(this.f8921f, "embeddedAssetFileMap: " + c2076a.m8016j() + "," + c2076a.m8024r() + " => " + linkedHashMap.get(c2076a), null, 2, null);
                    } else {
                        Exception exc2 = new Exception("Missing embedded asset");
                        this.f8921f.m10733f("embeddedAssetFileMap: no file for " + c2076a.m8016j() + "," + c2076a.m8024r(), exc2, EnumC2761b.AssetsFailedToLoad);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    @Override // p248U7.InterfaceC2518b
    /* JADX INFO: renamed from: b */
    public String mo9777b() {
        return this.f8926k;
    }

    @Override // p248U7.InterfaceC2518b
    /* JADX INFO: renamed from: c */
    public String mo9778c() {
        return this.f8927l;
    }

    @Override // p248U7.InterfaceC2518b
    /* JADX INFO: renamed from: d */
    public C2079d mo9779d() {
        return this.f8925j;
    }

    @Override // p248U7.InterfaceC2518b
    /* JADX INFO: renamed from: e */
    public Map mo9780e() {
        return this.f8928m;
    }

    @Override // p248U7.InterfaceC2518b
    /* JADX INFO: renamed from: f */
    public boolean mo9781f() {
        return mo9780e() == null;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0108  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: g */
    public final Object m9782g(C2076a c2076a, UpdatesDatabase updatesDatabase, C2848d c2848d, JSONObject jSONObject, InterfaceC8486c interfaceC8486c) {
        b bVar;
        C2076a c2076a2;
        UpdatesDatabase updatesDatabase2;
        C2076a c2076a3;
        if (interfaceC8486c instanceof b) {
            bVar = (b) interfaceC8486c;
            int i10 = bVar.f8935e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f8935e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC8486c);
            }
        } else {
            bVar = new b(interfaceC8486c);
        }
        b bVar2 = bVar;
        Object objM10477m = bVar2.f8933c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = bVar2.f8935e;
        File file = null;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objM10477m);
            File file2 = this.f8918c;
            String strM8019m = c2076a.m8019m();
            if (strM8019m == null) {
                strM8019m = "";
            }
            File file3 = new File(file2, strM8019m);
            boolean zExists = file3.exists();
            if (!zExists && c2848d != null) {
                Iterator it = c2848d.mo11136b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c2076a3 = null;
                        break;
                    }
                    c2076a3 = (C2076a) it.next();
                    if (c2076a3.m8016j() != null && Intrinsics.m34617b(c2076a3.m8016j(), c2076a.m8016j())) {
                        break;
                    }
                }
                if (c2076a3 != null) {
                    try {
                        if (Arrays.equals(this.f8924i.m10537a(c2076a3, file3, this.f8916a), c2076a.m8012f())) {
                            zExists = true;
                        }
                    } catch (Exception e10) {
                        this.f8921f.m10733f("Failed to copy matching embedded asset", e10, EnumC2761b.AssetsFailedToLoad);
                    }
                }
            }
            if (zExists) {
                return file3;
            }
            try {
                C2705h c2705h = this.f8919d;
                File file4 = this.f8918c;
                C2079d c2079dMo9779d = mo9779d();
                bVar2.f8931a = c2076a;
                updatesDatabase2 = updatesDatabase;
                bVar2.f8932b = updatesDatabase2;
                bVar2.f8935e = 1;
                objM10477m = C2705h.m10477m(c2705h, c2076a, file4, jSONObject, c2079dMo9779d, null, null, null, bVar2, 96, null);
                if (objM10477m == objE) {
                    return objE;
                }
                c2076a2 = c2076a;
            } catch (Exception e11) {
                e = e11;
                c2076a2 = c2076a;
                this.f8921f.m10733f("Failed to load asset from disk or network", e, EnumC2761b.AssetsFailedToLoad);
                if (c2076a2.m8026t()) {
                    this.f8929n = e;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            UpdatesDatabase updatesDatabase3 = (UpdatesDatabase) bVar2.f8932b;
            c2076a2 = (C2076a) bVar2.f8931a;
            try {
                AbstractC8209n.m35242b(objM10477m);
                updatesDatabase2 = updatesDatabase3;
            } catch (Exception e12) {
                e = e12;
                this.f8921f.m10733f("Failed to load asset from disk or network", e, EnumC2761b.AssetsFailedToLoad);
                if (c2076a2.m8026t()) {
                    this.f8929n = e;
                }
            }
        }
        C2705h.a aVar = (C2705h.a) objM10477m;
        updatesDatabase2.mo27199O().mo7432q(aVar.m10497a());
        File file5 = this.f8918c;
        String strM8019m2 = aVar.m10497a().m8019m();
        Intrinsics.m34619d(strM8019m2);
        File file6 = new File(file5, strM8019m2);
        if (file6.exists()) {
            file = file6;
        }
        return file;
    }

    /* JADX INFO: renamed from: h */
    public final Object m9783h(UpdatesDatabase updatesDatabase, InterfaceC8486c interfaceC8486c) {
        C2079d c2079dMo11138d;
        C2079d c2079dMo11138d2;
        List<C2079d> listM7465m = updatesDatabase.mo27201Q().m7465m(this.f8917b.m27163s());
        C2848d c2848dM11130c = C2845a.f10201a.m11130c(this.f8916a, this.f8917b);
        ArrayList arrayList = new ArrayList();
        for (C2079d c2079d : listM7465m) {
            if (c2079d.m8053m() == EnumC2168b.EMBEDDED) {
                if (!Intrinsics.m34617b((c2848dM11130c == null || (c2079dMo11138d2 = c2848dM11130c.mo11138d()) == null) ? null : c2079dMo11138d2.m8044d(), c2079d.m8044d())) {
                }
            }
            if (!this.f8917b.m27154j()) {
                if (Intrinsics.m34617b((c2848dM11130c == null || (c2079dMo11138d = c2848dM11130c.mo11138d()) == null) ? null : c2079dMo11138d.m8044d(), c2079d.m8044d())) {
                }
            }
            if (c2079d.m8053m() == EnumC2168b.DEVELOPMENT || updatesDatabase.mo27201Q().m7462j(c2079d.m8044d()) != null) {
                arrayList.add(c2079d);
            } else {
                C2766g.m10730q(this.f8921f, "Skipping launchable update with no launch asset. Debug info: " + c2079d.m8041a(), null, 2, null);
            }
        }
        return this.f8920e.m12556a(arrayList, C2855k.f10241a.m11160f(updatesDatabase, this.f8917b));
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x013c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0162  */
    /* JADX WARN: Code duplicated, block: B:67:0x018e  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x0219  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:92:0x021e  */
    /* JADX INFO: renamed from: i */
    public final Object m9784i(UpdatesDatabase updatesDatabase, InterfaceC8486c interfaceC8486c) {
        c cVar;
        Object obj;
        UpdatesDatabase updatesDatabase2;
        C2517a c2517a;
        String str;
        JSONObject jSONObject;
        C2848d c2848d;
        UpdatesDatabase updatesDatabase3;
        C2076a c2076a;
        List listMo11136b;
        Object next;
        String strM8008b;
        Exception exc;
        Map mapM9776a;
        ArrayList arrayList;
        Map map;
        Map map2;
        String strM8019m;
        C2076a c2076a2;
        File file;
        C2517a c2517a2 = this;
        if (interfaceC8486c instanceof c) {
            cVar = (c) interfaceC8486c;
            int i10 = cVar.f8942i;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f8942i = i10 - Integer.MIN_VALUE;
            } else {
                cVar = c2517a2.new c(interfaceC8486c);
            }
        } else {
            cVar = c2517a2.new c(interfaceC8486c);
        }
        c cVar2 = cVar;
        Object objM7734a = cVar2.f8940e;
        Object objE = AbstractC8638b.m37196e();
        int i11 = cVar2.f8942i;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objM7734a);
            if (c2517a2.f8930o) {
                throw new AssertionError("DatabaseLauncher has already started. Create a new instance in order to launch a new version.");
            }
            c2517a2.f8930o = true;
            cVar2.f8936a = updatesDatabase;
            cVar2.f8937b = c2517a2;
            cVar2.f8942i = 1;
            Object objM9783h = c2517a2.m9783h(updatesDatabase, cVar2);
            if (objM9783h != objE) {
                obj = objM9783h;
                updatesDatabase2 = updatesDatabase;
                c2517a = c2517a2;
            }
            return objE;
        }
        if (i11 == 1) {
            c2517a = (C2517a) cVar2.f8937b;
            UpdatesDatabase updatesDatabase4 = (UpdatesDatabase) cVar2.f8936a;
            AbstractC8209n.m35242b(objM7734a);
            obj = objM7734a;
            updatesDatabase2 = updatesDatabase4;
        } else {
            if (i11 == 2) {
                JSONObject jSONObject2 = (JSONObject) cVar2.f8939d;
                C2848d c2848d2 = (C2848d) cVar2.f8938c;
                C2076a c2076a3 = (C2076a) cVar2.f8937b;
                UpdatesDatabase updatesDatabase5 = (UpdatesDatabase) cVar2.f8936a;
                AbstractC8209n.m35242b(objM7734a);
                c2076a = c2076a3;
                jSONObject = jSONObject2;
                c2848d = c2848d2;
                updatesDatabase3 = updatesDatabase5;
                if (objM7734a != null) {
                    exc = c2517a2.f8929n;
                    if (exc != null) {
                        throw exc;
                    }
                    throw new Exception("Launch asset file was null after download attempt");
                }
                c2517a2.f8926k = objM7734a.toString();
                AbstractC1919a abstractC1919aMo27199O = updatesDatabase3.mo27199O();
                C2079d c2079dMo9779d = c2517a2.mo9779d();
                Intrinsics.m34619d(c2079dMo9779d);
                List<C2076a> listMo7424i = abstractC1919aMo27199O.mo7424i(c2079dMo9779d.m8044d());
                mapM9776a = c2517a2.m9776a();
                arrayList = new ArrayList();
                for (C2076a c2076a4 : listMo7424i) {
                    if (c2076a4.m8015i() != c2076a.m8015i() && (strM8019m = c2076a4.m8019m()) != null) {
                        if (C4088a.f16794a.m18490e(strM8019m)) {
                            mapM9776a.put(c2076a4, strM8019m);
                        } else {
                            C2517a c2517a3 = c2517a2;
                            c2517a2 = c2517a3;
                            AbstractC7993b.m34579a(arrayList.add(AbstractC2007k.m7753b(c2517a2.f8922g, null, null, c2517a3.new d(c2076a4, updatesDatabase3, c2848d, jSONObject, null), 3, null)));
                        }
                    }
                }
                cVar2.f8936a = mapM9776a;
                cVar2.f8937b = mapM9776a;
                cVar2.f8938c = c2517a2;
                cVar2.f8939d = null;
                cVar2.f8942i = 3;
                objM7734a = AbstractC1994f.m7734a(arrayList, cVar2);
                if (objM7734a != objE) {
                    map = mapM9776a;
                    map2 = map;
                }
                return objE;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2517a2 = (C2517a) cVar2.f8938c;
            map = (Map) cVar2.f8937b;
            map2 = (Map) cVar2.f8936a;
            AbstractC8209n.m35242b(objM7734a);
        }
        for (Pair pair : (Iterable) objM7734a) {
            c2076a2 = (C2076a) pair.getFirst();
            file = (File) pair.getSecond();
            if (file != null) {
                map.put(c2076a2, Uri.fromFile(file).toString());
            }
        }
        c2517a2.f8928m = map2;
        return Unit.f30640a;
        c2517a.f8925j = (C2079d) obj;
        if (c2517a2.mo9779d() == null) {
            throw new Exception("No launchable update was found. If this is a generic app, ensure expo-updates is configured correctly.");
        }
        AbstractC1923e abstractC1923eMo27201Q = updatesDatabase2.mo27201Q();
        C2079d c2079dMo9779d2 = c2517a2.mo9779d();
        Intrinsics.m34619d(c2079dMo9779d2);
        abstractC1923eMo27201Q.m7469q(c2079dMo9779d2);
        C2079d c2079dMo9779d3 = c2517a2.mo9779d();
        Intrinsics.m34619d(c2079dMo9779d3);
        if (c2079dMo9779d3.m8053m() == EnumC2168b.DEVELOPMENT) {
            return Unit.f30640a;
        }
        AbstractC1923e abstractC1923eMo27201Q2 = updatesDatabase2.mo27201Q();
        C2079d c2079dMo9779d4 = c2517a2.mo9779d();
        Intrinsics.m34619d(c2079dMo9779d4);
        C2076a c2076aM7462j = abstractC1923eMo27201Q2.m7462j(c2079dMo9779d4.m8044d());
        if (c2076aM7462j == null) {
            C2079d c2079dMo9779d5 = c2517a2.mo9779d();
            Intrinsics.m34619d(c2079dMo9779d5);
            throw new Exception("Launch asset not found for update. The update row has no launch asset; an interrupted registration in an older version of expo-updates can leave an update in this state, and it is replaced once a newer update is downloaded. Debug info: " + c2079dMo9779d5.m8041a());
        }
        if (c2076aM7462j.m8019m() == null) {
            C2079d c2079dMo9779d6 = c2517a2.mo9779d();
            Intrinsics.m34619d(c2079dMo9779d6);
            throw new Exception("Launch asset relative path should not be null. Debug info: " + c2079dMo9779d6.m8041a());
        }
        C2848d c2848dM11129b = C2845a.f10201a.m11129b(c2517a2.f8916a, c2517a2.f8917b);
        JSONObject jSONObjectM10499a = C2705h.f9524h.m10499a(c2517a2.mo9779d(), c2848dM11129b != null ? c2848dM11129b.mo11138d() : null, null);
        if (c2517a2.f8923h || c2848dM11129b == null || (listMo11136b = c2848dM11129b.mo11136b()) == null) {
            str = null;
        } else {
            Iterator it = listMo11136b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m34617b(((C2076a) next).m8016j(), c2076aM7462j.m8016j()));
            C2076a c2076a5 = (C2076a) next;
            if (c2076a5 == null || (strM8008b = c2076a5.m8008b()) == null) {
                str = null;
            } else {
                str = "assets://" + strM8008b;
            }
        }
        if (str == null) {
            cVar2.f8936a = updatesDatabase2;
            cVar2.f8937b = c2076aM7462j;
            cVar2.f8938c = c2848dM11129b;
            cVar2.f8939d = jSONObjectM10499a;
            cVar2.f8942i = 2;
            Object objM9782g = c2517a2.m9782g(c2076aM7462j, updatesDatabase2, c2848dM11129b, jSONObjectM10499a, cVar2);
            if (objM9782g != objE) {
                c2076a = c2076aM7462j;
                jSONObject = jSONObjectM10499a;
                c2848d = c2848dM11129b;
                updatesDatabase3 = updatesDatabase2;
                objM7734a = objM9782g;
            }
            return objE;
        }
        jSONObject = jSONObjectM10499a;
        c2848d = c2848dM11129b;
        updatesDatabase3 = updatesDatabase2;
        objM7734a = str;
        c2076a = c2076aM7462j;
        if (objM7734a != null) {
            exc = c2517a2.f8929n;
            if (exc != null) {
                throw exc;
            }
            throw new Exception("Launch asset file was null after download attempt");
        }
        c2517a2.f8926k = objM7734a.toString();
        AbstractC1919a abstractC1919aMo27199O2 = updatesDatabase3.mo27199O();
        C2079d c2079dMo9779d7 = c2517a2.mo9779d();
        Intrinsics.m34619d(c2079dMo9779d7);
        List<C2076a> listMo7424i2 = abstractC1919aMo27199O2.mo7424i(c2079dMo9779d7.m8044d());
        mapM9776a = c2517a2.m9776a();
        arrayList = new ArrayList();
        while (r14.hasNext()) {
            if (c2076a4.m8015i() != c2076a.m8015i()) {
                if (C4088a.f16794a.m18490e(strM8019m)) {
                    C2517a c2517a4 = c2517a2;
                    c2517a2 = c2517a4;
                    AbstractC7993b.m34579a(arrayList.add(AbstractC2007k.m7753b(c2517a2.f8922g, null, null, c2517a4.new d(c2076a4, updatesDatabase3, c2848d, jSONObject, null), 3, null)));
                } else {
                    mapM9776a.put(c2076a4, strM8019m);
                }
            }
        }
        cVar2.f8936a = mapM9776a;
        cVar2.f8937b = mapM9776a;
        cVar2.f8938c = c2517a2;
        cVar2.f8939d = null;
        cVar2.f8942i = 3;
        objM7734a = AbstractC1994f.m7734a(arrayList, cVar2);
        if (objM7734a != objE) {
            map = mapM9776a;
            map2 = map;
            while (r2.hasNext()) {
                c2076a2 = (C2076a) pair.getFirst();
                file = (File) pair.getSecond();
                if (file != null) {
                    map.put(c2076a2, Uri.fromFile(file).toString());
                }
            }
            c2517a2.f8928m = map2;
            return Unit.f30640a;
        }
        return objE;
    }

    public /* synthetic */ C2517a(Context context, C6360d c6360d, File file, C2705h c2705h, C3237h c3237h, C2766g c2766g, InterfaceC1956O interfaceC1956O, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, c6360d, file, c2705h, c3237h, c2766g, interfaceC1956O, (i10 & 128) != 0 ? false : z10);
    }
}
