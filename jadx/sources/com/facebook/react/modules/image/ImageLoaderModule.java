package com.facebook.react.modules.image;

import android.net.Uri;
import android.util.SparseArray;
import com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.image.InterfaceC4893f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p074G1.C0771a;
import p135L2.C1307g;
import p146M1.AbstractC1460a;
import p147M2.C1510t;
import p160N3.InterfaceC1700a;
import p207R2.C2141k;
import p218S1.AbstractC2294b;
import p218S1.InterfaceC2295c;
import p218S1.InterfaceC2297e;
import p244U3.C2498b;
import p279X2.C2807b;
import p279X2.C2808c;
import p290Y1.AbstractC2912d;
import p481n4.C8330a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001FB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\u000eJ#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\"\u0010#J+\u0010&\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b&\u0010'J)\u0010*\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001bH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u001bH\u0016¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u001bH\u0016¢\u0006\u0004\b5\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00108\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00180:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010=R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b>\u0010?R$\u0010\u000b\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006G"}, m34231d2 = {"Lcom/facebook/react/modules/image/ImageLoaderModule;", "Lcom/facebook/fbreact/specs/NativeImageLoaderAndroidSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "callerContext", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/Object;)V", "LM2/t;", "imagePipeline", "Lcom/facebook/react/views/image/f;", "callerContextFactory", "(Lcom/facebook/react/bridge/ReactApplicationContext;LM2/t;Lcom/facebook/react/views/image/f;)V", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "LS1/e;", "LM1/a;", "LL1/h;", "createSizeSubscriber", "(Lcom/facebook/react/bridge/Promise;)LS1/e;", "", "requestId", "LS1/c;", "Ljava/lang/Void;", "request", "", "registerRequest", "(ILS1/c;)V", "removeRequest", "(I)LS1/c;", "", "uriString", "getSize", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "getSizeWithHeaders", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "", "requestIdAsDouble", "prefetchImage", "(Ljava/lang/String;DLcom/facebook/react/bridge/Promise;)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/ReadableArray;", "uris", "queryCache", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V", "onHostResume", "()V", "onHostPause", "onHostDestroy", "_imagePipeline", "LM2/t;", "enqueuedRequestMonitor", "Ljava/lang/Object;", "Landroid/util/SparseArray;", "enqueuedRequests", "Landroid/util/SparseArray;", "Lcom/facebook/react/views/image/f;", "getCallerContext", "()Ljava/lang/Object;", "value", "getImagePipeline", "()LM2/t;", "setImagePipeline", "(LM2/t;)V", "Companion", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = "ImageLoader")
public final class ImageLoaderModule extends NativeImageLoaderAndroidSpec implements LifecycleEventListener {
    private static final String ERROR_GET_SIZE_FAILURE = "E_GET_SIZE_FAILURE";
    private static final String ERROR_INVALID_URI = "E_INVALID_URI";
    private static final String ERROR_PREFETCH_FAILURE = "E_PREFETCH_FAILURE";
    public static final String NAME = "ImageLoader";
    private C1510t _imagePipeline;
    private final Object callerContext;
    private InterfaceC4893f callerContextFactory;
    private final Object enqueuedRequestMonitor;
    private final SparseArray<InterfaceC2295c> enqueuedRequests;

