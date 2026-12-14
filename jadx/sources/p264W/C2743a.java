package p264W;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p240U.InterfaceC2426g;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: W.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2743a implements InterfaceC2426g {

    /* JADX INFO: renamed from: a */
    private final Function2 f9769a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC9350n f9770b;

    /* JADX INFO: renamed from: c */
    private final Context f9771c;

    /* JADX INFO: renamed from: d */
    private final String f9772d;

    /* JADX INFO: renamed from: e */
    private final Lazy f9773e;

    /* JADX INFO: renamed from: f */
    private final Set f9774f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: W.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f9775a;

        a(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, InterfaceC8486c interfaceC8486c) {
            return ((a) create(obj, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new a(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f9775a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            return AbstractC7993b.m34579a(true);
        }
    }

    /* JADX INFO: renamed from: W.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f9776a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f9777b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str) {
            super(0);
            this.f9776a = context;
            this.f9777b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.f9776a.getSharedPreferences(this.f9777b, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    /* JADX INFO: renamed from: W.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f9778a = new c();

        private c() {
        }

        /* JADX INFO: renamed from: a */
        public static final boolean m10667a(Context context, String name) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    /* JADX INFO: renamed from: W.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f9779a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f9780b;

        /* JADX INFO: renamed from: d */
        int f9782d;

        d(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9780b = obj;
            this.f9782d |= Integer.MIN_VALUE;
            return C2743a.this.mo9384b(null, this);
        }
    }

    private C2743a(Function0 function0, Set set, Function2 function2, InterfaceC9350n interfaceC9350n, Context context, String str) {
        this.f9769a = function2;
        this.f9770b = interfaceC9350n;
        this.f9771c = context;
        this.f9772d = str;
        this.f9773e = AbstractC8202g.m35228a(function0);
        this.f9774f = set == AbstractC2744b.m10668a() ? null : CollectionsKt.m34270X0(set);
    }

    /* JADX INFO: renamed from: d */
    private final void m10663d(Context context, String str) {
        c.m10667a(context, str);
    }

    /* JADX INFO: renamed from: e */
    private final SharedPreferences m10664e() {
        return (SharedPreferences) this.f9773e.getValue();
    }

    @Override // p240U.InterfaceC2426g
    /* JADX INFO: renamed from: a */
    public Object mo9383a(Object obj, InterfaceC8486c interfaceC8486c) {
        return this.f9770b.mo741k(new C2745c(m10664e(), this.f9774f), obj, interfaceC8486c);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p240U.InterfaceC2426g
    /* JADX INFO: renamed from: b */
    public Object mo9384b(Object obj, InterfaceC8486c interfaceC8486c) {
        d dVar;
        if (interfaceC8486c instanceof d) {
            dVar = (d) interfaceC8486c;
            int i10 = dVar.f9782d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f9782d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC8486c);
            }
        } else {
            dVar = new d(interfaceC8486c);
        }
        Object objInvoke = dVar.f9780b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = dVar.f9782d;
        boolean z10 = true;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objInvoke);
            Function2 function2 = this.f9769a;
            dVar.f9779a = this;
            dVar.f9782d = 1;
            objInvoke = function2.invoke(obj, dVar);
            if (objInvoke == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C2743a) dVar.f9779a;
            AbstractC8209n.m35242b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return AbstractC7993b.m34579a(false);
        }
        Set set = this.f9774f;
        if (set == null) {
            Map<String, ?> all = this.m10664e().getAll();
            Intrinsics.checkNotNullExpressionValue(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z10 = false;
            }
        } else {
            SharedPreferences sharedPreferencesM10664e = this.m10664e();
            if (set == null || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (sharedPreferencesM10664e.contains((String) it.next())) {
                    }
                }
                z10 = false;
            } else {
                z10 = false;
            }
        }
        return AbstractC7993b.m34579a(z10);
    }

    @Override // p240U.InterfaceC2426g
    /* JADX INFO: renamed from: c */
    public Object mo9385c(InterfaceC8486c interfaceC8486c) throws IOException {
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = m10664e().edit();
        Set set = this.f9774f;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (m10664e().getAll().isEmpty() && (context = this.f9771c) != null && (str = this.f9772d) != null) {
            m10663d(context, str);
        }
        Set set2 = this.f9774f;
        if (set2 != null) {
            set2.clear();
        }
        return Unit.f30640a;
    }

    public /* synthetic */ C2743a(Context context, String str, Set set, Function2 function2, InterfaceC9350n interfaceC9350n, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i10 & 4) != 0 ? AbstractC2744b.m10668a() : set, (i10 & 8) != 0 ? new a(null) : function2, interfaceC9350n);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2743a(Context context, String sharedPreferencesName, Set keysToMigrate, Function2 shouldRunMigration, InterfaceC9350n migrate) {
        this(new b(context, sharedPreferencesName), keysToMigrate, shouldRunMigration, migrate, context, sharedPreferencesName);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        Intrinsics.checkNotNullParameter(shouldRunMigration, "shouldRunMigration");
        Intrinsics.checkNotNullParameter(migrate, "migrate");
    }
}
