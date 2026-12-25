package b;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f518a;

    /* renamed from: b, reason: collision with root package name */
    public final float f519b;

    /* renamed from: c, reason: collision with root package name */
    public final float f520c;

    /* renamed from: d, reason: collision with root package name */
    public final int f521d;
    public final long e;

    public a(b6.b bVar) {
        s8.j.f("navigationEvent", bVar);
        float f10 = bVar.f827c;
        float f11 = bVar.f828d;
        float f12 = bVar.f826b;
        int i10 = bVar.f825a;
        long j7 = bVar.e;
        this.f518a = f10;
        this.f519b = f11;
        this.f520c = f12;
        this.f521d = i10;
        this.e = j7;
    }

    public final String toString() {
        return "BackEventCompat(touchX=" + this.f518a + ", touchY=" + this.f519b + ", progress=" + this.f520c + ", swipeEdge=" + this.f521d + ", frameTimeMillis=" + this.e + ')';
    }
}
