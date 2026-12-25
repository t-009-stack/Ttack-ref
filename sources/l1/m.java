package l1;

import java.util.List;
import n1.f0;
import n1.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends h0 {

    /* renamed from: b, reason: collision with root package name */
    public final k f6015b;

    /* renamed from: c, reason: collision with root package name */
    public final f0 f6016c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6017d;
    public final /* synthetic */ boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f6018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6019g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f6020h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y2.d f6021i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ y2.i f6022j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f6023k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f6024l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f6025m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f6026n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w f6027o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(long j7, boolean z3, k kVar, f0 f0Var, int i10, int i11, y2.d dVar, y2.i iVar, boolean z10, int i12, int i13, long j9, w wVar) {
        super(0);
        int i14;
        this.e = z3;
        this.f6018f = f0Var;
        this.f6019g = i10;
        this.f6020h = i11;
        this.f6021i = dVar;
        this.f6022j = iVar;
        this.f6023k = z10;
        this.f6024l = i12;
        this.f6025m = i13;
        this.f6026n = j9;
        this.f6027o = wVar;
        this.f6015b = kVar;
        this.f6016c = f0Var;
        if (z3) {
            i14 = u4.a.h(j7);
        } else {
            i14 = Integer.MAX_VALUE;
        }
        this.f6017d = u4.b.b(i14, z3 ? Integer.MAX_VALUE : u4.a.g(j7), 5);
    }

    public final q e(long j7, int i10) {
        int i11;
        k kVar = this.f6015b;
        Object b10 = kVar.b(i10);
        Object j9 = kVar.f6007b.j(i10);
        List c10 = c(this.f6016c, i10, j7);
        if (i10 == this.f6019g - 1) {
            i11 = 0;
        } else {
            i11 = this.f6020h;
        }
        return new q(i10, c10, this.e, this.f6021i, this.f6022j, this.f6018f.Q.getLayoutDirection(), this.f6023k, this.f6024l, this.f6025m, i11, this.f6026n, b10, j9, this.f6027o.f6096n, j7);
    }
}
