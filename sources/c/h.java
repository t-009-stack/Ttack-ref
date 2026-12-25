package c;

import b.c0;
import b.v;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f1168a = new c0(this);

    /* renamed from: b, reason: collision with root package name */
    public final d.a f1169b;

    /* renamed from: c, reason: collision with root package name */
    public r8.a f1170c;

    public h(c cVar) {
        this.f1169b = new d.a(this, cVar);
    }

    public final void a(boolean z3) {
        boolean z10;
        c0 c0Var = this.f1168a;
        c0Var.f554b = z3;
        ArrayList arrayList = c0Var.f553a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            v vVar = (v) obj;
            if (vVar.e && z3) {
                z10 = true;
            } else {
                z10 = false;
            }
            vVar.f(z10);
        }
        this.f1169b.f(z3);
    }
}
