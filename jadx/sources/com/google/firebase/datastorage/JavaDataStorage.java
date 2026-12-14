package com.google.firebase.datastorage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.coroutines.jvm.internal.InterfaceC7997f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8044z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p009A8.InterfaceC0041c;
import p190P9.AbstractC2005j;
import p190P9.InterfaceC1956O;
import p226S9.AbstractC2324d;
import p226S9.InterfaceC2322b;
import p240U.C2423d;
import p240U.InterfaceC2428i;
import p252V.C2616b;
import p276X.AbstractC2794a;
import p276X.AbstractC2802i;
import p288Y.AbstractC2895f;
import p288Y.AbstractC2896g;
import p288Y.AbstractC2899j;
import p288Y.C2892c;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u0012\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\u00122\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R%\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120'*\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m34231d2 = {"Lcom/google/firebase/datastorage/JavaDataStorage;", "", "Landroid/content/Context;", "context", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "T", "LY/f$a;", "key", "defaultValue", "getSync", "(LY/f$a;Ljava/lang/Object;)Ljava/lang/Object;", "", "contains", "(LY/f$a;)Z", "value", "LY/f;", "putSync", "(LY/f$a;Ljava/lang/Object;)LY/f;", "", "getAllSync", "()Ljava/util/Map;", "Lkotlin/Function1;", "LY/c;", "", "transform", "editSync", "(Lkotlin/jvm/functions/Function1;)LY/f;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Ljava/lang/ThreadLocal;", "editLock", "Ljava/lang/ThreadLocal;", "LU/i;", "dataStore$delegate", "LA8/c;", "getDataStore", "(Landroid/content/Context;)LU/i;", "dataStore", "LU/i;", "com.google.firebase-firebase-common"}, m34232k = 1, m34233mv = {2, 0, 0}, m34235xi = 48)
public final class JavaDataStorage {
    static final /* synthetic */ InterfaceC8071k[] $$delegatedProperties = {C8010F.m34606i(new C8044z(JavaDataStorage.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
    private final Context context;
    private final InterfaceC2428i dataStore;

    /* JADX INFO: renamed from: dataStore$delegate, reason: from kotlin metadata */
    private final InterfaceC0041c dataStore;
    private final ThreadLocal<Boolean> editLock;
    private final String name;

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$contains$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @InterfaceC7997f(m34583c = "com.google.firebase.datastorage.JavaDataStorage$contains$1", m34584f = "JavaDataStorage.kt", m34585l = {124}, m34586m = "invokeSuspend")
    @Metadata(m34230d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34231d2 = {"LP9/O;", "", "<anonymous>", "(LP9/O;)Z"}, m34232k = 3, m34233mv = {2, 0, 0})
    static final class C55691 extends AbstractC8004m implements Function2<InterfaceC1956O, InterfaceC8486c, Object> {
        final /* synthetic */ AbstractC2895f.a $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C55691(AbstractC2895f.a aVar, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.$key = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return JavaDataStorage.this.new C55691(this.$key, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C55691) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.label;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2322b data = JavaDataStorage.this.dataStore.getData();
                this.label = 1;
                obj = AbstractC2324d.m9114i(data, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            AbstractC2895f abstractC2895f = (AbstractC2895f) obj;
            return AbstractC7993b.m34579a(abstractC2895f != null ? abstractC2895f.mo11313b(this.$key) : false);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$editSync$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @InterfaceC7997f(m34583c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1", m34584f = "JavaDataStorage.kt", m34585l = {220}, m34586m = "invokeSuspend")
    @Metadata(m34230d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34231d2 = {"LP9/O;", "LY/f;", "<anonymous>", "(LP9/O;)LY/f;"}, m34232k = 3, m34233mv = {2, 0, 0})
    static final class C55701 extends AbstractC8004m implements Function2<InterfaceC1956O, InterfaceC8486c, Object> {
        final /* synthetic */ Function1<C2892c, Unit> $transform;
        int label;

        /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$editSync$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        @InterfaceC7997f(m34583c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1$1", m34584f = "JavaDataStorage.kt", m34585l = {}, m34586m = "invokeSuspend")
        @Metadata(m34230d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34231d2 = {"LY/c;", "it", "", "<anonymous>", "(LY/c;)V"}, m34232k = 3, m34233mv = {2, 0, 0})
        static final class AnonymousClass1 extends AbstractC8004m implements Function2<C2892c, InterfaceC8486c, Object> {
            final /* synthetic */ Function1<C2892c, Unit> $transform;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function1<? super C2892c, Unit> function1, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.$transform = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, interfaceC8486c);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C2892c c2892c, InterfaceC8486c interfaceC8486c) {
                return ((AnonymousClass1) create(c2892c, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                this.$transform.invoke((C2892c) this.L$0);
                return Unit.f30640a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C55701(Function1<? super C2892c, Unit> function1, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.$transform = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return JavaDataStorage.this.new C55701(this.$transform, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C55701) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    if (Intrinsics.m34617b(JavaDataStorage.this.editLock.get(), AbstractC7993b.m34579a(true))) {
                        throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                    }
                    JavaDataStorage.this.editLock.set(AbstractC7993b.m34579a(true));
                    InterfaceC2428i interfaceC2428i = JavaDataStorage.this.dataStore;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, null);
                    this.label = 1;
                    obj = AbstractC2899j.m11343a(interfaceC2428i, anonymousClass1, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                }
                AbstractC2895f abstractC2895f = (AbstractC2895f) obj;
                JavaDataStorage.this.editLock.set(AbstractC7993b.m34579a(false));
                return abstractC2895f;
            } catch (Throwable th) {
                JavaDataStorage.this.editLock.set(AbstractC7993b.m34579a(false));
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$getAllSync$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @InterfaceC7997f(m34583c = "com.google.firebase.datastorage.JavaDataStorage$getAllSync$1", m34584f = "JavaDataStorage.kt", m34585l = {170}, m34586m = "invokeSuspend")
    @Metadata(m34230d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34231d2 = {"LP9/O;", "", "LY/f$a;", "", "<anonymous>", "(LP9/O;)Ljava/util/Map;"}, m34232k = 3, m34233mv = {2, 0, 0})
    static final class C55711 extends AbstractC8004m implements Function2<InterfaceC1956O, InterfaceC8486c, Object> {
        int label;

        C55711(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return JavaDataStorage.this.new C55711(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C55711) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Map mapMo11312a;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.label;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2322b data = JavaDataStorage.this.dataStore.getData();
                this.label = 1;
                obj = AbstractC2324d.m9114i(data, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            AbstractC2895f abstractC2895f = (AbstractC2895f) obj;
            return (abstractC2895f == null || (mapMo11312a = abstractC2895f.mo11312a()) == null) ? AbstractC7944L.m34333i() : mapMo11312a;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$getSync$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @InterfaceC7997f(m34583c = "com.google.firebase.datastorage.JavaDataStorage$getSync$1", m34584f = "JavaDataStorage.kt", m34585l = {104}, m34586m = "invokeSuspend")
    @Metadata(m34230d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m34231d2 = {"T", "LP9/O;", "<anonymous>"}, m34232k = 3, m34233mv = {2, 0, 0})
    static final class C55721 extends AbstractC8004m implements Function2<InterfaceC1956O, InterfaceC8486c, Object> {
        final /* synthetic */ T $defaultValue;
        final /* synthetic */ AbstractC2895f.a $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C55721(AbstractC2895f.a aVar, T t10, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.$key = aVar;
            this.$defaultValue = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return JavaDataStorage.this.new C55721(this.$key, this.$defaultValue, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C55721) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objMo11314c;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.label;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2322b data = JavaDataStorage.this.dataStore.getData();
                this.label = 1;
                obj = AbstractC2324d.m9114i(data, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            AbstractC2895f abstractC2895f = (AbstractC2895f) obj;
            return (abstractC2895f == null || (objMo11314c = abstractC2895f.mo11314c(this.$key)) == null) ? this.$defaultValue : objMo11314c;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$putSync$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @InterfaceC7997f(m34583c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1", m34584f = "JavaDataStorage.kt", m34585l = {145}, m34586m = "invokeSuspend")
    @Metadata(m34230d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34231d2 = {"LP9/O;", "LY/f;", "<anonymous>", "(LP9/O;)LY/f;"}, m34232k = 3, m34233mv = {2, 0, 0})
    static final class C55731 extends AbstractC8004m implements Function2<InterfaceC1956O, InterfaceC8486c, Object> {
        final /* synthetic */ AbstractC2895f.a $key;
        final /* synthetic */ T $value;
        int label;

        /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$putSync$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        @InterfaceC7997f(m34583c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1$1", m34584f = "JavaDataStorage.kt", m34585l = {}, m34586m = "invokeSuspend")
        @Metadata(m34230d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34231d2 = {"LY/c;", "it", "", "<anonymous>", "(LY/c;)V"}, m34232k = 3, m34233mv = {2, 0, 0})
        static final class AnonymousClass1 extends AbstractC8004m implements Function2<C2892c, InterfaceC8486c, Object> {
            final /* synthetic */ AbstractC2895f.a $key;
            final /* synthetic */ T $value;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AbstractC2895f.a aVar, T t10, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.$key = aVar;
                this.$value = t10;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$key, this.$value, interfaceC8486c);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C2892c c2892c, InterfaceC8486c interfaceC8486c) {
                return ((AnonymousClass1) create(c2892c, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                ((C2892c) this.L$0).m11319j(this.$key, this.$value);
                return Unit.f30640a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C55731(AbstractC2895f.a aVar, T t10, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.$key = aVar;
            this.$value = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return JavaDataStorage.this.new C55731(this.$key, this.$value, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C55731) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            InterfaceC2428i interfaceC2428i = JavaDataStorage.this.dataStore;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$key, this.$value, null);
            this.label = 1;
            Object objM11343a = AbstractC2899j.m11343a(interfaceC2428i, anonymousClass1, this);
            return objM11343a == objE ? objE : objM11343a;
        }
    }

    public JavaDataStorage(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        this.context = context;
        this.name = name;
        this.editLock = new ThreadLocal<>();
        this.dataStore = AbstractC2794a.m10831b(name, new C2616b(new Function1() { // from class: com.google.firebase.datastorage.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JavaDataStorage.dataStore_delegate$lambda$0(this.f21895a, (C2423d) obj);
            }
        }), new Function1() { // from class: com.google.firebase.datastorage.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JavaDataStorage.dataStore_delegate$lambda$1(this.f21896a, (Context) obj);
            }
        }, null, 8, null);
        this.dataStore = getDataStore(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2895f dataStore_delegate$lambda$0(JavaDataStorage javaDataStorage, C2423d ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        Log.w(C8010F.m34599b(JavaDataStorage.class).mo2722l(), "CorruptionException in " + javaDataStorage.name + " DataStore running in process " + Process.myPid(), ex);
        return AbstractC2896g.m11329a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List dataStore_delegate$lambda$1(JavaDataStorage javaDataStorage, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.m34519e(AbstractC2802i.m10895b(it, javaDataStorage.name, null, 4, null));
    }

    private final InterfaceC2428i getDataStore(Context context) {
        return (InterfaceC2428i) this.dataStore.mo147a(context, $$delegatedProperties[0]);
    }

    public final <T> boolean contains(AbstractC2895f.a key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Boolean) AbstractC2005j.m7751b(null, new C55691(key, null), 1, null)).booleanValue();
    }

    public final AbstractC2895f editSync(Function1<? super C2892c, Unit> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        return (AbstractC2895f) AbstractC2005j.m7751b(null, new C55701(transform, null), 1, null);
    }

    public final Map<AbstractC2895f.a, Object> getAllSync() {
        return (Map) AbstractC2005j.m7751b(null, new C55711(null), 1, null);
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getName() {
        return this.name;
    }

    public final <T> T getSync(AbstractC2895f.a key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) AbstractC2005j.m7751b(null, new C55721(key, defaultValue, null), 1, null);
    }

    public final <T> AbstractC2895f putSync(AbstractC2895f.a key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (AbstractC2895f) AbstractC2005j.m7751b(null, new C55731(key, value, null), 1, null);
    }
}
