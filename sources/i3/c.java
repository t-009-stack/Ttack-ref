package i3;

import a1.p1;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RenderNode;
import f3.s;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final p1 f4663a;

    /* renamed from: b, reason: collision with root package name */
    public final h3.b f4664b;

    /* renamed from: c, reason: collision with root package name */
    public final RenderNode f4665c;

    /* renamed from: d, reason: collision with root package name */
    public long f4666d;
    public Paint e;

    /* renamed from: f, reason: collision with root package name */
    public Matrix f4667f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4668g;

    /* renamed from: h, reason: collision with root package name */
    public float f4669h;

    /* renamed from: i, reason: collision with root package name */
    public int f4670i;

    /* renamed from: j, reason: collision with root package name */
    public float f4671j;

    /* renamed from: k, reason: collision with root package name */
    public float f4672k;

    /* renamed from: l, reason: collision with root package name */
    public float f4673l;

    /* renamed from: m, reason: collision with root package name */
    public float f4674m;

    /* renamed from: n, reason: collision with root package name */
    public long f4675n;

    /* renamed from: o, reason: collision with root package name */
    public long f4676o;

    /* renamed from: p, reason: collision with root package name */
    public float f4677p;

    /* renamed from: q, reason: collision with root package name */
    public float f4678q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f4679r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f4680s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4681t;

    /* renamed from: u, reason: collision with root package name */
    public int f4682u;

    public c() {
        p1 p1Var = new p1(21);
        h3.b bVar = new h3.b();
        this.f4663a = p1Var;
        this.f4664b = bVar;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.f4665c = renderNode;
        this.f4666d = 0L;
        renderNode.setClipToBounds(false);
        b(renderNode, 0);
        this.f4669h = 1.0f;
        this.f4670i = 3;
        this.f4671j = 1.0f;
        this.f4672k = 1.0f;
        long j7 = s.f3582b;
        this.f4675n = j7;
        this.f4676o = j7;
        this.f4678q = 8.0f;
        this.f4682u = 0;
    }

    public final void a() {
        boolean z3;
        boolean z10 = this.f4679r;
        boolean z11 = false;
        if (z10 && !this.f4668g) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z10 && this.f4668g) {
            z11 = true;
        }
        boolean z12 = this.f4680s;
        RenderNode renderNode = this.f4665c;
        if (z3 != z12) {
            this.f4680s = z3;
            renderNode.setClipToBounds(z3);
        }
        if (z11 != this.f4681t) {
            this.f4681t = z11;
            renderNode.setClipToOutline(z11);
        }
    }

    public final void b(RenderNode renderNode, int i10) {
        if (i10 == 1) {
            renderNode.setUseCompositingLayer(true, this.e);
            renderNode.setHasOverlappingRendering(true);
        } else if (i10 == 2) {
            renderNode.setUseCompositingLayer(false, this.e);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.e);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void c(boolean z3) {
        this.f4679r = z3;
        a();
    }

    public final void d() {
        int i10 = this.f4682u;
        RenderNode renderNode = this.f4665c;
        if (i10 != 1 && this.f4670i == 3) {
            b(renderNode, i10);
        } else {
            b(renderNode, 1);
        }
    }
}
