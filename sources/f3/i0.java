package f3;

import android.graphics.DashPathEffect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 {
    public static j a(float[] fArr) {
        return new j(new DashPathEffect(fArr, 0.0f));
    }

    public static c0 b(List list) {
        return new c0(list, null, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) & 4294967295L));
    }

    public static c0 c(c8.j[] jVarArr) {
        c8.j[] jVarArr2 = (c8.j[]) Arrays.copyOf(jVarArr, jVarArr.length);
        long floatToRawIntBits = (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) & 4294967295L);
        ArrayList arrayList = new ArrayList(jVarArr2.length);
        for (c8.j jVar : jVarArr2) {
            arrayList.add(new s(((s) jVar.Q).f3588a));
        }
        ArrayList arrayList2 = new ArrayList(jVarArr2.length);
        for (c8.j jVar2 : jVarArr2) {
            arrayList2.add(Float.valueOf(((Number) jVar2.P).floatValue()));
        }
        return new c0(arrayList, arrayList2, floatToRawIntBits, floatToRawIntBits2);
    }
}
