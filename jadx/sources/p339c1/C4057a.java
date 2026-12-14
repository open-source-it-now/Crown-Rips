package p339c1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p378f1.AbstractC6407e;

/* JADX INFO: renamed from: c1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4057a implements InterfaceC4060d {

    /* JADX INFO: renamed from: a */
    private final HttpURLConnection f16694a;

    public C4057a(HttpURLConnection httpURLConnection) {
        this.f16694a = httpURLConnection;
    }

    /* JADX INFO: renamed from: c */
    private String m18353c(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb2.toString();
    }

    @Override // p339c1.InterfaceC4060d
    /* JADX INFO: renamed from: A0 */
    public String mo18354A0() {
        return this.f16694a.getContentType();
    }

    @Override // p339c1.InterfaceC4060d
    /* JADX INFO: renamed from: E0 */
    public String mo18355E0() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f16694a.getURL() + ". Failed with " + this.f16694a.getResponseCode() + "\n" + m18353c(this.f16694a);
        } catch (IOException | NullPointerException e10) {
            AbstractC6407e.m27307d("get error failed ", e10);
            return e10.getMessage();
        }
    }

    @Override // p339c1.InterfaceC4060d
    /* JADX INFO: renamed from: L0 */
    public InputStream mo18356L0() {
        return this.f16694a.getInputStream();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f16694a.disconnect();
    }

    @Override // p339c1.InterfaceC4060d
    public boolean isSuccessful() {
        try {
            return this.f16694a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
        }
    }
}
