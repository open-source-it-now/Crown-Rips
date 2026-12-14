package p081G8;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p213R8.AbstractC2182f;
import p462l8.C8199d;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: G8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0807a implements InterfaceC0814h {

    /* JADX INFO: renamed from: a */
    private final Class f2647a;

    /* JADX INFO: renamed from: b */
    private final List f2648b;

    /* JADX INFO: renamed from: c */
    private final a f2649c;

    /* JADX INFO: renamed from: d */
    private final List f2650d;

    /* JADX INFO: renamed from: e */
    private final List f2651e;

    /* JADX INFO: renamed from: f */
    private final List f2652f;

    /* JADX INFO: renamed from: g */
    private final List f2653g;

    /* JADX INFO: renamed from: G8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        CALL_BY_NAME,
        POSITIONAL_CALL;


        /* JADX INFO: renamed from: d */
        private static final /* synthetic */ EnumEntries f2657d = AbstractC8800a.m37687a(m3211a());
    }

    /* JADX INFO: renamed from: G8.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        JAVA,
        KOTLIN;


        /* JADX INFO: renamed from: d */
        private static final /* synthetic */ EnumEntries f2661d = AbstractC8800a.m37687a(m3212a());
    }

    public C0807a(Class jClass, List parameterNames, a callMode, b origin, List methods) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(parameterNames, "parameterNames");
        Intrinsics.checkNotNullParameter(callMode, "callMode");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(methods, "methods");
        this.f2647a = jClass;
        this.f2648b = parameterNames;
        this.f2649c = callMode;
        this.f2650d = methods;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(methods, 10));
        Iterator it = methods.iterator();
        while (it.hasNext()) {
            arrayList.add(((Method) it.next()).getGenericReturnType());
        }
        this.f2651e = arrayList;
        List list = this.f2650d;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            Intrinsics.m34619d(returnType);
            Class<?> clsM8282k = AbstractC2182f.m8282k(returnType);
            if (clsM8282k != null) {
                returnType = clsM8282k;
            }
            arrayList2.add(returnType);
        }
        this.f2652f = arrayList2;
        List list2 = this.f2650d;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Method) it3.next()).getDefaultValue());
        }
        this.f2653g = arrayList3;
        if (this.f2649c == a.POSITIONAL_CALL && origin == b.JAVA && !CollectionsKt.m34304z0(this.f2648b, "value").isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: a */
    public List mo3206a() {
        return this.f2651e;
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ Member mo3207b() {
        return (Member) m3210e();
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: c */
    public boolean mo3208c() {
        return InterfaceC0814h.a.m3231b(this);
    }

    @Override // p081G8.InterfaceC0814h
    public Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        m3209d(args);
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Object obj = args[i10];
            int i12 = i11 + 1;
            Object objM3229q = (obj == null && this.f2649c == a.CALL_BY_NAME) ? this.f2653g.get(i11) : AbstractC0812f.m3229q(obj, (Class) this.f2652f.get(i11));
            if (objM3229q == null) {
                AbstractC0812f.m3228p(i11, (String) this.f2648b.get(i11), (Class) this.f2652f.get(i11));
                throw new C8199d();
            }
            arrayList.add(objM3229q);
            i10++;
            i11 = i12;
        }
        return AbstractC0812f.m3219g(this.f2647a, AbstractC7944L.m34342r(CollectionsKt.m34282d1(this.f2648b, arrayList)), this.f2650d);
    }

    /* JADX INFO: renamed from: d */
    public void m3209d(Object[] objArr) {
        InterfaceC0814h.a.m3230a(this, objArr);
    }

    /* JADX INFO: renamed from: e */
    public Void m3210e() {
        return null;
    }

    @Override // p081G8.InterfaceC0814h
    public Type getReturnType() {
        return this.f2647a;
    }

    public /* synthetic */ C0807a(Class cls, List list, a aVar, b bVar, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 16) != 0) {
            list2 = new ArrayList(CollectionsKt.m34538x(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                list2.add(cls.getDeclaredMethod((String) it.next(), null));
            }
        }
        this(cls, list, aVar, bVar, list2);
    }
}
