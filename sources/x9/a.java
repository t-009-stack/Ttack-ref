package x9;

import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f9520a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9521b;

    /* renamed from: c, reason: collision with root package name */
    public b f9522c;

    /* renamed from: d, reason: collision with root package name */
    public long f9523d;

    public a(String str, boolean z3) {
        j.f("name", str);
        this.f9520a = str;
        this.f9521b = z3;
        this.f9523d = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.f9520a;
    }
}
