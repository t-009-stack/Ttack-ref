package m1;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f6532a;

    /* renamed from: b, reason: collision with root package name */
    public final o[] f6533b;

    /* renamed from: c, reason: collision with root package name */
    public final r f6534c;

    /* renamed from: d, reason: collision with root package name */
    public final List f6535d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6536f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6537g;

    public p(int i10, o[] oVarArr, r rVar, List list, int i11) {
        this.f6532a = i10;
        this.f6533b = oVarArr;
        this.f6534c = rVar;
        this.f6535d = list;
        this.e = i11;
        int i12 = 0;
        for (o oVar : oVarArr) {
            i12 = Math.max(i12, oVar.f6524k);
        }
        this.f6536f = i12;
        int i13 = i12 + this.e;
        this.f6537g = i13 >= 0 ? i13 : 0;
    }

    public final o[] a(int i10, int i11, int i12) {
        o[] oVarArr = this.f6533b;
        int length = oVarArr.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < length) {
            o oVar = oVarArr[i13];
            int i16 = i14 + 1;
            int i17 = (int) ((b) this.f6535d.get(i14)).f6462a;
            oVar.l(i10, this.f6534c.f6539b[i15], i11, i12, this.f6532a, i15);
            i15 += i17;
            i13++;
            i14 = i16;
        }
        return oVarArr;
    }
}
