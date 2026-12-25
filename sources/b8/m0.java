package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f952a = new StringBuilder();

    /* renamed from: b, reason: collision with root package name */
    public int f953b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f954c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f955d;
    public int e;

    public final void a() {
        boolean c10 = c();
        StringBuilder sb2 = this.f952a;
        if (c10) {
            sb2.setLength(this.e);
        }
        b();
        if (sb2.length() >= 2 && sb2.charAt(sb2.length() - 2) != '\n') {
            d();
        }
    }

    public final void b() {
        this.f954c = c();
        this.f955d = false;
        if (this.f952a.length() != this.e && !c()) {
            d();
        }
    }

    public final boolean c() {
        StringBuilder sb2 = this.f952a;
        int length = sb2.length();
        int i10 = this.e;
        if (length == i10 + 1 && sb2.charAt(i10) == 8226) {
            return true;
        }
        return false;
    }

    public final void d() {
        StringBuilder sb2 = this.f952a;
        sb2.append('\n');
        this.f953b++;
        this.e = sb2.length();
        this.f954c = false;
        this.f955d = false;
    }
}
