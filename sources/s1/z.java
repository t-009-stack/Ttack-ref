package s1;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f8456a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r8.c f8457b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n4.v f8458c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4.p f8459d;
    public final /* synthetic */ u4.c e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8460f;

    public z(q0 q0Var, r8.c cVar, n4.v vVar, n4.p pVar, u4.c cVar2, int i10) {
        this.f8456a = q0Var;
        this.f8457b = cVar;
        this.f8458c = vVar;
        this.f8459d = pVar;
        this.e = cVar2;
        this.f8460f = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e3  */
    @Override // v3.n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v3.o0 c(v3.p0 r33, java.util.List r34, long r35) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.z.c(v3.p0, java.util.List, long):v3.o0");
    }

    @Override // v3.n0
    public final int h(v3.p pVar, List list, int i10) {
        q0 q0Var = this.f8456a;
        q0Var.f8394a.a(pVar.getLayoutDirection());
        cc.a aVar = q0Var.f8394a.f8439j;
        if (aVar != null) {
            return m0.o(aVar.c());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}
