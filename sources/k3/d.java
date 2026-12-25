package k3;

import com.github.luben.zstd.BuildConfig;
import f3.q0;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f5762a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5763b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5764c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5765d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final long f5766f;

    /* renamed from: g, reason: collision with root package name */
    public final int f5767g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f5768h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f5769i;

    /* renamed from: j, reason: collision with root package name */
    public final c f5770j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f5771k;

    public d(String str, float f10, float f11, float f12, float f13, long j7, int i10, boolean z3, int i11) {
        long j9;
        int i12;
        boolean z10;
        str = (i11 & 1) != 0 ? BuildConfig.FLAVOR : str;
        if ((i11 & 32) != 0) {
            j9 = f3.s.f3586g;
        } else {
            j9 = j7;
        }
        if ((i11 & 64) != 0) {
            i12 = 5;
        } else {
            i12 = i10;
        }
        if ((i11 & 128) != 0) {
            z10 = false;
        } else {
            z10 = z3;
        }
        this.f5762a = str;
        this.f5763b = f10;
        this.f5764c = f11;
        this.f5765d = f12;
        this.e = f13;
        this.f5766f = j9;
        this.f5767g = i12;
        this.f5768h = z10;
        ArrayList arrayList = new ArrayList();
        this.f5769i = arrayList;
        c cVar = new c(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.f5770j = cVar;
        arrayList.add(cVar);
    }

    public static void a(d dVar, ArrayList arrayList, q0 q0Var) {
        if (dVar.f5771k) {
            u3.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((c) dVar.f5769i.get(r0.size() - 1)).f5761j.add(new j0(BuildConfig.FLAVOR, arrayList, 0, q0Var, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final e b() {
        if (this.f5771k) {
            u3.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (true) {
            ArrayList arrayList = this.f5769i;
            if (arrayList.size() > 1) {
                if (this.f5771k) {
                    u3.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                }
                c cVar = (c) arrayList.remove(arrayList.size() - 1);
                ((c) arrayList.get(arrayList.size() - 1)).f5761j.add(new f0(cVar.f5753a, cVar.f5754b, cVar.f5755c, cVar.f5756d, cVar.e, cVar.f5757f, cVar.f5758g, cVar.f5759h, cVar.f5760i, cVar.f5761j));
            } else {
                c cVar2 = this.f5770j;
                e eVar = new e(this.f5762a, this.f5763b, this.f5764c, this.f5765d, this.e, new f0(cVar2.f5753a, cVar2.f5754b, cVar2.f5755c, cVar2.f5756d, cVar2.e, cVar2.f5757f, cVar2.f5758g, cVar2.f5759h, cVar2.f5760i, cVar2.f5761j), this.f5766f, this.f5767g, this.f5768h);
                this.f5771k = true;
                return eVar;
            }
        }
    }
}