    /* JADX INFO: renamed from: com.facebook.react.modules.image.ImageLoaderModule$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4736b extends AbstractC2294b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Promise f18912a;

        C4736b(Promise promise) {
            this.f18912a = promise;
        }

        @Override // p218S1.AbstractC2294b
        /* JADX INFO: renamed from: e */
        protected void mo8977e(InterfaceC2295c dataSource) {
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            this.f18912a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, dataSource.mo8960c());
        }

        @Override // p218S1.AbstractC2294b
        /* JADX INFO: renamed from: f */
        protected void mo8978f(InterfaceC2295c dataSource) throws Throwable {
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            if (!dataSource.mo8958a()) {
                return;
            }
            AbstractC1460a abstractC1460a = (AbstractC1460a) dataSource.getResult();
            if (abstractC1460a == null) {
                this.f18912a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, "Failed to get the size of the image");
                return;
            }
            C2141k c2141k = null;
            try {
                try {
                    C2141k c2141k2 = new C2141k(abstractC1460a);
                    try {
                        boolean z10 = c2141k2.m8208c0() == 90 || c2141k2.m8208c0() == 270 || c2141k2.m8196F1() == 5 || c2141k2.m8196F1() == 7;
                        int height = z10 ? c2141k2.getHeight() : c2141k2.getWidth();
                        int width = z10 ? c2141k2.getWidth() : c2141k2.getHeight();
                        if (height >= 0 && width >= 0) {
                            WritableMap writableMapCreateMap = Arguments.createMap();
                            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                            readableMapBuilder.put("width", height);
                            readableMapBuilder.put("height", width);
                            this.f18912a.resolve(writableMapCreateMap);
                            c2141k2.close();
                            AbstractC1460a.m5390v(abstractC1460a);
                            return;
                        }
                        this.f18912a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, "Failed to get the size of the image");
                        c2141k2.close();
                        AbstractC1460a.m5390v(abstractC1460a);
                    } catch (Exception e10) {
                        e = e10;
                        c2141k = c2141k2;
                        this.f18912a.reject(ImageLoaderModule.ERROR_GET_SIZE_FAILURE, e);
                        if (c2141k != null) {
                            c2141k.close();
                        }
                        AbstractC1460a.m5390v(abstractC1460a);
                    } catch (Throwable th) {
                        th = th;
                        c2141k = c2141k2;
                        if (c2141k != null) {
                            c2141k.close();
                        }
                        AbstractC1460a.m5390v(abstractC1460a);
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.image.ImageLoaderModule$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4737c extends AbstractC2294b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f18914b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Promise f18915c;

        C4737c(int i10, Promise promise) {
            this.f18914b = i10;
            this.f18915c = promise;
        }

        @Override // p218S1.AbstractC2294b
        /* JADX INFO: renamed from: e */
        protected void mo8977e(InterfaceC2295c dataSource) {
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            try {
                ImageLoaderModule.this.removeRequest(this.f18914b);
                this.f18915c.reject(ImageLoaderModule.ERROR_PREFETCH_FAILURE, dataSource.mo8960c());
            } finally {
                dataSource.close();
            }
        }

        @Override // p218S1.AbstractC2294b
        /* JADX INFO: renamed from: f */
        protected void mo8978f(InterfaceC2295c dataSource) {
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            if (dataSource.mo8958a()) {
                try {
                    ImageLoaderModule.this.removeRequest(this.f18914b);
                    this.f18915c.resolve(Boolean.TRUE);
                } catch (Exception e10) {
                    this.f18915c.reject(ImageLoaderModule.ERROR_PREFETCH_FAILURE, e10);
                } finally {
                    dataSource.close();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.image.ImageLoaderModule$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class AsyncTaskC4738d extends GuardedAsyncTask {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Promise f18916a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImageLoaderModule f18917b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadableArray f18918c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AsyncTaskC4738d(Promise promise, ImageLoaderModule imageLoaderModule, ReadableArray readableArray, ReactApplicationContext reactApplicationContext) {
            super(reactApplicationContext);
            this.f18916a = promise;
            this.f18917b = imageLoaderModule;
            this.f18918c = readableArray;
            Intrinsics.m34619d(reactApplicationContext);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... params) {
            Intrinsics.checkNotNullParameter(params, "params");
            ImageLoaderModule imageLoaderModule = this.f18917b;
            ReadableArray readableArray = this.f18918c;
            WritableMap writableMapCreateMap = Arguments.createMap();
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
            C1510t imagePipeline = imageLoaderModule.getImagePipeline();
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                String string = readableArray.getString(i10);
                if (string != null && string.length() != 0) {
                    Uri uri = Uri.parse(string);
                    if (imagePipeline.m5590r(uri)) {
                        readableMapBuilder.put(string, "memory");
                    } else if (imagePipeline.m5592t(uri)) {
                        readableMapBuilder.put(string, "disk");
                    }
                }
            }
            this.f18916a.resolve(writableMapCreateMap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = this;
    }

    private final InterfaceC2297e createSizeSubscriber(Promise promise) {
        return new C4736b(promise);
    }

    private final Object getCallerContext() {
        return this.callerContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1510t getImagePipeline() {
        C1510t c1510t = this._imagePipeline;
        if (c1510t != null) {
            return c1510t;
        }
        C1510t c1510tM11388a = AbstractC2912d.m11388a();
        Intrinsics.checkNotNullExpressionValue(c1510tM11388a, "getImagePipeline(...)");
        return c1510tM11388a;
    }

    private final void registerRequest(int requestId, InterfaceC2295c request) {
        synchronized (this.enqueuedRequestMonitor) {
            this.enqueuedRequests.put(requestId, request);
            Unit unit = Unit.f30640a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC2295c removeRequest(int requestId) {
        InterfaceC2295c interfaceC2295c;
        synchronized (this.enqueuedRequestMonitor) {
            interfaceC2295c = this.enqueuedRequests.get(requestId);
            this.enqueuedRequests.remove(requestId);
        }
        return interfaceC2295c;
    }

    private final void setImagePipeline(C1510t c1510t) {
        this._imagePipeline = c1510t;
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void abortRequest(double requestId) {
        InterfaceC2295c interfaceC2295cRemoveRequest = removeRequest((int) requestId);
        if (interfaceC2295cRemoveRequest != null) {
            interfaceC2295cRemoveRequest.close();
        }
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSize(String uriString, Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        Intrinsics.checkNotNullExpressionValue(reactApplicationContext, "getReactApplicationContext(...)");
        C2807b c2807bM10966a = C2808c.m10946x(new C8330a(reactApplicationContext, uriString, 0.0d, 0.0d, null, 28, null).m35872f()).m10961P(C1307g.f4330c.m4908b()).m10966a();
        Intrinsics.checkNotNullExpressionValue(c2807bM10966a, "build(...)");
        getImagePipeline().m5584l(c2807bM10966a, getCallerContext()).mo8962e(createSizeSubscriber(promise), C0771a.m3083g());
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void getSizeWithHeaders(String uriString, ReadableMap headers, Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        Intrinsics.checkNotNullExpressionValue(reactApplicationContext, "getReactApplicationContext(...)");
        C2808c c2808cM10961P = C2808c.m10946x(new C8330a(reactApplicationContext, uriString, 0.0d, 0.0d, null, 28, null).m35872f()).m10961P(C1307g.f4330c.m4908b());
        Intrinsics.checkNotNullExpressionValue(c2808cM10961P, "setRotationOptions(...)");
        getImagePipeline().m5584l(C2498b.a.m9629b(C2498b.f8784D, c2808cM10961P, headers, null, 4, null), getCallerContext()).mo8962e(createSizeSubscriber(promise), C0771a.m3083g());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        synchronized (this.enqueuedRequestMonitor) {
            try {
                int size = this.enqueuedRequests.size();
                for (int i10 = 0; i10 < size; i10++) {
                    InterfaceC2295c interfaceC2295cValueAt = this.enqueuedRequests.valueAt(i10);
                    Intrinsics.checkNotNullExpressionValue(interfaceC2295cValueAt, "valueAt(...)");
                    interfaceC2295cValueAt.close();
                }
                this.enqueuedRequests.clear();
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    public void prefetchImage(String uriString, double requestIdAsDouble, Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        int i10 = (int) requestIdAsDouble;
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot prefetch an image for an empty URI");
            return;
        }
        C2807b c2807bM10966a = C2808c.m10946x(Uri.parse(uriString)).m10966a();
        Intrinsics.checkNotNullExpressionValue(c2807bM10966a, "build(...)");
        InterfaceC2295c interfaceC2295cM5594y = getImagePipeline().m5594y(c2807bM10966a, getCallerContext());
        C4737c c4737c = new C4737c(i10, promise);
        registerRequest(i10, interfaceC2295cM5594y);
        interfaceC2295cM5594y.mo8962e(c4737c, C0771a.m3083g());
    }

    @Override // com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec
    @ReactMethod
    public void queryCache(ReadableArray uris, Promise promise) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        Intrinsics.checkNotNullParameter(promise, "promise");
        new AsyncTaskC4738d(promise, this, uris, getReactApplicationContext()).executeOnExecutor(GuardedAsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactContext, Object obj) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactContext, C1510t imagePipeline, InterfaceC4893f callerContextFactory) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(imagePipeline, "imagePipeline");
        Intrinsics.checkNotNullParameter(callerContextFactory, "callerContextFactory");
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        setImagePipeline(imagePipeline);
        this.callerContext = null;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }
}
