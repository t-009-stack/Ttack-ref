package f3;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 extends m0 {

    /* renamed from: c, reason: collision with root package name */
    public final List f3517c;

    /* renamed from: d, reason: collision with root package name */
    public final List f3518d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f3519f;

    public c0(List list, ArrayList arrayList, long j7, long j9) {
        this.f3517c = list;
        this.f3518d = arrayList;
        this.e = j7;
        this.f3519f = j9;
    }

    @Override // f3.m0
    public final Shader b(long j7) {
        float[] fArr;
        long j9 = this.e;
        int i10 = (int) (j9 >> 32);
        if (Float.intBitsToFloat(i10) == Float.POSITIVE_INFINITY) {
            i10 = (int) (j7 >> 32);
        }
        float intBitsToFloat = Float.intBitsToFloat(i10);
        int i11 = (int) (j9 & 4294967295L);
        if (Float.intBitsToFloat(i11) == Float.POSITIVE_INFINITY) {
            i11 = (int) (j7 & 4294967295L);
        }
        float intBitsToFloat2 = Float.intBitsToFloat(i11);
        long j10 = this.f3519f;
        int i12 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i12) == Float.POSITIVE_INFINITY) {
            i12 = (int) (j7 >> 32);
        }
        float intBitsToFloat3 = Float.intBitsToFloat(i12);
        int i13 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i13) == Float.POSITIVE_INFINITY) {
            i13 = (int) (j7 & 4294967295L);
        }
        float intBitsToFloat4 = Float.intBitsToFloat(i13);
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L);
        List list = this.f3517c;
        List list2 = this.f3518d;
        y.C(list, list2);
        float intBitsToFloat5 = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
        float intBitsToFloat6 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
        float intBitsToFloat7 = Float.intBitsToFloat((int) (floatToRawIntBits2 >> 32));
        float intBitsToFloat8 = Float.intBitsToFloat((int) (floatToRawIntBits2 & 4294967295L));
        int size = list.size();
        int[] iArr = new int[size];
        for (int i14 = 0; i14 < size; i14++) {
            iArr[i14] = y.x(((s) list.get(i14)).f3588a);
        }
        if (list2 != null) {
            fArr = new float[list2.size()];
            Iterator it = list2.iterator();
            int i15 = 0;
            while (it.hasNext()) {
                fArr[i15] = ((Number) it.next()).floatValue();
                i15++;
            }
        } else {
            fArr = null;
        }
        return new LinearGradient(intBitsToFloat5, intBitsToFloat6, intBitsToFloat7, intBitsToFloat8, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (this.f3517c.equals(c0Var.f3517c) && s8.j.b(this.f3518d, c0Var.f3518d) && e3.b.c(this.e, c0Var.e) && e3.b.c(this.f3519f, c0Var.f3519f)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.f3517c.hashCode() * 31;
        List list = this.f3518d;
        if (list != null) {
            i10 = list.hashCode();
        } else {
            i10 = 0;
        }
        return Integer.hashCode(0) + a1.a.g(this.f3519f, a1.a.g(this.e, (hashCode + i10) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        long j7 = this.e;
        long j9 = (((j7 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L);
        String str2 = BuildConfig.FLAVOR;
        if (j9 == 0) {
            str = "start=" + ((Object) e3.b.h(j7)) + ", ";
        } else {
            str = BuildConfig.FLAVOR;
        }
        long j10 = this.f3519f;
        if (((((j10 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str2 = "end=" + ((Object) e3.b.h(j10)) + ", ";
        }
        return "LinearGradient(colors=" + this.f3517c + ", stops=" + this.f3518d + ", " + str + str2 + "tileMode=Clamp)";
    }
}
