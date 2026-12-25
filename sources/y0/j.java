package y0;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final v f9580a = new v(0);

    public static final v a(int... iArr) {
        v vVar = new v(iArr.length);
        int i10 = vVar.f9613b;
        if (i10 >= 0) {
            if (iArr.length == 0) {
                return vVar;
            }
            vVar.b(iArr.length + i10);
            int[] iArr2 = vVar.f9612a;
            int i11 = vVar.f9613b;
            if (i10 != i11) {
                d8.l.S(iArr.length + i10, i10, i11, iArr2, iArr2);
            }
            d8.l.W(i10, 0, 12, iArr, iArr2);
            vVar.f9613b += iArr.length;
            return vVar;
        }
        z0.a.d(BuildConfig.FLAVOR);
        throw null;
    }
}
