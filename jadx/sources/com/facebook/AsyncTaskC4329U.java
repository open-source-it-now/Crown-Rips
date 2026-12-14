package com.facebook;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;
import p430j3.C7754a;

/* JADX INFO: renamed from: com.facebook.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class AsyncTaskC4329U extends AsyncTask {

    /* JADX INFO: renamed from: d */
    public static final a f17301d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final String f17302e = AsyncTaskC4329U.class.getCanonicalName();

    /* JADX INFO: renamed from: a */
    private final HttpURLConnection f17303a;

    /* JADX INFO: renamed from: b */
    private final C4330V f17304b;

    /* JADX INFO: renamed from: c */
    private Exception f17305c;

    /* JADX INFO: renamed from: com.facebook.U$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AsyncTaskC4329U(HttpURLConnection httpURLConnection, C4330V requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.f17303a = httpURLConnection;
        this.f17304b = requests;
    }

    /* JADX INFO: renamed from: a */
    public List m19130a(Void... params) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(params, "params");
                try {
                    HttpURLConnection httpURLConnection = this.f17303a;
                    return httpURLConnection == null ? this.f17304b.m19142f() : C4326Q.f17270n.m19110o(httpURLConnection, this.f17304b);
                } catch (Exception e10) {
                    this.f17305c = e10;
                    return null;
                }
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m19131b(List result) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onPostExecute(result);
                Exception exc = this.f17305c;
                if (exc != null) {
                    String str = f17302e;
                    C8014J c8014j = C8014J.f30729a;
                    String str2 = String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                    C6124U.m26105l0(str, str2);
                    return;
                }
                return;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return;
            }
            C7754a.m33776b(th, this);
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                this = m19130a((Void[]) objArr);
                return this;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                m19131b((List) obj);
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                super.onPreExecute();
                if (C4322M.m18976G()) {
                    String str = f17302e;
                    C8014J c8014j = C8014J.f30729a;
                    String str2 = String.format("execute async task: %s", Arrays.copyOf(new Object[]{this}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                    C6124U.m26105l0(str, str2);
                }
                if (this.f17304b.m19146n() == null) {
                    this.f17304b.m19136D(Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper()));
                    return;
                }
                return;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return;
            }
            C7754a.m33776b(th, this);
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
        }
    }

    public String toString() {
        String str = "{RequestAsyncTask:  connection: " + this.f17303a + ", requests: " + this.f17304b + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsyncTaskC4329U(C4330V requests) {
        this(null, requests);
        Intrinsics.checkNotNullParameter(requests, "requests");
    }
}
