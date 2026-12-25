package androidx.lifecycle;

import f0.l1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public final z f465a;

    /* renamed from: b, reason: collision with root package name */
    public final l1 f466b;

    /* renamed from: c, reason: collision with root package name */
    public int f467c = -1;

    public a0(z zVar, l1 l1Var) {
        this.f465a = zVar;
        this.f466b = l1Var;
    }

    @Override // androidx.lifecycle.c0
    public final void a(Object obj) {
        int i10 = this.f467c;
        int i11 = this.f465a.f514g;
        if (i10 != i11) {
            this.f467c = i11;
            this.f466b.a(obj);
        }
    }

    public final void b() {
        this.f465a.g(this);
    }
}
