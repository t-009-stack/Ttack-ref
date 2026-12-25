package k3;

import android.graphics.Path;
import android.graphics.PathMeasure;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends b0 {

    /* renamed from: b, reason: collision with root package name */
    public f3.p f5794b;

    /* renamed from: c, reason: collision with root package name */
    public float f5795c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public List f5796d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f5797f;

    /* renamed from: g, reason: collision with root package name */
    public f3.p f5798g;

    /* renamed from: h, reason: collision with root package name */
    public int f5799h;

    /* renamed from: i, reason: collision with root package name */
    public int f5800i;

    /* renamed from: j, reason: collision with root package name */
    public float f5801j;

    /* renamed from: k, reason: collision with root package name */
    public float f5802k;

    /* renamed from: l, reason: collision with root package name */
    public float f5803l;

    /* renamed from: m, reason: collision with root package name */
    public float f5804m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f5805n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5806o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f5807p;

    /* renamed from: q, reason: collision with root package name */
    public h3.i f5808q;

    /* renamed from: r, reason: collision with root package name */
    public final f3.i f5809r;

    /* renamed from: s, reason: collision with root package name */
    public f3.i f5810s;

    /* renamed from: t, reason: collision with root package name */
    public f3.i f5811t;

    /* renamed from: u, reason: collision with root package name */
    public final Object f5812u;

    public g() {
        int i10 = g0.f5813a;
        this.f5796d = d8.v.P;
        this.e = 1.0f;
        this.f5799h = 0;
        this.f5800i = 0;
        this.f5801j = 4.0f;
        this.f5803l = 1.0f;
        this.f5805n = true;
        this.f5806o = true;
        f3.i a10 = f3.l.a();
        this.f5809r = a10;
        this.f5810s = a10;
        this.f5812u = z.c.H(c8.h.Q, f.R);
    }

    @Override // k3.b0
    public final void a(h3.e eVar) {
        h3.i iVar;
        if (this.f5805n) {
            a.e(this.f5796d, this.f5809r);
            e();
        } else if (this.f5807p) {
            e();
        }
        this.f5805n = false;
        this.f5807p = false;
        f3.p pVar = this.f5794b;
        if (pVar != null) {
            h3.e.c0(eVar, this.f5810s, pVar, this.f5795c, null, 56);
        }
        f3.p pVar2 = this.f5798g;
        if (pVar2 != null) {
            h3.i iVar2 = this.f5808q;
            if (!this.f5806o && iVar2 != null) {
                iVar = iVar2;
            } else {
                h3.i iVar3 = new h3.i(this.f5797f, this.f5801j, this.f5799h, this.f5800i, null, 16);
                this.f5808q = iVar3;
                this.f5806o = false;
                iVar = iVar3;
            }
            h3.e.c0(eVar, this.f5810s, pVar2, this.e, iVar, 48);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [c8.g, java.lang.Object] */
    public final void e() {
        int i10;
        Path path;
        float f10 = this.f5802k;
        f3.i iVar = this.f5809r;
        if (f10 == 0.0f && this.f5803l == 1.0f) {
            this.f5810s = iVar;
            return;
        }
        if (s8.j.b(this.f5810s, iVar)) {
            this.f5810s = f3.l.a();
        } else {
            if (this.f5810s.f3537a.getFillType() == Path.FillType.EVEN_ODD) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.f5810s.f3537a.rewind();
            this.f5810s.j(i10);
        }
        ?? r02 = this.f5812u;
        PathMeasure pathMeasure = ((f3.k) r02.getValue()).f3544a;
        if (iVar != null) {
            path = iVar.f3537a;
        } else {
            path = null;
        }
        pathMeasure.setPath(path, false);
        float length = ((f3.k) r02.getValue()).f3544a.getLength();
        float f11 = this.f5802k;
        float f12 = this.f5804m;
        float f13 = ((f11 + f12) % 1.0f) * length;
        float f14 = ((this.f5803l + f12) % 1.0f) * length;
        if (f13 > f14) {
            f3.i iVar2 = this.f5811t;
            if (iVar2 == null) {
                iVar2 = f3.l.a();
                this.f5811t = iVar2;
            }
            iVar2.i();
            ((f3.k) r02.getValue()).a(f13, length, iVar2);
            f3.i.a(this.f5810s, iVar2);
            iVar2.i();
            ((f3.k) r02.getValue()).a(0.0f, f14, iVar2);
            f3.i.a(this.f5810s, iVar2);
            return;
        }
        ((f3.k) r02.getValue()).a(f13, f14, this.f5810s);
    }

    public final String toString() {
        return this.f5809r.toString();
    }
}
