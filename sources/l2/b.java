package l2;

import java.util.ArrayList;
import k2.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final k2.r f6109a;

    /* renamed from: b, reason: collision with root package name */
    public a f6110b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6111c;

    /* renamed from: f, reason: collision with root package name */
    public int f6113f;

    /* renamed from: g, reason: collision with root package name */
    public int f6114g;

    /* renamed from: l, reason: collision with root package name */
    public int f6119l;

    /* renamed from: d, reason: collision with root package name */
    public final o0 f6112d = new o0(0, (byte) 0);
    public boolean e = true;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f6115h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public int f6116i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f6117j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f6118k = -1;

    public b(k2.r rVar, a aVar) {
        this.f6109a = rVar;
        this.f6110b = aVar;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.f6115h;
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        } else {
            this.f6114g++;
        }
    }

    public final void b() {
        int i10 = this.f6114g;
        if (i10 > 0) {
            l0 l0Var = this.f6110b.f6107h;
            l0Var.Z(h0.f6133c);
            l0Var.f6143j[l0Var.f6144k - l0Var.f6141h[l0Var.f6142i - 1].f6137a] = i10;
            this.f6114g = 0;
        }
        ArrayList arrayList = this.f6115h;
        if (!arrayList.isEmpty()) {
            a aVar = this.f6110b;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i11 = 0; i11 < size; i11++) {
                objArr[i11] = arrayList.get(i11);
            }
            aVar.getClass();
            if (size != 0) {
                l0 l0Var2 = aVar.f6107h;
                l0Var2.Z(k.f6139c);
                f2.b.C(l0Var2, 0, objArr);
            }
            arrayList.clear();
        }
    }

    public final void c() {
        int i10 = this.f6119l;
        if (i10 > 0) {
            int i11 = this.f6116i;
            if (i11 >= 0) {
                b();
                l0 l0Var = this.f6110b.f6107h;
                l0Var.Z(z.f6163c);
                int i12 = l0Var.f6144k - l0Var.f6141h[l0Var.f6142i - 1].f6137a;
                int[] iArr = l0Var.f6143j;
                iArr[i12] = i11;
                iArr[i12 + 1] = i10;
                this.f6116i = -1;
            } else {
                int i13 = this.f6118k;
                int i14 = this.f6117j;
                b();
                l0 l0Var2 = this.f6110b.f6107h;
                l0Var2.Z(v.f6159c);
                int i15 = l0Var2.f6144k - l0Var2.f6141h[l0Var2.f6142i - 1].f6137a;
                int[] iArr2 = l0Var2.f6143j;
                iArr2[i15 + 1] = i13;
                iArr2[i15] = i14;
                iArr2[i15 + 2] = i10;
                this.f6117j = -1;
                this.f6118k = -1;
            }
            this.f6119l = 0;
        }
    }

    public final void d(boolean z3) {
        int i10;
        k2.r rVar = this.f6109a;
        if (z3) {
            i10 = rVar.G.f5561i;
        } else {
            i10 = rVar.G.f5559g;
        }
        int i11 = i10 - this.f6113f;
        if (i11 < 0) {
            k2.u.a("Tried to seek backward");
        }
        if (i11 > 0) {
            l0 l0Var = this.f6110b.f6107h;
            l0Var.Z(d.f6124c);
            l0Var.f6143j[l0Var.f6144k - l0Var.f6141h[l0Var.f6142i - 1].f6137a] = i11;
            this.f6113f = i10;
        }
    }

    public final void e(int i10, int i11) {
        boolean z3;
        if (i11 > 0) {
            if (i10 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                k2.u.a("Invalid remove index " + i10);
            }
            if (this.f6116i == i10) {
                this.f6119l += i11;
                return;
            }
            c();
            this.f6116i = i10;
            this.f6119l = i11;
        }
    }
}
