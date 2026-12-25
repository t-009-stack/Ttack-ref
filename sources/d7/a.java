package d7;

import a7.p;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2919a;

    /* renamed from: b, reason: collision with root package name */
    public int f2920b;

    /* renamed from: c, reason: collision with root package name */
    public int f2921c;

    public /* synthetic */ a(int i10) {
        this.f2919a = i10;
    }

    public p a() {
        return new p(this.f2920b, this.f2921c);
    }

    public String toString() {
        switch (this.f2919a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("<");
                sb2.append(this.f2920b);
                sb2.append(' ');
                return a1.a.o(sb2, this.f2921c, '>');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a(int i10, int i11, int i12) {
        this.f2919a = i12;
        this.f2920b = i10;
        this.f2921c = i11;
    }
}
