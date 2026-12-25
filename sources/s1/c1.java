package s1;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.oxprobabillity.hardtack.nj;
import f1.a3;
import f1.q1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c1 implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d9.x f8291a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f8292b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1.k f8293c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f8294d;

    public c1(d9.x xVar, k2.z0 z0Var, h1.k kVar, k2.z0 z0Var2) {
        this.f8291a = xVar;
        this.f8292b = z0Var;
        this.f8293c = kVar;
        this.f8294d = z0Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(r3.y yVar, h8.c cVar) {
        b1 b1Var = new b1(this.f8291a, this.f8292b, this.f8293c, null);
        nj njVar = new nj(this.f8294d, 13);
        f1.p0 p0Var = a3.f3321a;
        Object f10 = d9.z.f(new b2.e(yVar, b1Var, njVar, new q1(yVar), (h8.c) null), cVar);
        i8.a aVar = i8.a.P;
        c8.a0 a0Var = c8.a0.f1343a;
        if (f10 != aVar) {
            f10 = a0Var;
        }
        if (f10 == aVar) {
            return f10;
        }
        return a0Var;
    }
}
