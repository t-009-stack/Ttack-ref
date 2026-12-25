package m1;

import java.util.List;
import n1.f0;
import n1.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends h0 {

    /* renamed from: b, reason: collision with root package name */
    public final h f6479b;

    /* renamed from: c, reason: collision with root package name */
    public final f0 f6480c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6481d;
    public final /* synthetic */ f0 e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f6482f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6483g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f6484h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f6485i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(h hVar, f0 f0Var, int i10, v vVar, int i11, int i12, long j7) {
        super(0);
        this.e = f0Var;
        this.f6482f = vVar;
        this.f6483g = i11;
        this.f6484h = i12;
        this.f6485i = j7;
        this.f6479b = hVar;
        this.f6480c = f0Var;
        this.f6481d = i10;
    }

    public final o e(int i10, int i11, int i12, int i13, long j7) {
        int i14;
        h hVar = this.f6479b;
        Object b10 = hVar.b(i10);
        Object j9 = hVar.f6475b.j(i10);
        List c10 = c(this.f6480c, i10, j7);
        if (u4.a.f(j7)) {
            i14 = u4.a.j(j7);
        } else {
            if (!u4.a.e(j7)) {
                i1.b.a("does not have fixed height");
            }
            i14 = u4.a.i(j7);
        }
        u4.m layoutDirection = this.e.Q.getLayoutDirection();
        n1.w wVar = this.f6482f.f6553m;
        return new o(i10, b10, i14, i13, layoutDirection, this.f6483g, this.f6484h, c10, this.f6485i, j9, wVar, j7, i11, i12);
    }
}
