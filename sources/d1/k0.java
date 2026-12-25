package d1;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2529a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2530b;

    /* renamed from: c, reason: collision with root package name */
    public long f2531c = 0;

    /* renamed from: d, reason: collision with root package name */
    public EdgeEffect f2532d;
    public EdgeEffect e;

    /* renamed from: f, reason: collision with root package name */
    public EdgeEffect f2533f;

    /* renamed from: g, reason: collision with root package name */
    public EdgeEffect f2534g;

    /* renamed from: h, reason: collision with root package name */
    public EdgeEffect f2535h;

    /* renamed from: i, reason: collision with root package name */
    public EdgeEffect f2536i;

    /* renamed from: j, reason: collision with root package name */
    public EdgeEffect f2537j;

    /* renamed from: k, reason: collision with root package name */
    public EdgeEffect f2538k;

    public k0(Context context, int i10) {
        this.f2529a = context;
        this.f2530b = i10;
    }

    public static boolean f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    public static boolean g(EdgeEffect edgeEffect) {
        float f10;
        boolean z3 = false;
        if (edgeEffect == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            f10 = l.b(edgeEffect);
        } else {
            f10 = 0.0f;
        }
        if (f10 == 0.0f) {
            z3 = true;
        }
        return !z3;
    }

    public final EdgeEffect a(f1.n1 n1Var) {
        EdgeEffect o0Var;
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f2529a;
        if (i10 >= 31) {
            o0Var = l.a(context);
        } else {
            o0Var = new o0(context);
        }
        o0Var.setColor(this.f2530b);
        if (!u4.l.a(this.f2531c, 0L)) {
            if (n1Var == f1.n1.P) {
                long j7 = this.f2531c;
                o0Var.setSize((int) (j7 >> 32), (int) (j7 & 4294967295L));
                return o0Var;
            }
            long j9 = this.f2531c;
            o0Var.setSize((int) (j9 & 4294967295L), (int) (j9 >> 32));
        }
        return o0Var;
    }

    public final EdgeEffect b() {
        EdgeEffect edgeEffect = this.e;
        if (edgeEffect == null) {
            EdgeEffect a10 = a(f1.n1.P);
            this.e = a10;
            return a10;
        }
        return edgeEffect;
    }

    public final EdgeEffect c() {
        EdgeEffect edgeEffect = this.f2533f;
        if (edgeEffect == null) {
            EdgeEffect a10 = a(f1.n1.Q);
            this.f2533f = a10;
            return a10;
        }
        return edgeEffect;
    }

    public final EdgeEffect d() {
        EdgeEffect edgeEffect = this.f2534g;
        if (edgeEffect == null) {
            EdgeEffect a10 = a(f1.n1.Q);
            this.f2534g = a10;
            return a10;
        }
        return edgeEffect;
    }

    public final EdgeEffect e() {
        EdgeEffect edgeEffect = this.f2532d;
        if (edgeEffect == null) {
            EdgeEffect a10 = a(f1.n1.P);
            this.f2532d = a10;
            return a10;
        }
        return edgeEffect;
    }
}
