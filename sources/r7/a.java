package r7;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7986a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7987b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7988c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7989d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public int f7990f;

    public a(int i10, int i11, int i12, int i13, int i14) {
        this.f7986a = i14;
        switch (i14) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f7990f = -1;
                this.f7987b = i10;
                this.f7988c = i11;
                this.f7989d = i12;
                this.e = i13;
                return;
            default:
                this.f7987b = i10;
                this.f7988c = i13;
                this.f7989d = i11;
                this.e = i12;
                this.f7990f = i11 + i12;
                return;
        }
    }

    public boolean a(int i10) {
        if (i10 != -1) {
            if (this.f7989d == (i10 % 3) * 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void b() {
        this.f7990f = (this.f7989d / 3) + ((this.e / 30) * 3);
    }

    public String toString() {
        switch (this.f7986a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.f7990f + "|" + this.e;
            default:
                return super.toString();
        }
    }
}
