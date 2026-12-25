package s1;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final i4.g f8431a;

    /* renamed from: b, reason: collision with root package name */
    public final i4.p0 f8432b;
    public final boolean e;

    /* renamed from: g, reason: collision with root package name */
    public final u4.c f8436g;

    /* renamed from: h, reason: collision with root package name */
    public final m4.o f8437h;

    /* renamed from: j, reason: collision with root package name */
    public cc.a f8439j;

    /* renamed from: k, reason: collision with root package name */
    public u4.m f8440k;

    /* renamed from: c, reason: collision with root package name */
    public final int f8433c = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public final int f8434d = 1;

    /* renamed from: f, reason: collision with root package name */
    public final int f8435f = 1;

    /* renamed from: i, reason: collision with root package name */
    public final List f8438i = d8.v.P;

    public v0(i4.g gVar, i4.p0 p0Var, boolean z3, u4.c cVar, m4.o oVar, int i10) {
        this.f8431a = gVar;
        this.f8432b = p0Var;
        this.e = z3;
        this.f8436g = cVar;
        this.f8437h = oVar;
    }

    public final void a(u4.m mVar) {
        cc.a aVar = this.f8439j;
        if (aVar == null || mVar != this.f8440k || aVar.b()) {
            this.f8440k = mVar;
            aVar = new cc.a(this.f8431a, i4.f0.h(this.f8432b, mVar), this.f8438i, this.f8436g, this.f8437h);
        }
        this.f8439j = aVar;
    }
}
