package m1;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final r f6486a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6487b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6488c;

    /* renamed from: d, reason: collision with root package name */
    public final k f6489d;
    public final f3.g e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f6490f;

    public l(r rVar, int i10, int i11, k kVar, f3.g gVar) {
        this.f6490f = rVar;
        this.f6486a = rVar;
        this.f6487b = i10;
        this.f6488c = i11;
        this.f6489d = kVar;
        this.e = gVar;
    }

    public final long a(int i10, int i11) {
        int i12;
        r rVar = this.f6486a;
        int[] iArr = rVar.f6538a;
        if (i11 == 1) {
            i12 = iArr[i10];
        } else {
            int i13 = (i11 + i10) - 1;
            int[] iArr2 = rVar.f6539b;
            i12 = (iArr2[i13] + iArr[i13]) - iArr2[i10];
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if (i12 < 0) {
            u4.i.a("width must be >= 0");
        }
        return u4.b.h(i12, i12, 0, Integer.MAX_VALUE);
    }

    public final p b(int i10) {
        int i11;
        i5.i r4 = this.e.r(i10);
        int i12 = r4.f4840a;
        List list = r4.f4841b;
        int size = list.size();
        if (size != 0 && i12 + size != this.f6487b) {
            i11 = this.f6488c;
        } else {
            i11 = 0;
        }
        o[] oVarArr = new o[size];
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            int i15 = (int) ((b) list.get(i14)).f6462a;
            o e = this.f6489d.e(i12 + i14, i13, i15, i11, a(i13, i15));
            i13 += i15;
            oVarArr[i14] = e;
        }
        return new p(i10, oVarArr, this.f6490f, r4.f4841b, i11);
    }
}
