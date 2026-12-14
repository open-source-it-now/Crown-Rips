package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p134L1.InterfaceC1297i;
import p194Q1.AbstractC2064f;
import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4388I extends AbstractC4391L {

    /* JADX INFO: renamed from: d */
    public static final a f17749d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final String[] f17750e = {"_id", "_data"};

    /* JADX INFO: renamed from: c */
    private final ContentResolver f17751c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.I$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4388I(Executor executor, InterfaceC1297i pooledByteBufferFactory, ContentResolver contentResolver) {
        super(executor, pooledByteBufferFactory);
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(pooledByteBufferFactory, "pooledByteBufferFactory");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        this.f17751c = contentResolver;
    }

    /* JADX INFO: renamed from: g */
    private final C2141k m19516g(Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f17751c.openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C2141k c2141kM19524e = m19524e(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), (int) parcelFileDescriptorOpenFileDescriptor.getStatSize());
            Intrinsics.checkNotNullExpressionValue(c2141kM19524e, "getEncodedImage(...)");
            parcelFileDescriptorOpenFileDescriptor.close();
            return c2141kM19524e;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: d */
    protected C2141k mo19512d(C2807b imageRequest) throws IOException {
        C2141k c2141kM19516g;
        InputStream inputStreamCreateInputStream;
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Uri uriM10936v = imageRequest.m10936v();
        Intrinsics.checkNotNullExpressionValue(uriM10936v, "getSourceUri(...)");
        if (!AbstractC2064f.m7941j(uriM10936v)) {
            if (AbstractC2064f.m7940i(uriM10936v) && (c2141kM19516g = m19516g(uriM10936v)) != null) {
                return c2141kM19516g;
            }
            InputStream inputStreamOpenInputStream = this.f17751c.openInputStream(uriM10936v);
            if (inputStreamOpenInputStream != null) {
                return m19524e(inputStreamOpenInputStream, -1);
            }
            throw new IllegalStateException("Required value was null.");
        }
        String string = uriM10936v.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt.m35021v(string, "/photo", false, 2, null)) {
            inputStreamCreateInputStream = this.f17751c.openInputStream(uriM10936v);
        } else {
            String string2 = uriM10936v.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            if (StringsKt.m35021v(string2, "/display_photo", false, 2, null)) {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f17751c.openAssetFileDescriptor(uriM10936v, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    inputStreamCreateInputStream = assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
                } catch (IOException unused) {
                    throw new IOException("Contact photo does not exist: " + uriM10936v);
                }
            } else {
                InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(this.f17751c, uriM10936v);
                if (inputStreamOpenContactPhotoInputStream == null) {
                    throw new IOException("Contact photo does not exist: " + uriM10936v);
                }
                inputStreamCreateInputStream = inputStreamOpenContactPhotoInputStream;
            }
        }
        if (inputStreamCreateInputStream != null) {
            return m19524e(inputStreamCreateInputStream, -1);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: f */
    protected String mo19513f() {
        return "LocalContentUriFetchProducer";
    }
}
