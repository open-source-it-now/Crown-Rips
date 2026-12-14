package p081G8;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8013I;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0815i implements InterfaceC0814h {

    /* JADX INFO: renamed from: e */
    public static final d f2671e = new d(null);

    /* JADX INFO: renamed from: a */
    private final Member f2672a;

    /* JADX INFO: renamed from: b */
    private final Type f2673b;

    /* JADX INFO: renamed from: c */
    private final Class f2674c;

    /* JADX INFO: renamed from: d */
    private final List f2675d;

    /* JADX INFO: renamed from: G8.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0815i implements InterfaceC0813g {

        /* JADX INFO: renamed from: f */
        private final Object f2676f;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Constructor constructor, Object obj) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : AbstractC7967j.m34417m(genericParameterTypes, 1, genericParameterTypes.length - 1)), null);
            this.f2676f = obj;
        }

        @Override // p081G8.InterfaceC0814h
        public Object call(Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            mo3232d(args);
            Constructor constructor = (Constructor) mo3207b();
            C8013I c8013i = new C8013I(3);
            c8013i.m34612a(this.f2676f);
            c8013i.m34613b(args);
            c8013i.m34612a(null);
            return constructor.newInstance(c8013i.m34615d(new Object[c8013i.m34614c()]));
        }
    }

    /* JADX INFO: renamed from: G8.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC0815i {
        /* JADX WARN: Illegal instructions before constructor call */
        public b(Constructor constructor) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : AbstractC7967j.m34417m(genericParameterTypes, 0, genericParameterTypes.length - 1)), null);
        }

        @Override // p081G8.InterfaceC0814h
        public Object call(Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            mo3232d(args);
            Constructor constructor = (Constructor) mo3207b();
            C8013I c8013i = new C8013I(2);
            c8013i.m34613b(args);
            c8013i.m34612a(null);
            return constructor.newInstance(c8013i.m34615d(new Object[c8013i.m34614c()]));
        }
    }

    /* JADX INFO: renamed from: G8.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC0815i implements InterfaceC0813g {

        /* JADX INFO: renamed from: f */
        private final Object f2677f;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Constructor constructor, Object obj) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, genericParameterTypes, null);
            this.f2677f = obj;
        }

        @Override // p081G8.InterfaceC0814h
        public Object call(Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            mo3232d(args);
            Constructor constructor = (Constructor) mo3207b();
            C8013I c8013i = new C8013I(2);
            c8013i.m34612a(this.f2677f);
            c8013i.m34613b(args);
            return constructor.newInstance(c8013i.m34615d(new Object[c8013i.m34614c()]));
        }
    }

    /* JADX INFO: renamed from: G8.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    /* JADX INFO: renamed from: G8.i$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends AbstractC0815i {
        /* JADX WARN: Illegal instructions before constructor call */
        public e(Constructor constructor) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            Class declaringClass2 = constructor.getDeclaringClass();
            Class<?> declaringClass3 = declaringClass2.getDeclaringClass();
            Class<?> cls = (declaringClass3 == null || Modifier.isStatic(declaringClass2.getModifiers())) ? null : declaringClass3;
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, cls, genericParameterTypes, null);
        }

        @Override // p081G8.InterfaceC0814h
        public Object call(Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            mo3232d(args);
            return ((Constructor) mo3207b()).newInstance(Arrays.copyOf(args, args.length));
        }
    }

    /* JADX INFO: renamed from: G8.i$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class f extends AbstractC0815i {

        /* JADX INFO: renamed from: G8.i$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends f implements InterfaceC0813g {

            /* JADX INFO: renamed from: f */
            private final Object f2678f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, Object obj) {
                super(field, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
                this.f2678f = obj;
            }

            @Override // p081G8.AbstractC0815i.f, p081G8.InterfaceC0814h
            public Object call(Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                mo3232d(args);
                return ((Field) mo3207b()).get(this.f2678f);
            }
        }

        /* JADX INFO: renamed from: G8.i$f$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends f implements InterfaceC0813g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Field field) {
                super(field, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        /* JADX INFO: renamed from: G8.i$f$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Field field) {
                super(field, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        /* JADX INFO: renamed from: G8.i$f$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class d extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Field field) {
                super(field, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }

            @Override // p081G8.AbstractC0815i
            /* JADX INFO: renamed from: d */
            public void mo3232d(Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                super.mo3232d(args);
                m3233e(AbstractC7967j.m34446H(args));
            }
        }

        /* JADX INFO: renamed from: G8.i$f$e */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class e extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Field field) {
                super(field, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        public /* synthetic */ f(Field field, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z10);
        }

        @Override // p081G8.InterfaceC0814h
        public Object call(Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            mo3232d(args);
            return ((Field) mo3207b()).get(m3234f() != null ? AbstractC7967j.m34444G(args) : null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private f(Field field, boolean z10) {
            Type genericType = field.getGenericType();
            Intrinsics.checkNotNullExpressionValue(genericType, "getGenericType(...)");
            super(field, genericType, z10 ? field.getDeclaringClass() : null, new Type[0], null);
        }
    }

    /* JADX INFO: renamed from: G8.i$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class g extends AbstractC0815i {

        /* JADX INFO: renamed from: f */
        private final boolean f2679f;

        /* JADX INFO: renamed from: G8.i$g$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends g implements InterfaceC0813g {

            /* JADX INFO: renamed from: g */
            private final Object f2680g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, boolean z10, Object obj) {
                super(field, z10, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
                this.f2680g = obj;
            }

            @Override // p081G8.AbstractC0815i.g, p081G8.InterfaceC0814h
            public Object call(Object[] args) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(args, "args");
                mo3232d(args);
                ((Field) mo3207b()).set(this.f2680g, AbstractC7967j.m34444G(args));
                return Unit.f30640a;
            }
        }

        /* JADX INFO: renamed from: G8.i$g$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends g implements InterfaceC0813g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Field field, boolean z10) {
                super(field, z10, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }

            @Override // p081G8.AbstractC0815i.g, p081G8.InterfaceC0814h
            public Object call(Object[] args) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(args, "args");
                mo3232d(args);
                ((Field) mo3207b()).set(null, AbstractC7967j.m34499o0(args));
                return Unit.f30640a;
            }
        }

        /* JADX INFO: renamed from: G8.i$g$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Field field, boolean z10) {
                super(field, z10, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        /* JADX INFO: renamed from: G8.i$g$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class d extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Field field, boolean z10) {
                super(field, z10, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }

            @Override // p081G8.AbstractC0815i.g, p081G8.AbstractC0815i
            /* JADX INFO: renamed from: d */
            public void mo3232d(Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                super.mo3232d(args);
                m3233e(AbstractC7967j.m34446H(args));
            }
        }

        /* JADX INFO: renamed from: G8.i$g$e */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class e extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Field field, boolean z10) {
                super(field, z10, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        public /* synthetic */ g(Field field, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z10, z11);
        }

        @Override // p081G8.InterfaceC0814h
        public Object call(Object[] args) throws IllegalAccessException {
            Intrinsics.checkNotNullParameter(args, "args");
            mo3232d(args);
            ((Field) mo3207b()).set(m3234f() != null ? AbstractC7967j.m34444G(args) : null, AbstractC7967j.m34499o0(args));
            return Unit.f30640a;
        }

        @Override // p081G8.AbstractC0815i
        /* JADX INFO: renamed from: d */
        public void mo3232d(Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            super.mo3232d(args);
            if (this.f2679f && AbstractC7967j.m34499o0(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private g(Field field, boolean z10, boolean z11) {
            Class TYPE = Void.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            super(field, TYPE, z11 ? field.getDeclaringClass() : null, new Type[]{field.getGenericType()}, null);
            this.f2679f = z10;
        }
    }

    /* JADX INFO: renamed from: G8.i$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class h extends AbstractC0815i {

        /* JADX INFO: renamed from: f */
        private final boolean f2681f;

        /* JADX INFO: renamed from: G8.i$h$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends h implements InterfaceC0813g {

            /* JADX INFO: renamed from: g */
            private final Object f2682g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method, Object obj) {
                super(method, false, null, 4, null);
                Intrinsics.checkNotNullParameter(method, "method");
                this.f2682g = obj;
            }

            @Override // p081G8.InterfaceC0814h
            public Object call(Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                mo3232d(args);
                return m3235g(this.f2682g, args);
            }
        }

        /* JADX INFO: renamed from: G8.i$h$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends h implements InterfaceC0813g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Method method) {
                super(method, false, null, 4, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // p081G8.InterfaceC0814h
            public Object call(Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                mo3232d(args);
                return m3235g(null, args);
            }
        }

        /* JADX INFO: renamed from: G8.i$h$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c extends h implements InterfaceC0813g {

            /* JADX INFO: renamed from: g */
            private final boolean f2683g;

            /* JADX INFO: renamed from: h */
            private final Object f2684h;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(Method method, boolean z10, Object obj) {
                Intrinsics.checkNotNullParameter(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : AbstractC7967j.m34417m(genericParameterTypes, 1, genericParameterTypes.length)), null);
                this.f2683g = z10;
                this.f2684h = obj;
            }

            @Override // p081G8.InterfaceC0814h
            public Object call(Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                mo3232d(args);
                C8013I c8013i = new C8013I(2);
                c8013i.m34612a(this.f2684h);
                c8013i.m34613b(args);
                return m3235g(null, c8013i.m34615d(new Object[c8013i.m34614c()]));
            }

            /* JADX INFO: renamed from: h */
            public final Object m3236h() {
                return this.f2684h;
            }

            /* JADX INFO: renamed from: i */
            public final boolean m3237i() {
                return this.f2683g;
            }
        }

        /* JADX INFO: renamed from: G8.i$h$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class d extends h implements InterfaceC0813g {

            /* JADX INFO: renamed from: g */
            private final Object[] f2685g;

            /* JADX WARN: Illegal instructions before constructor call */
            public d(Method method, Object[] boundReceiverComponents) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(boundReceiverComponents, "boundReceiverComponents");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) AbstractC7967j.m34438D(genericParameterTypes, boundReceiverComponents.length).toArray(new Type[0]), null);
                this.f2685g = boundReceiverComponents;
            }

            @Override // p081G8.InterfaceC0814h
            public Object call(Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                mo3232d(args);
                C8013I c8013i = new C8013I(2);
                c8013i.m34613b(this.f2685g);
                c8013i.m34613b(args);
                return m3235g(null, c8013i.m34615d(new Object[c8013i.m34614c()]));
            }

            /* JADX INFO: renamed from: h */
            public final Object[] m3238h() {
                return this.f2685g;
            }

            /* JADX INFO: renamed from: i */
            public final int m3239i() {
                return this.f2685g.length;
            }
        }

        /* JADX INFO: renamed from: G8.i$h$e */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class e extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Method method) {
                super(method, false, null, 6, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // p081G8.InterfaceC0814h
            public Object call(Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                mo3232d(args);
                return m3235g(args[0], args.length <= 1 ? new Object[0] : AbstractC7967j.m34417m(args, 1, args.length));
            }
        }

        /* JADX INFO: renamed from: G8.i$h$f */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class f extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Method method) {
                super(method, true, null, 4, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // p081G8.InterfaceC0814h
            public Object call(Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                mo3232d(args);
                m3233e(AbstractC7967j.m34446H(args));
                return m3235g(null, args.length <= 1 ? new Object[0] : AbstractC7967j.m34417m(args, 1, args.length));
            }
        }

        /* JADX INFO: renamed from: G8.i$h$g */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class g extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(Method method) {
                super(method, false, null, 6, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // p081G8.InterfaceC0814h
            public Object call(Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                mo3232d(args);
                return m3235g(null, args);
            }
        }

        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, z10, typeArr);
        }

        /* JADX INFO: renamed from: g */
        protected final Object m3235g(Object obj, Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return this.f2681f ? Unit.f30640a : ((Method) mo3207b()).invoke(obj, Arrays.copyOf(args, args.length));
        }

        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, (i10 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z10, (i10 & 4) != 0 ? method.getGenericParameterTypes() : typeArr, null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private h(Method method, boolean z10, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            Intrinsics.checkNotNullExpressionValue(genericReturnType, "getGenericReturnType(...)");
            super(method, genericReturnType, z10 ? method.getDeclaringClass() : null, typeArr, null);
            this.f2681f = Intrinsics.m34617b(getReturnType(), Void.TYPE);
        }
    }

    public /* synthetic */ AbstractC0815i(Member member, Type type, Class cls, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(member, type, cls, typeArr);
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: a */
    public List mo3206a() {
        return this.f2675d;
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: b */
    public final Member mo3207b() {
        return this.f2672a;
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: c */
    public boolean mo3208c() {
        return InterfaceC0814h.a.m3231b(this);
    }

    /* JADX INFO: renamed from: d */
    public void mo3232d(Object[] objArr) {
        InterfaceC0814h.a.m3230a(this, objArr);
    }

    /* JADX INFO: renamed from: e */
    protected final void m3233e(Object obj) {
        if (obj == null || !this.f2672a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    /* JADX INFO: renamed from: f */
    public final Class m3234f() {
        return this.f2674c;
    }

    @Override // p081G8.InterfaceC0814h
    public final Type getReturnType() {
        return this.f2673b;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0027  */
    private AbstractC0815i(Member member, Type type, Class cls, Type[] typeArr) {
        List listI0;
        this.f2672a = member;
        this.f2673b = type;
        this.f2674c = cls;
        if (cls != null) {
            C8013I c8013i = new C8013I(2);
            c8013i.m34612a(cls);
            c8013i.m34613b(typeArr);
            listI0 = CollectionsKt.m34530p(c8013i.m34615d(new Type[c8013i.m34614c()]));
            listI0 = listI0 == null ? AbstractC7967j.m34449I0(typeArr) : listI0;
        }
        this.f2675d = listI0;
    }
}
