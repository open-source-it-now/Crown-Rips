package p621y6;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p031C6.C0327d;
import p190P9.C2017p;
import p256V3.C2648f;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: y6.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9400g {

    /* JADX INFO: renamed from: y6.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f35264a;

        /* JADX INFO: renamed from: b */
        Object f35265b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f35266c;

        /* JADX INFO: renamed from: d */
        int f35267d;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f35266c = obj;
            this.f35267d |= Integer.MIN_VALUE;
            return AbstractC9400g.m40052e(null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    private static final Integer m40048a(Context context, String str) {
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        Integer numValueOf = Integer.valueOf(resources.getIdentifier(str, "raw", packageName));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf;
        }
        Integer numValueOf2 = Integer.valueOf(resources.getIdentifier(str, "drawable", packageName));
        if (numValueOf2.intValue() != 0) {
            return numValueOf2;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static final Integer m40049b(Context context, String str) {
        if (!StringsKt.m35015K(str, "file:///android_res/", false, 2, null)) {
            throw new C0327d("Invalid resource file path: " + str);
        }
        List<String> pathSegments = Uri.parse(str).getPathSegments();
        if (pathSegments.size() < 3) {
            throw new C0327d("Invalid resource file path: " + str);
        }
        String str2 = pathSegments.get(1);
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        String strY0 = StringsKt.m34881Y0(str2, '-', null, 2, null);
        String str3 = pathSegments.get(2);
        Intrinsics.m34619d(str3);
        Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier(StringsKt.m34885a1(str3, '.', str3), strY0, context.getPackageName()));
        if (numValueOf.intValue() != 0) {
            return numValueOf;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final InputStream m40050c(Context context, String resourceFilePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resourceFilePath, "resourceFilePath");
        Integer numM40049b = m40049b(context, resourceFilePath);
        if (numM40049b == null) {
            throw new Resources.NotFoundException(resourceFilePath);
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(numM40049b.intValue());
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        return inputStreamOpenRawResource;
    }

    /* JADX INFO: renamed from: d */
    public static final InputStream m40051d(Context context, String assetName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        Integer numM40048a = m40048a(context, assetName);
        if (numM40048a == null) {
            throw new Resources.NotFoundException(assetName);
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(numM40048a.intValue());
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        return inputStreamOpenRawResource;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m40052e(String str, InterfaceC8486c interfaceC8486c) {
        a aVar;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f35267d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f35267d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object objM7829y = aVar.f35266c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar.f35267d;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objM7829y);
            Request requestBuild = new Request.Builder().url(str).build();
            OkHttpClient okHttpClientM10254f = C2648f.m10254f();
            aVar.f35264a = requestBuild;
            aVar.f35265b = okHttpClientM10254f;
            aVar.f35267d = 1;
            C2017p c2017p = new C2017p(AbstractC8638b.m37194c(aVar), 1);
            c2017p.m7819E();
            okHttpClientM10254f.newCall(requestBuild).enqueue(new C9399f(c2017p));
            objM7829y = c2017p.m7829y();
            if (objM7829y == AbstractC8638b.m37196e()) {
                AbstractC7999h.m34593c(aVar);
            }
            if (objM7829y == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(objM7829y);
        }
        Response response = (Response) objM7829y;
        ResponseBody responseBodyBody = response.body();
        if (response.isSuccessful() && responseBodyBody != null) {
            return responseBodyBody.byteStream();
        }
        response.close();
        return null;
    }
}
