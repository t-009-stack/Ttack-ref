package l2;

import com.github.luben.zstd.BuildConfig;
import k2.j2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f6137a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6138b;

    public j0(int i10, int i11) {
        this.f6137a = i10;
        this.f6138b = i11;
    }

    public abstract void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var);

    public k2.a b(dc.a aVar) {
        return null;
    }

    public final String toString() {
        String b10 = s8.u.a(getClass()).b();
        if (b10 == null) {
            return BuildConfig.FLAVOR;
        }
        return b10;
    }

    public /* synthetic */ j0(int i10, int i11, int i12) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }
}
