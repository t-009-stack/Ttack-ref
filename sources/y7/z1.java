package y7;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f10287a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10288b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f10289c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f10290d;
    public final int[] e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f10291f;

    /* renamed from: g, reason: collision with root package name */
    public final short[] f10292g;

    /* renamed from: h, reason: collision with root package name */
    public final short[] f10293h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f10294i;

    /* renamed from: j, reason: collision with root package name */
    public final byte[] f10295j;

    /* renamed from: k, reason: collision with root package name */
    public final byte[] f10296k;

    /* renamed from: l, reason: collision with root package name */
    public final byte[] f10297l;

    /* renamed from: m, reason: collision with root package name */
    public final int[] f10298m;

    /* renamed from: n, reason: collision with root package name */
    public final int[] f10299n;

    /* renamed from: o, reason: collision with root package name */
    public final int[] f10300o;

    /* renamed from: p, reason: collision with root package name */
    public final ua.a[] f10301p;

    /* JADX WARN: Code restructure failed: missing block: B:47:0x011b, code lost:
    
        if (a(r6, r16, r7, r9[r15]) > a(r6, r16, r7, r9[r1])) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [ua.a, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public z1(int r17, int r18, int[] r19, int[] r20, int[] r21, int[] r22, short[] r23, short[] r24, float[] r25, byte[] r26, byte[] r27, byte[] r28, int[] r29) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.z1.<init>(int, int, int[], int[], int[], int[], short[], short[], float[], byte[], byte[], byte[], int[]):void");
    }

    public static final int a(int i10, z1 z1Var, k2.o0 o0Var, int i11) {
        int[] iArr = z1Var.f10289c;
        if (i10 < 2) {
            return iArr[o0Var.f5616a[i11]] & 65535;
        }
        return iArr[o0Var.f5616a[i11]] >> 16;
    }

    public final byte[] b() {
        int[] iArr = this.f10289c;
        int length = (iArr.length * 4) + 12;
        int[] iArr2 = this.f10290d;
        int length2 = (iArr2.length * 24) + length;
        int[] iArr3 = this.f10298m;
        ByteBuffer order = ByteBuffer.allocate((iArr3.length * 4) + length2).order(ByteOrder.LITTLE_ENDIAN);
        order.putInt(iArr.length).putInt(iArr2.length).putInt(iArr3.length);
        for (int i10 : iArr) {
            order.putInt(i10);
        }
        int length3 = iArr2.length;
        for (int i11 = 0; i11 < length3; i11++) {
            order.putInt(iArr2[i11]).putInt(this.e[i11]).putInt(this.f10291f[i11]).putShort(this.f10292g[i11]).putShort(this.f10293h[i11]).putFloat(this.f10294i[i11]);
            order.put(this.f10295j[i11]).put(this.f10296k[i11]).put(this.f10297l[i11]).put((byte) 0);
        }
        for (int i12 : iArr3) {
            order.putInt(i12);
        }
        byte[] array = order.array();
        s8.j.e("array(...)", array);
        return array;
    }

    public final int c(int i10) {
        return this.f10293h[i10] & 65535;
    }

    public final int d() {
        return (this.f10298m.length * 4) + (this.f10290d.length * 31) + (this.f10289c.length * 8) + 700;
    }

    public final boolean e(int i10) {
        int i11 = this.f10289c[i10];
        int i12 = i11 >> 16;
        int i13 = i11 & 65535;
        if (i12 != 0 && i13 != 0 && i12 != 4096 && i13 != 4096) {
            return false;
        }
        return true;
    }
}
