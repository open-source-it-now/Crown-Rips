package p207R2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: R2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2131a implements InterfaceC2135e {

    /* JADX INFO: renamed from: c */
    private static final Set f7277c = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", "original_url", "modified_url", "image_color_space"));

    /* JADX INFO: renamed from: a */
    private Map f7278a = new HashMap();

    /* JADX INFO: renamed from: b */
    private InterfaceC2143m f7279b;

    @Override // p207R2.InterfaceC2135e
    /* JADX INFO: renamed from: D1 */
    public boolean mo8163D1() {
        return false;
    }

    @Override // p567u2.InterfaceC9114a
    /* JADX INFO: renamed from: F */
    public void mo8164F(String str, Object obj) {
        if (f7277c.contains(str)) {
            this.f7278a.put(str, obj);
        }
    }

    @Override // p207R2.InterfaceC2135e
    /* JADX INFO: renamed from: K0 */
    public InterfaceC2146p mo8165K0() {
        return C2145o.f7309d;
    }

    @Override // p207R2.InterfaceC2135e
    /* JADX INFO: renamed from: S0 */
    public InterfaceC2143m mo8166S0() {
        if (this.f7279b == null) {
            this.f7279b = new C2144n(getWidth(), getHeight(), mo8176y(), mo8165K0(), getExtras());
        }
        return this.f7279b;
    }

    @Override // p207R2.InterfaceC2142l, p567u2.InterfaceC9114a
    public Map getExtras() {
        return this.f7278a;
    }

    @Override // p567u2.InterfaceC9114a
    /* JADX INFO: renamed from: p */
    public void mo8167p(Map map) {
        if (map == null) {
            return;
        }
        for (String str : f7277c) {
            Object obj = map.get(str);
            if (obj != null) {
                this.f7278a.put(str, obj);
            }
        }
    }
}
