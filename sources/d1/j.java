package d1;

import android.content.Context;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2518a;

    /* renamed from: b, reason: collision with root package name */
    public final u4.c f2519b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2520c;

    /* renamed from: d, reason: collision with root package name */
    public final j1.j1 f2521d;

    public j(Context context, u4.c cVar, long j7, j1.j1 j1Var) {
        this.f2518a = context;
        this.f2519b = cVar;
        this.f2520c = j7;
        this.f2521d = j1Var;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!j.class.equals(cls)) {
            return false;
        }
        s8.j.d("null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory", obj);
        j jVar = (j) obj;
        if (s8.j.b(this.f2518a, jVar.f2518a) && s8.j.b(this.f2519b, jVar.f2519b) && f3.s.c(this.f2520c, jVar.f2520c) && s8.j.b(this.f2521d, jVar.f2521d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f2519b.hashCode() + (this.f2518a.hashCode() * 31)) * 31;
        int i10 = f3.s.f3587h;
        return this.f2521d.hashCode() + a1.a.g(this.f2520c, hashCode, 31);
    }
}
