package b9;

import java.io.InputStream;
import wb.m;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements i, wb.j, wb.i {
    public long P;
    public int Q;

    @Override // wb.i
    public boolean a() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object, ec.c] */
    @Override // wb.j
    public InputStream b(InputStream inputStream, wb.a aVar) {
        ec.a aVar2;
        int i10 = this.Q;
        long j7 = this.P;
        if (j7 == 4) {
            ?? obj = new Object();
            obj.f3115b = 0;
            obj.f3114a = i10 + 5;
            aVar2 = obj;
        } else if (j7 == 5) {
            ec.a aVar3 = new ec.a(4);
            aVar3.f3111b = i10;
            aVar2 = aVar3;
        } else if (j7 == 6) {
            ec.a aVar4 = new ec.a(0);
            aVar4.f3111b = i10;
            aVar2 = aVar4;
        } else if (j7 == 7) {
            ec.a aVar5 = new ec.a(2);
            aVar5.f3111b = i10 + 8;
            aVar2 = aVar5;
        } else if (j7 == 8) {
            ec.a aVar6 = new ec.a(3);
            aVar6.f3111b = i10 + 4;
            aVar2 = aVar6;
        } else if (j7 == 9) {
            ec.a aVar7 = new ec.a(6);
            aVar7.f3111b = i10;
            aVar2 = aVar7;
        } else if (j7 == 10) {
            ec.a aVar8 = new ec.a(1);
            aVar8.f3111b = i10;
            aVar2 = aVar8;
        } else if (j7 == 11) {
            ec.a aVar9 = new ec.a(5);
            aVar9.f3111b = i10;
            aVar2 = aVar9;
        } else {
            aVar2 = null;
        }
        return new m(inputStream, aVar2);
    }

    @Override // wb.j
    public int c() {
        int i10 = m.Y;
        return 5;
    }

    @Override // wb.i
    public boolean d() {
        return true;
    }

    @Override // wb.i
    public boolean e() {
        return false;
    }

    @Override // b9.i
    public d toInstant() {
        long j7 = this.P;
        d dVar = d.R;
        d dVar2 = d.R;
        if (j7 >= dVar2.P) {
            d dVar3 = d.S;
            if (j7 <= dVar3.P) {
                long j9 = this.Q;
                long j10 = j9 / 1000000000;
                if ((j9 ^ 1000000000) < 0 && j10 * 1000000000 != j9) {
                    j10--;
                }
                long j11 = j7 + j10;
                if ((j7 ^ j11) < 0 && (j10 ^ j7) >= 0) {
                    if (j7 <= 0) {
                        return dVar2;
                    }
                    return dVar3;
                }
                if (j11 >= -31557014167219200L) {
                    if (j11 <= 31556889864403199L) {
                        long j12 = j9 % 1000000000;
                        return new d(j11, (int) (j12 + ((((j12 ^ 1000000000) & ((-j12) | j12)) >> 63) & 1000000000)));
                    }
                    return dVar3;
                }
                return dVar2;
            }
        }
        throw new e("The parsed date is outside the range representable by Instant (Unix epoch second " + j7 + ')');
    }
}
