package f3;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 extends m0 {

    /* renamed from: c, reason: collision with root package name */
    public final List f3542c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3543d;
    public final float e;

    public j0(List list, long j7, float f10) {
        this.f3542c = list;
        this.f3543d = j7;
        this.e = f10;
    }

    @Override // f3.m0
    public final Shader b(long j7) {
        float intBitsToFloat;
        float intBitsToFloat2;
        long j9 = this.f3543d;
        if ((9223372034707292159L & j9) == 9205357640488583168L) {
            long l10 = u8.b.l(j7);
            intBitsToFloat = Float.intBitsToFloat((int) (l10 >> 32));
            intBitsToFloat2 = Float.intBitsToFloat((int) (l10 & 4294967295L));
        } else {
            int i10 = (int) (j9 >> 32);
            if (Float.intBitsToFloat(i10) == Float.POSITIVE_INFINITY) {
                i10 = (int) (j7 >> 32);
            }
            intBitsToFloat = Float.intBitsToFloat(i10);
            int i11 = (int) (j9 & 4294967295L);
            if (Float.intBitsToFloat(i11) == Float.POSITIVE_INFINITY) {
                i11 = (int) (j7 & 4294967295L);
            }
            intBitsToFloat2 = Float.intBitsToFloat(i11);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        float f10 = this.e;
        if (f10 == Float.POSITIVE_INFINITY) {
            f10 = e3.e.b(j7) / 2;
        }
        float f11 = f10;
        List list = this.f3542c;
        y.C(list, null);
        float intBitsToFloat3 = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
        float intBitsToFloat4 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
        int size = list.size();
        int[] iArr = new int[size];
        for (int i12 = 0; i12 < size; i12++) {
            iArr[i12] = y.x(((s) list.get(i12)).f3588a);
        }
        return new RadialGradient(intBitsToFloat3, intBitsToFloat4, f11, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j0) {
            j0 j0Var = (j0) obj;
            if (this.f3542c.equals(j0Var.f3542c) && e3.b.c(this.f3543d, j0Var.f3543d) && this.e == j0Var.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + a1.a.b(this.e, a1.a.g(this.f3543d, this.f3542c.hashCode() * 961, 31), 31);
    }

    public final String toString() {
        String str;
        long j7 = this.f3543d;
        long j9 = 9223372034707292159L & j7;
        String str2 = BuildConfig.FLAVOR;
        if (j9 != 9205357640488583168L) {
            str = "center=" + ((Object) e3.b.h(j7)) + ", ";
        } else {
            str = BuildConfig.FLAVOR;
        }
        float f10 = this.e;
        if ((Float.floatToRawIntBits(f10) & Integer.MAX_VALUE) < 2139095040) {
            str2 = "radius=" + f10 + ", ";
        }
        return "RadialGradient(colors=" + this.f3542c + ", stops=null, " + str + str2 + "tileMode=Clamp)";
    }
}
