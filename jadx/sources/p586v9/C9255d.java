package p586v9;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9255d {

    /* JADX INFO: renamed from: c */
    public static final a f34785c;

    /* JADX INFO: renamed from: d */
    private static int f34786d;

    /* JADX INFO: renamed from: e */
    private static final int f34787e;

    /* JADX INFO: renamed from: f */
    private static final int f34788f;

    /* JADX INFO: renamed from: g */
    private static final int f34789g;

    /* JADX INFO: renamed from: h */
    private static final int f34790h;

    /* JADX INFO: renamed from: i */
    private static final int f34791i;

    /* JADX INFO: renamed from: j */
    private static final int f34792j;

    /* JADX INFO: renamed from: k */
    private static final int f34793k;

    /* JADX INFO: renamed from: l */
    private static final int f34794l;

    /* JADX INFO: renamed from: m */
    private static final int f34795m;

    /* JADX INFO: renamed from: n */
    private static final int f34796n;

    /* JADX INFO: renamed from: o */
    public static final C9255d f34797o;

    /* JADX INFO: renamed from: p */
    public static final C9255d f34798p;

    /* JADX INFO: renamed from: q */
    public static final C9255d f34799q;

    /* JADX INFO: renamed from: r */
    public static final C9255d f34800r;

    /* JADX INFO: renamed from: s */
    public static final C9255d f34801s;

    /* JADX INFO: renamed from: t */
    public static final C9255d f34802t;

    /* JADX INFO: renamed from: u */
    public static final C9255d f34803u;

    /* JADX INFO: renamed from: v */
    public static final C9255d f34804v;

    /* JADX INFO: renamed from: w */
    public static final C9255d f34805w;

    /* JADX INFO: renamed from: x */
    public static final C9255d f34806x;

    /* JADX INFO: renamed from: y */
    private static final List f34807y;

    /* JADX INFO: renamed from: z */
    private static final List f34808z;

    /* JADX INFO: renamed from: a */
    private final List f34809a;

    /* JADX INFO: renamed from: b */
    private final int f34810b;

    /* JADX INFO: renamed from: v9.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: v9.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static final class C9649a {

            /* JADX INFO: renamed from: a */
            private final int f34811a;

            /* JADX INFO: renamed from: b */
            private final String f34812b;

            public C9649a(int i10, String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.f34811a = i10;
                this.f34812b = name;
            }

            /* JADX INFO: renamed from: a */
            public final int m39723a() {
                return this.f34811a;
            }

            /* JADX INFO: renamed from: b */
            public final String m39724b() {
                return this.f34812b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public final int m39714j() {
            int i10 = C9255d.f34786d;
            C9255d.f34786d <<= 1;
            return i10;
        }

        /* JADX INFO: renamed from: b */
        public final int m39715b() {
            return C9255d.f34793k;
        }

        /* JADX INFO: renamed from: c */
        public final int m39716c() {
            return C9255d.f34794l;
        }

        /* JADX INFO: renamed from: d */
        public final int m39717d() {
            return C9255d.f34791i;
        }

        /* JADX INFO: renamed from: e */
        public final int m39718e() {
            return C9255d.f34787e;
        }

        /* JADX INFO: renamed from: f */
        public final int m39719f() {
            return C9255d.f34790h;
        }

        /* JADX INFO: renamed from: g */
        public final int m39720g() {
            return C9255d.f34788f;
        }

        /* JADX INFO: renamed from: h */
        public final int m39721h() {
            return C9255d.f34789g;
        }

        /* JADX INFO: renamed from: i */
        public final int m39722i() {
            return C9255d.f34792j;
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a.C9649a c9649a;
        a.C9649a c9649a2;
        a aVar = new a(null);
        f34785c = aVar;
        f34786d = 1;
        int iM39714j = aVar.m39714j();
        f34787e = iM39714j;
        int iM39714j2 = aVar.m39714j();
        f34788f = iM39714j2;
        int iM39714j3 = aVar.m39714j();
        f34789g = iM39714j3;
        int iM39714j4 = aVar.m39714j();
        f34790h = iM39714j4;
        int iM39714j5 = aVar.m39714j();
        f34791i = iM39714j5;
        int iM39714j6 = aVar.m39714j();
        f34792j = iM39714j6;
        int iM39714j7 = aVar.m39714j() - 1;
        f34793k = iM39714j7;
        int i10 = iM39714j | iM39714j2 | iM39714j3;
        f34794l = i10;
        int i11 = iM39714j2 | iM39714j5 | iM39714j6;
        f34795m = i11;
        int i12 = iM39714j5 | iM39714j6;
        f34796n = i12;
        int i13 = 2;
        f34797o = new C9255d(iM39714j7, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f34798p = new C9255d(i12, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f34799q = new C9255d(iM39714j, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f34800r = new C9255d(iM39714j2, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f34801s = new C9255d(iM39714j3, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f34802t = new C9255d(i10, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f34803u = new C9255d(iM39714j4, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f34804v = new C9255d(iM39714j5, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f34805w = new C9255d(iM39714j6, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f34806x = new C9255d(i11, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        Field[] fields = C9255d.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields, "getFields(...)");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            C9255d c9255d = obj instanceof C9255d ? (C9255d) obj : null;
            if (c9255d != null) {
                int i14 = c9255d.f34810b;
                String name = field2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                c9649a2 = new a.C9649a(i14, name);
            } else {
                c9649a2 = null;
            }
            if (c9649a2 != null) {
                arrayList2.add(c9649a2);
            }
        }
        f34807y = arrayList2;
        Field[] fields2 = C9255d.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (Intrinsics.m34617b(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            Intrinsics.m34620e(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                c9649a = new a.C9649a(iIntValue, name2);
            } else {
                c9649a = null;
            }
            if (c9649a != null) {
                arrayList5.add(c9649a);
            }
        }
        f34808z = arrayList5;
    }

    public C9255d(int i10, List excludes) {
        Intrinsics.checkNotNullParameter(excludes, "excludes");
        this.f34809a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i10 &= ~((AbstractC9254c) it.next()).mo39698a();
        }
        this.f34810b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m39709a(int i10) {
        return (this.f34810b & i10) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m34617b(C9255d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        C9255d c9255d = (C9255d) obj;
        return Intrinsics.m34617b(this.f34809a, c9255d.f34809a) && this.f34810b == c9255d.f34810b;
    }

    public int hashCode() {
        return (this.f34809a.hashCode() * 31) + this.f34810b;
    }

    /* JADX INFO: renamed from: l */
    public final List m39710l() {
        return this.f34809a;
    }

    /* JADX INFO: renamed from: m */
    public final int m39711m() {
        return this.f34810b;
    }

    /* JADX INFO: renamed from: n */
    public final C9255d m39712n(int i10) {
        int i11 = i10 & this.f34810b;
        if (i11 == 0) {
            return null;
        }
        return new C9255d(i11, this.f34809a);
    }

    public String toString() {
        Object next;
        Iterator it = f34807y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.C9649a) next).m39723a() != this.f34810b);
        a.C9649a c9649a = (a.C9649a) next;
        String strM39724b = c9649a != null ? c9649a.m39724b() : null;
        if (strM39724b == null) {
            List<a.C9649a> list = f34808z;
            ArrayList arrayList = new ArrayList();
            for (a.C9649a c9649a2 : list) {
                String strM39724b2 = m39709a(c9649a2.m39723a()) ? c9649a2.m39724b() : null;
                if (strM39724b2 != null) {
                    arrayList.add(strM39724b2);
                }
            }
            strM39724b = CollectionsKt.m34297s0(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strM39724b + ", " + this.f34809a + ')';
    }

    public /* synthetic */ C9255d(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? CollectionsKt.m34527m() : list);
    }
}
