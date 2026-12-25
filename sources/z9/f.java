package z9;

import g2.g;
import java.util.ArrayList;
import s.b1;
import s8.j;
import u9.m;
import u9.n;
import u9.t;
import y9.i;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final i f10719a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f10720b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10721c;

    /* renamed from: d, reason: collision with root package name */
    public final g f10722d;
    public final b1 e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10723f;

    /* renamed from: g, reason: collision with root package name */
    public final int f10724g;

    /* renamed from: h, reason: collision with root package name */
    public final int f10725h;

    /* renamed from: i, reason: collision with root package name */
    public int f10726i;

    public f(i iVar, ArrayList arrayList, int i10, g gVar, b1 b1Var, int i11, int i12, int i13) {
        this.f10719a = iVar;
        this.f10720b = arrayList;
        this.f10721c = i10;
        this.f10722d = gVar;
        this.e = b1Var;
        this.f10723f = i11;
        this.f10724g = i12;
        this.f10725h = i13;
    }

    public static f a(f fVar, int i10, g gVar, b1 b1Var, int i11) {
        if ((i11 & 1) != 0) {
            i10 = fVar.f10721c;
        }
        int i12 = i10;
        if ((i11 & 2) != 0) {
            gVar = fVar.f10722d;
        }
        g gVar2 = gVar;
        if ((i11 & 4) != 0) {
            b1Var = fVar.e;
        }
        b1 b1Var2 = b1Var;
        int i13 = fVar.f10723f;
        int i14 = fVar.f10724g;
        int i15 = fVar.f10725h;
        j.f("request", b1Var2);
        return new f(fVar.f10719a, fVar.f10720b, i12, gVar2, b1Var2, i13, i14, i15);
    }

    public final t b(b1 b1Var) {
        j.f("request", b1Var);
        ArrayList arrayList = this.f10720b;
        int size = arrayList.size();
        int i10 = this.f10721c;
        if (i10 < size) {
            this.f10726i++;
            g gVar = this.f10722d;
            if (gVar != null) {
                if (((y9.e) gVar.f3803c).b((m) b1Var.f8083b)) {
                    if (this.f10726i != 1) {
                        throw new IllegalStateException(("network interceptor " + arrayList.get(i10 - 1) + " must call proceed() exactly once").toString());
                    }
                } else {
                    throw new IllegalStateException(("network interceptor " + arrayList.get(i10 - 1) + " must retain the same host and port").toString());
                }
            }
            int i11 = i10 + 1;
            f a10 = a(this, i11, null, b1Var, 58);
            n nVar = (n) arrayList.get(i10);
            t a11 = nVar.a(a10);
            if (a11 != null) {
                if (gVar != null && i11 < arrayList.size() && a10.f10726i != 1) {
                    throw new IllegalStateException(("network interceptor " + nVar + " must call proceed() exactly once").toString());
                }
                if (a11.V != null) {
                    return a11;
                }
                throw new IllegalStateException(("interceptor " + nVar + " returned a response with no body").toString());
            }
            throw new NullPointerException("interceptor " + nVar + " returned null");
        }
        throw new IllegalStateException("Check failed.");
    }
}
