package f0;

import android.util.Range;
import android.util.Size;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public Size f3213a;

    /* renamed from: b, reason: collision with root package name */
    public Size f3214b;

    /* renamed from: c, reason: collision with root package name */
    public z.w f3215c;

    /* renamed from: d, reason: collision with root package name */
    public Integer f3216d;
    public Range e;

    /* renamed from: f, reason: collision with root package name */
    public t0 f3217f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f3218g;

    public final l a() {
        String str;
        if (this.f3213a == null) {
            str = " resolution";
        } else {
            str = BuildConfig.FLAVOR;
        }
        if (this.f3214b == null) {
            str = str.concat(" originalConfiguredResolution");
        }
        if (this.f3215c == null) {
            str = e2.a.i(str, " dynamicRange");
        }
        if (this.f3216d == null) {
            str = e2.a.i(str, " sessionType");
        }
        if (this.e == null) {
            str = e2.a.i(str, " expectedFrameRateRange");
        }
        if (this.f3218g == null) {
            str = e2.a.i(str, " zslDisabled");
        }
        if (str.isEmpty()) {
            return new l(this.f3213a, this.f3214b, this.f3215c, this.f3216d.intValue(), this.e, this.f3217f, this.f3218g.booleanValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }
}
