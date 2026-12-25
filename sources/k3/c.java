package k3;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f5753a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5754b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5755c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5756d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5757f;

    /* renamed from: g, reason: collision with root package name */
    public final float f5758g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5759h;

    /* renamed from: i, reason: collision with root package name */
    public final List f5760i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f5761j;

    public c(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, int i10) {
        str = (i10 & 1) != 0 ? BuildConfig.FLAVOR : str;
        f10 = (i10 & 2) != 0 ? 0.0f : f10;
        f11 = (i10 & 4) != 0 ? 0.0f : f11;
        f12 = (i10 & 8) != 0 ? 0.0f : f12;
        f13 = (i10 & 16) != 0 ? 1.0f : f13;
        f14 = (i10 & 32) != 0 ? 1.0f : f14;
        f15 = (i10 & 64) != 0 ? 0.0f : f15;
        f16 = (i10 & 128) != 0 ? 0.0f : f16;
        if ((i10 & 256) != 0) {
            int i11 = g0.f5813a;
            list = d8.v.P;
        }
        ArrayList arrayList = new ArrayList();
        this.f5753a = str;
        this.f5754b = f10;
        this.f5755c = f11;
        this.f5756d = f12;
        this.e = f13;
        this.f5757f = f14;
        this.f5758g = f15;
        this.f5759h = f16;
        this.f5760i = list;
        this.f5761j = arrayList;
    }
}
