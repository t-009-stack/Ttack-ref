package x1;

import android.view.ActionMode;
import android.view.View;
import c8.a0;
import com.oxprobabillity.hardtack.l0;
import com.oxprobabillity.hardtack.p6;
import d1.g1;
import d1.k1;
import d9.z;
import w2.u;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements z1.f {

    /* renamed from: a, reason: collision with root package name */
    public final View f9237a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.c f9238b;

    /* renamed from: c, reason: collision with root package name */
    public final r8.a f9239c;

    /* renamed from: d, reason: collision with root package name */
    public final k1 f9240d = new k1();
    public final u e = new u(new a(this, 0));

    /* renamed from: f, reason: collision with root package name */
    public final a f9241f = new a(this, 1);

    /* renamed from: g, reason: collision with root package name */
    public final a f9242g = new a(this, 2);

    /* renamed from: h, reason: collision with root package name */
    public ActionMode f9243h;

    /* renamed from: i, reason: collision with root package name */
    public l0 f9244i;

    /* renamed from: j, reason: collision with root package name */
    public Runnable f9245j;

    public f(View view, r8.c cVar, r8.a aVar) {
        this.f9237a = view;
        this.f9238b = cVar;
        this.f9239c = aVar;
    }

    @Override // z1.f
    public final Object a(z1.e eVar, j8.i iVar) {
        i2.k kVar = new i2.k(this, eVar, null, 2);
        g1 g1Var = g1.P;
        k1 k1Var = this.f9240d;
        k1Var.getClass();
        Object f10 = z.f(new p6(g1Var, k1Var, kVar, (h8.c) null), iVar);
        if (f10 == i8.a.P) {
            return f10;
        }
        return a0.f1343a;
    }
}
