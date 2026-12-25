package n0;

import android.graphics.Matrix;
import android.graphics.Rect;
import f0.c0;
import f0.h1;
import f0.v0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import z.i1;
import z.m1;
import z.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f6693a;

    /* renamed from: b, reason: collision with root package name */
    public final Matrix f6694b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6695c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f6696d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6697f;

    /* renamed from: g, reason: collision with root package name */
    public final f0.l f6698g;

    /* renamed from: h, reason: collision with root package name */
    public int f6699h;

    /* renamed from: i, reason: collision with root package name */
    public int f6700i;

    /* renamed from: k, reason: collision with root package name */
    public n1 f6702k;

    /* renamed from: l, reason: collision with root package name */
    public j f6703l;

    /* renamed from: j, reason: collision with root package name */
    public boolean f6701j = false;

    /* renamed from: m, reason: collision with root package name */
    public final HashSet f6704m = new HashSet();

    /* renamed from: n, reason: collision with root package name */
    public boolean f6705n = false;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f6706o = new ArrayList();

    public k(int i10, int i11, f0.l lVar, Matrix matrix, boolean z3, Rect rect, int i12, int i13, boolean z10) {
        this.f6697f = i10;
        this.f6693a = i11;
        this.f6698g = lVar;
        this.f6694b = matrix;
        this.f6695c = z3;
        this.f6696d = rect;
        this.f6700i = i12;
        this.f6699h = i13;
        this.e = z10;
        this.f6703l = new j(lVar.f3225a, i11);
    }

    public final void a() {
        f2.c.m("Edge is already closed.", !this.f6705n);
    }

    public final void b() {
        f2.a.e();
        this.f6703l.a();
        this.f6705n = true;
        this.f6706o.clear();
        this.f6704m.clear();
    }

    public final n1 c(c0 c0Var, boolean z3) {
        f2.a.e();
        a();
        f0.l lVar = this.f6698g;
        n1 n1Var = new n1(lVar.f3225a, c0Var, z3, lVar.f3227c, new e(this, 0));
        try {
            h1 h1Var = n1Var.f10510k;
            j jVar = this.f6703l;
            Objects.requireNonNull(jVar);
            if (jVar.g(h1Var, new f(jVar, 0))) {
                i0.i.d(jVar.e).a(new g(h1Var, 0), f2.g.w());
            }
            this.f6702k = n1Var;
            e();
            return n1Var;
        } catch (v0 e) {
            throw new AssertionError("Surface is somehow already closed", e);
        } catch (RuntimeException e10) {
            n1Var.c();
            throw e10;
        }
    }

    public final void d() {
        boolean z3;
        f2.a.e();
        a();
        j jVar = this.f6703l;
        jVar.getClass();
        f2.a.e();
        if (jVar.f6691q == null) {
            synchronized (jVar.f3299a) {
                z3 = jVar.f3301c;
            }
            if (!z3) {
                return;
            }
        }
        this.f6701j = false;
        this.f6703l.a();
        this.f6703l = new j(this.f6698g.f3225a, this.f6693a);
        Iterator it = this.f6704m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void e() {
        m1 m1Var;
        Executor executor;
        f2.a.e();
        z.j jVar = new z.j(this.f6696d, this.f6700i, this.f6699h, this.f6695c, this.f6694b, this.e);
        n1 n1Var = this.f6702k;
        if (n1Var != null) {
            synchronized (n1Var.f10501a) {
                n1Var.f10511l = jVar;
                m1Var = n1Var.f10512m;
                executor = n1Var.f10513n;
            }
            if (m1Var != null && executor != null) {
                executor.execute(new i1(m1Var, jVar, 0));
            }
        }
        ArrayList arrayList = this.f6706o;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((k5.a) obj).accept(jVar);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SurfaceEdge{targets=");
        sb2.append(this.f6697f);
        sb2.append(", format=");
        sb2.append(this.f6693a);
        sb2.append(", resolution=");
        sb2.append(this.f6698g.f3225a);
        sb2.append(", cropRect=");
        sb2.append(this.f6696d);
        sb2.append(", rotationDegrees=");
        sb2.append(this.f6700i);
        sb2.append(", mirroring=");
        sb2.append(this.e);
        sb2.append(", sensorToBufferTransform= ");
        Matrix matrix = this.f6694b;
        sb2.append(matrix);
        sb2.append(", rotationInTransform= ");
        sb2.append(g0.f.b(matrix));
        sb2.append(", isMirrorInTransform= ");
        sb2.append(g0.f.e(matrix));
        sb2.append(", isClosed=");
        sb2.append(this.f6705n);
        sb2.append('}');
        return sb2.toString();
    }
}
