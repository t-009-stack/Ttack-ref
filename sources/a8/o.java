package a8;

import a1.p1;
import com.github.luben.zstd.BuildConfig;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f237a;

    /* renamed from: b, reason: collision with root package name */
    public final List f238b;

    /* renamed from: c, reason: collision with root package name */
    public final c8.o f239c;

    /* renamed from: d, reason: collision with root package name */
    public final c8.o f240d;
    public final c8.o e;

    public o(byte[] bArr, List list) {
        this.f237a = bArr;
        this.f238b = list;
        final int i10 = 0;
        this.f239c = z.c.I(new r8.a(this) { // from class: a8.k
            public final /* synthetic */ o Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                int i11 = i10;
                o oVar = this.Q;
                switch (i11) {
                    case 0:
                        return new ra.e(oVar.f237a);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        byte[] bArr2 = new byte[32];
                        ua.b.h(((ra.e) oVar.f239c.getValue()).L().V, bArr2);
                        return bArr2;
                    default:
                        byte[] a10 = oVar.a();
                        SecureRandom secureRandom = f.f189a;
                        byte[] bytes = "hardtack-user-1".getBytes(a9.b.f263a);
                        s8.j.e("getBytes(...)", bytes);
                        byte[] copyOf = Arrays.copyOf(f.c(bytes, a10), 16);
                        s8.j.e("copyOf(...)", copyOf);
                        return new g1(u8.b.G(copyOf));
                }
            }
        });
        final int i11 = 1;
        this.f240d = z.c.I(new r8.a(this) { // from class: a8.k
            public final /* synthetic */ o Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                int i112 = i11;
                o oVar = this.Q;
                switch (i112) {
                    case 0:
                        return new ra.e(oVar.f237a);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        byte[] bArr2 = new byte[32];
                        ua.b.h(((ra.e) oVar.f239c.getValue()).L().V, bArr2);
                        return bArr2;
                    default:
                        byte[] a10 = oVar.a();
                        SecureRandom secureRandom = f.f189a;
                        byte[] bytes = "hardtack-user-1".getBytes(a9.b.f263a);
                        s8.j.e("getBytes(...)", bytes);
                        byte[] copyOf = Arrays.copyOf(f.c(bytes, a10), 16);
                        s8.j.e("copyOf(...)", copyOf);
                        return new g1(u8.b.G(copyOf));
                }
            }
        });
        final int i12 = 2;
        this.e = z.c.I(new r8.a(this) { // from class: a8.k
            public final /* synthetic */ o Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                int i112 = i12;
                o oVar = this.Q;
                switch (i112) {
                    case 0:
                        return new ra.e(oVar.f237a);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        byte[] bArr2 = new byte[32];
                        ua.b.h(((ra.e) oVar.f239c.getValue()).L().V, bArr2);
                        return bArr2;
                    default:
                        byte[] a10 = oVar.a();
                        SecureRandom secureRandom = f.f189a;
                        byte[] bytes = "hardtack-user-1".getBytes(a9.b.f263a);
                        s8.j.e("getBytes(...)", bytes);
                        byte[] copyOf = Arrays.copyOf(f.c(bytes, a10), 16);
                        s8.j.e("copyOf(...)", copyOf);
                        return new g1(u8.b.G(copyOf));
                }
            }
        });
    }

    public final byte[] a() {
        Object value = this.f240d.getValue();
        s8.j.e("getValue(...)", value);
        return (byte[]) value;
    }

    public final g1 b() {
        return (g1) this.e.getValue();
    }

    public final o c(long j7) {
        List v0;
        boolean z3;
        List list = this.f238b;
        int i10 = 0;
        if (!list.isEmpty() && j7 - ((l) list.get(0)).f232b <= 604800000) {
            v0 = list;
            z3 = false;
        } else {
            byte[] bArr = new byte[32];
            f.f189a.nextBytes(bArr);
            v0 = d8.o.v0(z.c.J(new l(j7, bArr)), list);
            z3 = true;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : v0) {
            int i11 = i10 + 1;
            if (i10 >= 0) {
                if (i10 == 0 || j7 - ((l) v0.get(i10 - 1)).f232b < 345600000) {
                    arrayList.add(obj);
                }
                i10 = i11;
            } else {
                z.c.P();
                throw null;
            }
        }
        if (!z3 && arrayList.size() == list.size()) {
            return null;
        }
        return new o(this.f237a, arrayList);
    }

    public final byte[] d() {
        p1 p1Var = new p1(1);
        p1Var.R(1);
        p1Var.N(this.f237a);
        List<l> list = this.f238b;
        p1Var.R(list.size());
        for (l lVar : list) {
            byte[] bArr = lVar.f231a;
            long j7 = lVar.f232b;
            p1Var.N(bArr);
            p1Var.Q(j7 >>> 32);
            p1Var.Q(4294967295L & j7);
        }
        return p1Var.I();
    }

    public final byte[] e(byte[] bArr) {
        SecureRandom secureRandom = f.f189a;
        ra.e eVar = (ra.e) this.f239c.getValue();
        s8.j.f("key", eVar);
        byte[] bArr2 = new byte[64];
        int length = bArr.length;
        byte[] bArr3 = new byte[32];
        ua.b.h(eVar.L().V, bArr3);
        byte[] bArr4 = eVar.V;
        la.d dVar = new la.d();
        byte[] bArr5 = new byte[64];
        dVar.update(bArr4, 0, 32);
        dVar.d(0, bArr5);
        byte[] bArr6 = new byte[32];
        ua.b.t(bArr5, bArr6);
        dVar.update(bArr5, 32, 32);
        dVar.update(bArr, 0, length);
        dVar.d(0, bArr5);
        byte[] u10 = ua.b.u(bArr5);
        byte[] bArr7 = new byte[32];
        cc.a aVar = new cc.a(11);
        ua.b.v(u10, aVar);
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        ta.a.m((int[]) aVar.f1402c, iArr2);
        ta.a.p(iArr2, (int[]) aVar.f1400a, iArr);
        ta.a.p(iArr2, (int[]) aVar.f1401b, iArr2);
        ta.a.r(iArr);
        ta.a.r(iArr2);
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[10];
        int[] iArr5 = new int[10];
        ta.a.v(iArr, iArr4);
        ta.a.v(iArr2, iArr5);
        ta.a.p(iArr4, iArr5, iArr3);
        ta.a.w(iArr4, iArr5, iArr4);
        ta.a.p(iArr3, ua.b.f8971h, iArr3);
        iArr3[0] = iArr3[0] + 1;
        ta.a.a(iArr3, iArr4, iArr3);
        ta.a.r(iArr3);
        ta.a.r(iArr5);
        int n9 = ta.a.n(iArr3) & (~ta.a.n(iArr5));
        ta.a.j(0, 0, bArr7, iArr2);
        ta.a.j(5, 16, bArr7, iArr2);
        bArr7[31] = (byte) (((iArr[0] & 1) << 7) | bArr7[31]);
        if (n9 != 0) {
            dVar.update(bArr7, 0, 32);
            dVar.update(bArr3, 0, 32);
            dVar.update(bArr, 0, length);
            dVar.d(0, bArr5);
            byte[] u11 = ua.b.u(bArr5);
            int[] iArr6 = new int[16];
            ua.b.a(u10, iArr6);
            ua.b.a(u11, new int[8]);
            ua.b.a(bArr6, new int[8]);
            long j7 = r0[0] & 4294967295L;
            long j9 = r0[1] & 4294967295L;
            long j10 = r0[2] & 4294967295L;
            long j11 = r0[3] & 4294967295L;
            long j12 = r0[4] & 4294967295L;
            long j13 = r0[5] & 4294967295L;
            long j14 = r0[6] & 4294967295L;
            long j15 = r0[7] & 4294967295L;
            long j16 = 0;
            int i10 = 0;
            for (int i11 = 8; i10 < i11; i11 = 8) {
                long j17 = j15;
                long j18 = r5[i10] & 4294967295L;
                long j19 = (j18 * j7) + (iArr6[i10] & 4294967295L);
                iArr6[i10] = (int) j19;
                int i12 = i10 + 1;
                long j20 = (j18 * j9) + (iArr6[i12] & 4294967295L) + (j19 >>> 32);
                int[] iArr7 = iArr6;
                iArr7[i12] = (int) j20;
                long j21 = (j18 * j10) + (iArr7[r2] & 4294967295L) + (j20 >>> 32);
                iArr7[i10 + 2] = (int) j21;
                long j22 = (j18 * j11) + (iArr7[r2] & 4294967295L) + (j21 >>> 32);
                iArr7[i10 + 3] = (int) j22;
                long j23 = (j18 * j12) + (iArr7[r2] & 4294967295L) + (j22 >>> 32);
                iArr7[i10 + 4] = (int) j23;
                long j24 = (j18 * j13) + (iArr7[r2] & 4294967295L) + (j23 >>> 32);
                iArr7[i10 + 5] = (int) j24;
                long j25 = (j18 * j14) + (iArr7[r2] & 4294967295L) + (j24 >>> 32);
                iArr7[i10 + 6] = (int) j25;
                long j26 = (j18 * j17) + (iArr7[r2] & 4294967295L) + (j25 >>> 32);
                iArr7[i10 + 7] = (int) j26;
                long j27 = (j26 >>> 32) + (iArr7[r15] & 4294967295L) + j16;
                iArr7[i10 + 8] = (int) j27;
                j16 = j27 >>> 32;
                i10 = i12;
                j15 = j17;
                iArr6 = iArr7;
            }
            int[] iArr8 = iArr6;
            byte[] bArr8 = new byte[64];
            for (int i13 = 0; i13 < 16; i13++) {
                ua.b.f(bArr8, iArr8[i13], i13 * 4);
            }
            byte[] u12 = ua.b.u(bArr8);
            System.arraycopy(bArr7, 0, bArr2, 0, 32);
            System.arraycopy(u12, 0, bArr2, 32, 32);
            return bArr2;
        }
        throw new IllegalStateException();
    }
}
