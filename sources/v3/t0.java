package v3;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 implements p1 {
    public static final t0 Q = new t0(0);
    public final /* synthetic */ int P;

    public /* synthetic */ t0(int i10) {
        this.P = i10;
    }

    public long a(long j7, long j9) {
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                float max = Math.max(Float.intBitsToFloat((int) (j9 >> 32)) / Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j9 & 4294967295L)) / Float.intBitsToFloat((int) (j7 & 4294967295L)));
                long floatToRawIntBits = (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max) & 4294967295L);
                int i10 = g1.f9026a;
                return floatToRawIntBits;
            case Logger.VERBOSE /* 2 */:
                float intBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32)) / Float.intBitsToFloat((int) (j7 >> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L)) / Float.intBitsToFloat((int) (j7 & 4294967295L));
                long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
                int i11 = g1.f9026a;
                return floatToRawIntBits2;
            case Logger.DEBUG /* 3 */:
                float c10 = x.c(j7, j9);
                long floatToRawIntBits3 = (Float.floatToRawIntBits(c10) << 32) | (Float.floatToRawIntBits(c10) & 4294967295L);
                int i12 = g1.f9026a;
                return floatToRawIntBits3;
            default:
                if (Float.intBitsToFloat((int) (j7 >> 32)) <= Float.intBitsToFloat((int) (j9 >> 32)) && Float.intBitsToFloat((int) (j7 & 4294967295L)) <= Float.intBitsToFloat((int) (j9 & 4294967295L))) {
                    long floatToRawIntBits4 = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
                    int i13 = g1.f9026a;
                    return floatToRawIntBits4;
                }
                float c11 = x.c(j7, j9);
                long floatToRawIntBits5 = (Float.floatToRawIntBits(c11) << 32) | (Float.floatToRawIntBits(c11) & 4294967295L);
                int i14 = g1.f9026a;
                return floatToRawIntBits5;
        }
    }

    @Override // v3.p1
    public void l(o1 o1Var) {
        o1Var.clear();
    }

    @Override // v3.p1
    public boolean n(Object obj, Object obj2) {
        return false;
    }

    public String toString() {
        switch (this.P) {
            case 5:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
