package a8;

import a1.p1;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f261a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f262b;

    static {
        Charset charset = a9.b.f263a;
        byte[] bytes = "hardtack-direct-1".getBytes(charset);
        s8.j.e("getBytes(...)", bytes);
        f261a = bytes;
        byte[] bytes2 = "hardtack-signed-1".getBytes(charset);
        s8.j.e("getBytes(...)", bytes2);
        f262b = bytes2;
    }

    public static byte[] a(g1 g1Var, long j7) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] K = u8.b.K(g1Var.f203a);
        s8.j.c(K);
        byteArrayOutputStream.write(K, 0, K.length);
        int i10 = 24;
        int Q = f2.h.Q(24, 0, -8);
        if (Q <= 24) {
            while (true) {
                byteArrayOutputStream.write((int) (j7 >> i10));
                if (i10 == Q) {
                    break;
                }
                i10 -= 8;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        s8.j.e("toByteArray(...)", byteArray);
        return byteArray;
    }

    public static b2.s b(byte[] bArr, byte[] bArr2) {
        Object x0Var;
        byte[] a10 = new t0(0, false, bArr).a();
        if (a10.length > 64) {
            t0 t0Var = new t0(0, false, a10);
            byte[] bArr3 = c.f159g;
            c d10 = ca.k.d(t0Var.a());
            if (d10 != null) {
                int length = a10.length - 64;
                SecureRandom secureRandom = f.f189a;
                byte[] bArr4 = d10.f160a;
                byte[] Z = d8.l.Z(a10, length, a10.length);
                byte[] l02 = d8.l.l0(f262b, bArr2);
                byte[] copyOf = Arrays.copyOf(a10, length);
                s8.j.e("copyOf(...)", copyOf);
                if (f.d(bArr4, Z, d8.l.l0(l02, copyOf))) {
                    int g5 = t0Var.g();
                    int i10 = 1;
                    if (g5 != 1) {
                        if (g5 == 2) {
                            int g10 = t0Var.g();
                            ArrayList arrayList = new ArrayList(g10);
                            for (int i11 = 0; i11 < g10; i11++) {
                                arrayList.add(u8.b.L(t0Var.d(16)));
                            }
                            x0Var = new w0(arrayList);
                        } else {
                            return null;
                        }
                    } else {
                        x0Var = new x0(h0.j.B(t0Var));
                    }
                    if (t0Var.c() == 64) {
                        return new b2.s(i10, x0Var, d10);
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static j c(y0 y0Var, o oVar, c cVar, c cVar2, long j7) {
        c8.j jVar;
        s8.j.f("me", oVar);
        s8.j.f("card", cVar);
        g1 g1Var = cVar2.f164f;
        p1 p1Var = new p1(1);
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) p1Var.Q;
        p1Var.E(cVar.e);
        if (y0Var instanceof x0) {
            p1Var.R(1);
            ((x0) y0Var).f256a.d(p1Var);
        } else if (y0Var instanceof w0) {
            List C0 = d8.o.C0(((w0) y0Var).f254a, 100);
            p1Var.R(2);
            p1Var.R(C0.size());
            Iterator it = C0.iterator();
            while (it.hasNext()) {
                byte[] k10 = u8.b.k((UUID) it.next());
                byteArrayOutputStream.write(k10, 0, k10.length);
            }
        } else {
            throw new RuntimeException();
        }
        byte[] a10 = a(g1Var, u8.b.F(j7));
        byteArrayOutputStream.write(oVar.e(d8.l.l0(d8.l.l0(f262b, a10), p1Var.I())), 0, 64);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        byte[] I = p1Var.I();
        int min = Math.min(I.length, 65535);
        byteArrayOutputStream2.write(min >> 8);
        byteArrayOutputStream2.write(min & 255);
        byteArrayOutputStream2.write(I, 0, min);
        byte[] byteArray = byteArrayOutputStream2.toByteArray();
        s8.j.e("toByteArray(...)", byteArray);
        int length = (256 - (byteArray.length % 256)) % 256;
        byteArrayOutputStream2.write(new byte[length], 0, length);
        SecureRandom secureRandom = f.f189a;
        byte[] bArr = cVar2.f161b;
        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
        s8.j.e("toByteArray(...)", byteArray2);
        byte[] bArr2 = f261a;
        s8.j.f("info", bArr2);
        try {
            oa.c b10 = new oa.b().b(new ra.i(bArr), bArr2);
            jVar = new c8.j(f2.g.p(b10.T), ((o0) b10.P).b(a10, byteArray2, byteArray2.length, true));
        } catch (Exception unused) {
            jVar = null;
        }
        if (jVar == null) {
            return null;
        }
        byte[] bArr3 = (byte[]) jVar.P;
        byte[] bArr4 = (byte[]) jVar.Q;
        i iVar = i.S;
        byte[] K = u8.b.K(g1Var.f203a);
        s8.j.c(K);
        return new j(iVar, d8.l.l0(d8.l.l0(K, bArr3), bArr4), u8.b.F(j7));
    }
}
