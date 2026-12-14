package p069F8;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p010A9.C0056N;
import p010A9.C0074m;
import p010A9.InterfaceC0080s;
import p141L8.AbstractC1423t;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1409m;
import p213R8.AbstractC2182f;
import p249U8.C2527H;
import p359d9.C6074r;
import p386f9.C6508c;
import p386f9.C6520o;
import p410h9.AbstractC6771f;
import p410h9.C6773h;
import p410h9.InterfaceC6769d;
import p423i9.AbstractC6878a;
import p436j9.AbstractC7798d;
import p436j9.C7802h;
import p449k9.C7923g;
import p474m9.AbstractC8296i;

/* JADX INFO: renamed from: F8.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0731p {

    /* JADX INFO: renamed from: F8.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0731p {

        /* JADX INFO: renamed from: a */
        private final Field f2356a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Field field) {
            super(null);
            Intrinsics.checkNotNullParameter(field, "field");
            this.f2356a = field;
        }

        @Override // p069F8.AbstractC0731p
        /* JADX INFO: renamed from: a */
        public String mo2947a() {
            StringBuilder sb2 = new StringBuilder();
            String name = this.f2356a.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            sb2.append(C2527H.m9819b(name));
            sb2.append("()");
            Class<?> type = this.f2356a.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(AbstractC2182f.m8277f(type));
            return sb2.toString();
        }

        /* JADX INFO: renamed from: b */
        public final Field m2948b() {
            return this.f2356a;
        }
    }

    /* JADX INFO: renamed from: F8.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC0731p {

        /* JADX INFO: renamed from: a */
        private final Method f2357a;

        /* JADX INFO: renamed from: b */
        private final Method f2358b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Method getterMethod, Method method) {
            super(null);
            Intrinsics.checkNotNullParameter(getterMethod, "getterMethod");
            this.f2357a = getterMethod;
            this.f2358b = method;
        }

        @Override // p069F8.AbstractC0731p
        /* JADX INFO: renamed from: a */
        public String mo2947a() {
            return AbstractC0713h1.m2869d(this.f2357a);
        }

        /* JADX INFO: renamed from: b */
        public final Method m2949b() {
            return this.f2357a;
        }

        /* JADX INFO: renamed from: c */
        public final Method m2950c() {
            return this.f2358b;
        }
    }

    /* JADX INFO: renamed from: F8.p$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC0731p {

        /* JADX INFO: renamed from: a */
        private final InterfaceC1384Z f2359a;

        /* JADX INFO: renamed from: b */
        private final C6520o f2360b;

        /* JADX INFO: renamed from: c */
        private final AbstractC6878a.d f2361c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC6769d f2362d;

        /* JADX INFO: renamed from: e */
        private final C6773h f2363e;

        /* JADX INFO: renamed from: f */
        private final String f2364f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC1384Z descriptor, C6520o proto, AbstractC6878a.d signature, InterfaceC6769d nameResolver, C6773h typeTable) {
            String str;
            super(null);
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(proto, "proto");
            Intrinsics.checkNotNullParameter(signature, "signature");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            this.f2359a = descriptor;
            this.f2360b = proto;
            this.f2361c = signature;
            this.f2362d = nameResolver;
            this.f2363e = typeTable;
            if (signature.m30047H()) {
                str = nameResolver.getString(signature.m30042C().m30016y()) + nameResolver.getString(signature.m30042C().m30015x());
            } else {
                AbstractC7798d.a aVarM33918d = C7802h.m33918d(C7802h.f30168a, proto, nameResolver, typeTable, false, 8, null);
                if (aVarM33918d == null) {
                    throw new C0687Y0("No field signature for property: " + descriptor);
                }
                String strM33909b = aVarM33918d.m33909b();
                str = C2527H.m9819b(strM33909b) + m2951c() + "()" + aVarM33918d.m33910c();
            }
            this.f2364f = str;
        }

        /* JADX INFO: renamed from: c */
        private final String m2951c() {
            String string;
            InterfaceC1409m interfaceC1409mMo230b = this.f2359a.mo230b();
            Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
            if (Intrinsics.m34617b(this.f2359a.getVisibility(), AbstractC1423t.f4622d) && (interfaceC1409mMo230b instanceof C0074m)) {
                C6508c c6508cM232c1 = ((C0074m) interfaceC1409mMo230b).m232c1();
                AbstractC8296i.f classModuleName = AbstractC6878a.f27198i;
                Intrinsics.checkNotNullExpressionValue(classModuleName, "classModuleName");
                Integer num = (Integer) AbstractC6771f.m29646a(c6508cM232c1, classModuleName);
                if (num == null || (string = this.f2362d.getString(num.intValue())) == null) {
                    string = "main";
                }
                return '$' + C7923g.m34188b(string);
            }
            if (!Intrinsics.m34617b(this.f2359a.getVisibility(), AbstractC1423t.f4619a) || !(interfaceC1409mMo230b instanceof InterfaceC1373N)) {
                return "";
            }
            InterfaceC1384Z interfaceC1384Z = this.f2359a;
            Intrinsics.m34620e(interfaceC1384Z, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
            InterfaceC0080s interfaceC0080sMo165Y = ((C0056N) interfaceC1384Z).mo165Y();
            if (!(interfaceC0080sMo165Y instanceof C6074r)) {
                return "";
            }
            C6074r c6074r = (C6074r) interfaceC0080sMo165Y;
            if (c6074r.m25767f() == null) {
                return "";
            }
            return '$' + c6074r.m25769h().m34183b();
        }

        @Override // p069F8.AbstractC0731p
        /* JADX INFO: renamed from: a */
        public String mo2947a() {
            return this.f2364f;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC1384Z m2952b() {
            return this.f2359a;
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC6769d m2953d() {
            return this.f2362d;
        }

        /* JADX INFO: renamed from: e */
        public final C6520o m2954e() {
            return this.f2360b;
        }

        /* JADX INFO: renamed from: f */
        public final AbstractC6878a.d m2955f() {
            return this.f2361c;
        }

        /* JADX INFO: renamed from: g */
        public final C6773h m2956g() {
            return this.f2363e;
        }
    }

    /* JADX INFO: renamed from: F8.p$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC0731p {

        /* JADX INFO: renamed from: a */
        private final AbstractC0727n.e f2365a;

        /* JADX INFO: renamed from: b */
        private final AbstractC0727n.e f2366b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC0727n.e getterSignature, AbstractC0727n.e eVar) {
            super(null);
            Intrinsics.checkNotNullParameter(getterSignature, "getterSignature");
            this.f2365a = getterSignature;
            this.f2366b = eVar;
        }

        @Override // p069F8.AbstractC0731p
        /* JADX INFO: renamed from: a */
        public String mo2947a() {
            return this.f2365a.mo2930a();
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC0727n.e m2957b() {
            return this.f2365a;
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC0727n.e m2958c() {
            return this.f2366b;
        }
    }

    public /* synthetic */ AbstractC0731p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo2947a();

    private AbstractC0731p() {
    }
}
