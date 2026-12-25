package y7;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public long[] f10229a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f10230b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f10231c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f10232d;
    public byte[] e;

    /* renamed from: f, reason: collision with root package name */
    public int f10233f;

    public /* synthetic */ v0() {
        this(64);
    }

    public final void a(int i10, int i11, int i12, int i13, long j7) {
        int i14 = this.f10233f;
        if (i14 == this.f10229a.length) {
            int max = Math.max(64, (i14 / 2) + i14);
            long[] copyOf = Arrays.copyOf(this.f10229a, max);
            s8.j.e("copyOf(...)", copyOf);
            this.f10229a = copyOf;
            int[] copyOf2 = Arrays.copyOf(this.f10230b, max);
            s8.j.e("copyOf(...)", copyOf2);
            this.f10230b = copyOf2;
            int[] copyOf3 = Arrays.copyOf(this.f10231c, max);
            s8.j.e("copyOf(...)", copyOf3);
            this.f10231c = copyOf3;
            int[] copyOf4 = Arrays.copyOf(this.f10232d, max);
            s8.j.e("copyOf(...)", copyOf4);
            this.f10232d = copyOf4;
            byte[] copyOf5 = Arrays.copyOf(this.e, max);
            s8.j.e("copyOf(...)", copyOf5);
            this.e = copyOf5;
        }
        long[] jArr = this.f10229a;
        int i15 = this.f10233f;
        jArr[i15] = j7;
        this.f10230b[i15] = i10;
        this.f10231c[i15] = i11;
        this.f10232d[i15] = i12;
        byte[] bArr = this.e;
        this.f10233f = i15 + 1;
        bArr[i15] = (byte) i13;
    }

    public v0(int i10) {
        this.f10229a = new long[i10];
        this.f10230b = new int[i10];
        this.f10231c = new int[i10];
        this.f10232d = new int[i10];
        this.e = new byte[i10];
    }
}
