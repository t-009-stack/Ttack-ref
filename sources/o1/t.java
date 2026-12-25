package o1;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Range;
import k2.f1;
import k2.g1;
import n1.j0;
import s.n1;
import s.o1;
import s.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7033a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7034b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7035c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f7036d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f7037f;

    public t(int i10, float f10, a0 a0Var) {
        this.f7034b = a0Var;
        this.f7035c = new g1(i10);
        this.f7036d = new f1(f10);
        this.f7037f = new j0(i10, 30, 100);
    }

    public t(s.l lVar, t.b bVar) {
        Range range;
        o1 iVar;
        CameraCharacteristics.Key key;
        this.f7033a = false;
        this.f7037f = new n1(this);
        this.f7034b = lVar;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                range = (Range) bVar.a(key);
            } catch (AssertionError e) {
                f2.c.U("ZoomControl", "AssertionError, fail to get camera characteristic.", e);
                range = null;
            }
            if (range != null) {
                iVar = new e0.i(bVar);
                this.e = iVar;
                e3.a aVar = new e3.a(iVar.getMaxZoom(), iVar.getMinZoom());
                this.f7035c = aVar;
                aVar.g();
                this.f7036d = new androidx.lifecycle.z(new j0.a(aVar.d(), aVar.b(), aVar.c(), aVar.a()));
                lVar.h((n1) this.f7037f);
            }
        }
        iVar = new r0(1, bVar);
        this.e = iVar;
        e3.a aVar2 = new e3.a(iVar.getMaxZoom(), iVar.getMinZoom());
        this.f7035c = aVar2;
        aVar2.g();
        this.f7036d = new androidx.lifecycle.z(new j0.a(aVar2.d(), aVar2.b(), aVar2.c(), aVar2.a()));
        lVar.h((n1) this.f7037f);
    }
}
