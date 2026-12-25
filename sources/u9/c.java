package u9;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f8833n = 0;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8834a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8835b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8836c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8837d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8838f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f8839g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8840h;

    /* renamed from: i, reason: collision with root package name */
    public final int f8841i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f8842j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f8843k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f8844l;

    /* renamed from: m, reason: collision with root package name */
    public String f8845m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        s8.j.f("timeUnit", timeUnit);
        timeUnit.toSeconds(Integer.MAX_VALUE);
    }

    public c(boolean z3, boolean z10, int i10, int i11, boolean z11, boolean z12, boolean z13, int i12, int i13, boolean z14, boolean z15, boolean z16, String str) {
        this.f8834a = z3;
        this.f8835b = z10;
        this.f8836c = i10;
        this.f8837d = i11;
        this.e = z11;
        this.f8838f = z12;
        this.f8839g = z13;
        this.f8840h = i12;
        this.f8841i = i13;
        this.f8842j = z14;
        this.f8843k = z15;
        this.f8844l = z16;
        this.f8845m = str;
    }

    public final String toString() {
        String str = this.f8845m;
        if (str == null) {
            StringBuilder sb2 = new StringBuilder();
            if (this.f8834a) {
                sb2.append("no-cache, ");
            }
            if (this.f8835b) {
                sb2.append("no-store, ");
            }
            int i10 = this.f8836c;
            if (i10 != -1) {
                sb2.append("max-age=");
                sb2.append(i10);
                sb2.append(", ");
            }
            int i11 = this.f8837d;
            if (i11 != -1) {
                sb2.append("s-maxage=");
                sb2.append(i11);
                sb2.append(", ");
            }
            if (this.e) {
                sb2.append("private, ");
            }
            if (this.f8838f) {
                sb2.append("public, ");
            }
            if (this.f8839g) {
                sb2.append("must-revalidate, ");
            }
            int i12 = this.f8840h;
            if (i12 != -1) {
                sb2.append("max-stale=");
                sb2.append(i12);
                sb2.append(", ");
            }
            int i13 = this.f8841i;
            if (i13 != -1) {
                sb2.append("min-fresh=");
                sb2.append(i13);
                sb2.append(", ");
            }
            if (this.f8842j) {
                sb2.append("only-if-cached, ");
            }
            if (this.f8843k) {
                sb2.append("no-transform, ");
            }
            if (this.f8844l) {
                sb2.append("immutable, ");
            }
            if (sb2.length() == 0) {
                return BuildConfig.FLAVOR;
            }
            sb2.delete(sb2.length() - 2, sb2.length());
            String sb3 = sb2.toString();
            s8.j.e("StringBuilder().apply(builderAction).toString()", sb3);
            this.f8845m = sb3;
            return sb3;
        }
        return str;
    }
}
