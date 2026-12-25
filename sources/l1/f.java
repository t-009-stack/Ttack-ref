package l1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements n1.q {

    /* renamed from: a, reason: collision with root package name */
    public final w f6001a;

    public f(w wVar) {
        this.f6001a = wVar;
    }

    @Override // n1.q
    public final int a() {
        return this.f6001a.h().f6050n;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List, java.lang.Object] */
    @Override // n1.q
    public final int b() {
        return Math.min(a() - 1, ((q) d8.o.o0(this.f6001a.h().f6047k)).f6055a);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.lang.Object] */
    @Override // n1.q
    public final boolean c() {
        return !this.f6001a.h().f6047k.isEmpty();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    @Override // n1.q
    public final int d() {
        int i10;
        w wVar = this.f6001a;
        if (wVar.h().f6047k.isEmpty()) {
            return 0;
        }
        int A = f2.c.A(wVar.h());
        int q02 = f2.h.q0(wVar.h());
        if (q02 == 0 || (i10 = A / q02) < 1) {
            return 1;
        }
        return i10;
    }

    @Override // n1.q
    public final int e() {
        return Math.max(0, this.f6001a.e.f6074b.h());
    }
}
