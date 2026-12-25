package z;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {

    /* renamed from: c, reason: collision with root package name */
    public static final w f10564c = new w(0, 0);

    /* renamed from: d, reason: collision with root package name */
    public static final w f10565d = new w(1, 8);
    public static final w e = new w(3, 10);

    /* renamed from: f, reason: collision with root package name */
    public static final w f10566f = new w(4, 10);

    /* renamed from: g, reason: collision with root package name */
    public static final w f10567g = new w(5, 10);

    /* renamed from: h, reason: collision with root package name */
    public static final w f10568h = new w(6, 10);

    /* renamed from: i, reason: collision with root package name */
    public static final w f10569i = new w(6, 8);

    /* renamed from: a, reason: collision with root package name */
    public final int f10570a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10571b;

    public w(int i10, int i11) {
        this.f10570a = i10;
        this.f10571b = i11;
    }

    public final boolean a() {
        if (b() && this.f10570a != 1 && this.f10571b == 10) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        int i10 = this.f10570a;
        if (i10 != 0 && i10 != 2 && this.f10571b != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f10570a == wVar.f10570a && this.f10571b == wVar.f10571b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10571b ^ ((this.f10570a ^ 1000003) * 1000003);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("DynamicRange@");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("{encoding=");
        switch (this.f10570a) {
            case 0:
                str = "UNSPECIFIED";
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                str = "SDR";
                break;
            case Logger.VERBOSE /* 2 */:
                str = "HDR_UNSPECIFIED";
                break;
            case Logger.DEBUG /* 3 */:
                str = "HLG";
                break;
            case Logger.INFO /* 4 */:
                str = "HDR10";
                break;
            case 5:
                str = "HDR10_PLUS";
                break;
            case 6:
                str = "DOLBY_VISION";
                break;
            default:
                str = "<Unknown>";
                break;
        }
        sb2.append(str);
        sb2.append(", bitDepth=");
        sb2.append(this.f10571b);
        sb2.append("}");
        return sb2.toString();
    }
}
