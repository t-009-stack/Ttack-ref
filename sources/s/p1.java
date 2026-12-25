package s;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final t.b f8225a;

    /* renamed from: b, reason: collision with root package name */
    public final h0.k f8226b;

    /* renamed from: c, reason: collision with root package name */
    public final a8.u0 f8227c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f8228d = false;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8229f;

    /* renamed from: g, reason: collision with root package name */
    public f0.q0 f8230g;

    /* renamed from: h, reason: collision with root package name */
    public f0.h1 f8231h;

    /* renamed from: i, reason: collision with root package name */
    public l0.a f8232i;

    public p1(t.b bVar, h0.k kVar) {
        boolean z3;
        this.e = false;
        this.f8229f = false;
        this.f8225a = bVar;
        this.f8226b = kVar;
        int[] iArr = (int[]) bVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 4) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        this.e = z3;
        this.f8229f = v.a.f8981a.j(ZslDisablerQuirk.class) != null;
        this.f8227c = new a8.u0(new b1.z(17));
    }

    public final void a() {
        f0.q0 q0Var = this.f8230g;
        if (q0Var != null) {
            q0Var.k();
            this.f8230g = null;
        }
        l0.a aVar = this.f8232i;
        if (aVar != null) {
            ((AtomicBoolean) aVar.R).set(false);
            this.f8232i = null;
        }
        b();
        f0.h1 h1Var = this.f8231h;
        if (h1Var != null) {
            h1Var.a();
            this.f8231h = null;
        }
    }

    public final void b() {
        boolean isEmpty;
        a8.u0 u0Var = this.f8227c;
        while (true) {
            synchronized (u0Var.Q) {
                isEmpty = ((ArrayDeque) u0Var.R).isEmpty();
            }
            if (!isEmpty) {
                ((z.x0) u0Var.i()).close();
            } else {
                return;
            }
        }
    }
}
