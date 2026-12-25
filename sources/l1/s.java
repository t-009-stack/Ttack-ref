package l1;

import com.github.luben.zstd.BuildConfig;
import k2.g1;
import n1.j0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6073a;

    /* renamed from: b, reason: collision with root package name */
    public final g1 f6074b;

    /* renamed from: c, reason: collision with root package name */
    public final g1 f6075c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6076d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public final j0 f6077f;

    public s(int i10, int i11, int i12) {
        this.f6073a = i12;
        switch (i12) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f6074b = new g1(i10);
                this.f6075c = new g1(i11);
                this.f6077f = new j0(i10, 90, 200);
                return;
            default:
                this.f6074b = new g1(i10);
                this.f6075c = new g1(i11);
                this.f6077f = new j0(i10, 30, 100);
                return;
        }
    }

    public final void a(int i10, int i11) {
        switch (this.f6073a) {
            case 0:
                if (i10 < 0.0f) {
                    i1.b.a("Index should be non-negative (" + i10 + ')');
                }
                this.f6074b.i(i10);
                this.f6077f.a(i10);
                this.f6075c.i(i11);
                return;
            default:
                if (i10 < 0.0f) {
                    i1.b.a("Index should be non-negative");
                }
                this.f6074b.i(i10);
                this.f6077f.a(i10);
                this.f6075c.i(i11);
                return;
        }
    }
}
