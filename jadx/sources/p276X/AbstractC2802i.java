package p276X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p264W.C2743a;
import p264W.C2745c;
import p288Y.AbstractC2895f;
import p288Y.AbstractC2898i;
import p288Y.C2892c;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: X.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2802i {

    /* JADX INFO: renamed from: a */
    private static final Set f9999a = new LinkedHashSet();

    /* JADX INFO: renamed from: X.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f10000a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f10001b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f10002c;

        a(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(C2745c c2745c, AbstractC2895f abstractC2895f, InterfaceC8486c interfaceC8486c) {
            a aVar = new a(interfaceC8486c);
            aVar.f10001b = c2745c;
            aVar.f10002c = abstractC2895f;
            return aVar.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f10000a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            C2745c c2745c = (C2745c) this.f10001b;
            AbstractC2895f abstractC2895f = (AbstractC2895f) this.f10002c;
            Set setKeySet = abstractC2895f.mo11312a().keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC2895f.a) it.next()).m11328a());
            }
            Map mapM10669a = c2745c.m10669a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapM10669a.entrySet()) {
                if (!arrayList.contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            C2892c c2892cM11326d = abstractC2895f.m11326d();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Boolean) {
                    c2892cM11326d.m11319j(AbstractC2898i.m11335a(str), value);
                } else if (value instanceof Float) {
                    c2892cM11326d.m11319j(AbstractC2898i.m11338d(str), value);
                } else if (value instanceof Integer) {
                    c2892cM11326d.m11319j(AbstractC2898i.m11339e(str), value);
                } else if (value instanceof Long) {
                    c2892cM11326d.m11319j(AbstractC2898i.m11340f(str), value);
                } else if (value instanceof String) {
                    c2892cM11326d.m11319j(AbstractC2898i.m11341g(str), value);
                } else if (value instanceof Set) {
                    AbstractC2895f.a aVarM11342h = AbstractC2898i.m11342h(str);
                    Intrinsics.m34620e(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    c2892cM11326d.m11319j(aVarM11342h, (Set) value);
                }
            }
            return c2892cM11326d.m11327e();
        }
    }

    /* JADX INFO: renamed from: X.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f10003a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f10004b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Set f10005c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set set, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f10005c = set;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC2895f abstractC2895f, InterfaceC8486c interfaceC8486c) {
            return ((b) create(abstractC2895f, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            b bVar = new b(this.f10005c, interfaceC8486c);
            bVar.f10004b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f10003a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            Set setKeySet = ((AbstractC2895f) this.f10004b).mo11312a().keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC2895f.a) it.next()).m11328a());
            }
            boolean z10 = true;
            if (this.f10005c != AbstractC2802i.m10896c()) {
                Set set = this.f10005c;
                if (set == null || !set.isEmpty()) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                        }
                    }
                    z10 = false;
                } else {
                    z10 = false;
                }
            }
            return AbstractC7993b.m34579a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C2743a m10894a(Context context, String sharedPreferencesName, Set keysToMigrate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        return keysToMigrate == f9999a ? new C2743a(context, sharedPreferencesName, null, m10898e(keysToMigrate), m10897d(), 4, null) : new C2743a(context, sharedPreferencesName, keysToMigrate, m10898e(keysToMigrate), m10897d());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C2743a m10895b(Context context, String str, Set set, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            set = f9999a;
        }
        return m10894a(context, str, set);
    }

    /* JADX INFO: renamed from: c */
    public static final Set m10896c() {
        return f9999a;
    }

    /* JADX INFO: renamed from: d */
    private static final InterfaceC9350n m10897d() {
        return new a(null);
    }

    /* JADX INFO: renamed from: e */
    private static final Function2 m10898e(Set set) {
        return new b(set, null);
    }
}
