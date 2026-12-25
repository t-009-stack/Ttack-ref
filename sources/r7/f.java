package r7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends l0.a {
    public final boolean S;

    public f(c cVar, boolean z3) {
        super(cVar);
        this.S = z3;
    }

    public final a J() {
        a[] aVarArr = (a[]) this.R;
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        for (a aVar : aVarArr) {
            if (aVar != null) {
                aVar.b();
                int i10 = aVar.e % 30;
                int i11 = aVar.f7990f;
                if (!this.S) {
                    i11 += 2;
                }
                int i12 = i11 % 3;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 == 2) {
                            bVar.b(i10 + 1);
                        }
                    } else {
                        bVar4.b(i10 / 3);
                        bVar3.b(i10 % 3);
                    }
                } else {
                    bVar2.b((i10 * 3) + 1);
                }
            }
        }
        if (bVar.a().length != 0 && bVar2.a().length != 0 && bVar3.a().length != 0 && bVar4.a().length != 0 && bVar.a()[0] >= 1 && bVar2.a()[0] + bVar3.a()[0] >= 3 && bVar2.a()[0] + bVar3.a()[0] <= 90) {
            a aVar2 = new a(bVar.a()[0], bVar2.a()[0], bVar3.a()[0], bVar4.a()[0], 0);
            K(aVarArr, aVar2);
            return aVar2;
        }
        return null;
    }

    public final void K(a[] aVarArr, a aVar) {
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            a aVar2 = aVarArr[i10];
            if (aVar2 != null) {
                int i11 = aVar2.e % 30;
                int i12 = aVar2.f7990f;
                if (i12 > aVar.f7990f) {
                    aVarArr[i10] = null;
                } else {
                    if (!this.S) {
                        i12 += 2;
                    }
                    int i13 = i12 % 3;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            if (i13 == 2 && i11 + 1 != aVar.f7987b) {
                                aVarArr[i10] = null;
                            }
                        } else if (i11 / 3 != aVar.f7988c || i11 % 3 != aVar.e) {
                            aVarArr[i10] = null;
                        }
                    } else if ((i11 * 3) + 1 != aVar.f7989d) {
                        aVarArr[i10] = null;
                    }
                }
            }
        }
    }

    @Override // l0.a
    public final String toString() {
        return "IsLeft: " + this.S + '\n' + super.toString();
    }
}
