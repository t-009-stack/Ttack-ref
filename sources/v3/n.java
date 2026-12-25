package v3;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9044a;

    /* renamed from: b, reason: collision with root package name */
    public final m f9045b;

    /* renamed from: c, reason: collision with root package name */
    public final m f9046c;

    /* renamed from: d, reason: collision with root package name */
    public final m f9047d;
    public final m e;

    /* renamed from: f, reason: collision with root package name */
    public final Serializable f9048f;

    public n(String str) {
        this.f9044a = 1;
        this.f9048f = str;
        this.f9045b = new m(1, null);
        this.f9046c = new m(0, null);
        this.f9047d = new m(1, null);
        this.e = new m(0, null);
    }

    public final m a() {
        switch (this.f9044a) {
            case 0:
                return this.e;
            default:
                return this.e;
        }
    }

    public final m b() {
        switch (this.f9044a) {
            case 0:
                return this.f9045b;
            default:
                return this.f9045b;
        }
    }

    public final m c() {
        switch (this.f9044a) {
            case 0:
                return this.f9047d;
            default:
                return this.f9047d;
        }
    }

    public final m d() {
        switch (this.f9044a) {
            case 0:
                return this.f9046c;
            default:
                return this.f9046c;
        }
    }

    public final String toString() {
        switch (this.f9044a) {
            case 0:
                n[] nVarArr = (n[]) this.f9048f;
                s8.j.f("<this>", nVarArr);
                StringBuilder sb2 = new StringBuilder();
                sb2.append((CharSequence) "innermostOf(");
                int i10 = 0;
                for (n nVar : nVarArr) {
                    i10++;
                    if (i10 > 1) {
                        sb2.append((CharSequence) ", ");
                    }
                    a.a.b(sb2, nVar, null);
                }
                sb2.append((CharSequence) ")");
                return sb2.toString();
            default:
                String str = (String) this.f9048f;
                if (str != null) {
                    return "RectRulers(" + str + ')';
                }
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(n[] nVarArr) {
        this.f9044a = 0;
        this.f9048f = nVarArr;
        int length = nVarArr.length;
        m[] mVarArr = new m[length];
        for (int i10 = 0; i10 < length; i10++) {
            mVarArr[i10] = ((n[]) this.f9048f)[i10].b();
        }
        this.f9045b = new m(1, new r1(mVarArr, 0));
        int length2 = ((n[]) this.f9048f).length;
        m[] mVarArr2 = new m[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            mVarArr2[i11] = ((n[]) this.f9048f)[i11].d();
        }
        this.f9046c = new m(0, new l(mVarArr2, 0));
        int length3 = ((n[]) this.f9048f).length;
        m[] mVarArr3 = new m[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            mVarArr3[i12] = ((n[]) this.f9048f)[i12].c();
        }
        this.f9047d = new m(1, new r1(mVarArr3, 1));
        int length4 = ((n[]) this.f9048f).length;
        m[] mVarArr4 = new m[length4];
        for (int i13 = 0; i13 < length4; i13++) {
            mVarArr4[i13] = ((n[]) this.f9048f)[i13].a();
        }
        this.e = new m(0, new l(mVarArr4, 1));
    }
}
