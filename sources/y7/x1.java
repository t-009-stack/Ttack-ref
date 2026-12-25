package y7;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x1 {

    /* renamed from: a, reason: collision with root package name */
    public final z1 f10258a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f10259b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f10260c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f10261d;
    public final int[] e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f10262f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f10263g;

    /* renamed from: h, reason: collision with root package name */
    public final int[][] f10264h;

    /* renamed from: i, reason: collision with root package name */
    public final long[][] f10265i;

    public x1(z1 z1Var, d3 d3Var, int i10) {
        s8.j.f("profile", d3Var);
        this.f10258a = z1Var;
        int length = z1Var.f10290d.length;
        float[] fArr = new float[length];
        for (int i11 = 0; i11 < length; i11++) {
            fArr[i11] = j.b(this.f10258a, d3Var, i11, i10, false);
        }
        this.f10259b = fArr;
        int length2 = this.f10258a.f10290d.length;
        float[] fArr2 = new float[length2];
        for (int i12 = 0; i12 < length2; i12++) {
            fArr2[i12] = j.b(this.f10258a, d3Var, i12, i10, true);
        }
        this.f10260c = fArr2;
        int length3 = this.f10258a.f10289c.length;
        float[] fArr3 = new float[length3];
        Arrays.fill(fArr3, 0, length3, Float.POSITIVE_INFINITY);
        this.f10261d = fArr3;
        int[] iArr = this.f10258a.f10289c;
        this.e = new int[iArr.length];
        this.f10262f = new byte[iArr.length];
        this.f10263g = new boolean[iArr.length];
        this.f10264h = new int[4];
        this.f10265i = new long[4];
    }
}
