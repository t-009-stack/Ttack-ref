package cc;

import b2.s;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f1404a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f1405b = new int[4];

    /* renamed from: c, reason: collision with root package name */
    public final c f1406c = new c(0, (byte) 0);

    /* renamed from: d, reason: collision with root package name */
    public final short[][] f1407d;
    public final short[] e;

    /* renamed from: f, reason: collision with root package name */
    public final short[] f1408f;

    /* renamed from: g, reason: collision with root package name */
    public final short[] f1409g;

    /* renamed from: h, reason: collision with root package name */
    public final short[] f1410h;

    /* renamed from: i, reason: collision with root package name */
    public final short[][] f1411i;

    /* renamed from: j, reason: collision with root package name */
    public final short[][] f1412j;

    /* renamed from: k, reason: collision with root package name */
    public final short[][] f1413k;

    /* renamed from: l, reason: collision with root package name */
    public final short[] f1414l;

    /* renamed from: m, reason: collision with root package name */
    public final bc.a f1415m;

    /* renamed from: n, reason: collision with root package name */
    public final dc.a f1416n;

    /* renamed from: o, reason: collision with root package name */
    public final b8.b f1417o;

    /* renamed from: p, reason: collision with root package name */
    public final a f1418p;

    /* renamed from: q, reason: collision with root package name */
    public final a f1419q;

    public b(bc.a aVar, dc.a aVar2, int i10, int i11, int i12) {
        Class cls = Short.TYPE;
        this.f1407d = (short[][]) Array.newInstance((Class<?>) cls, 12, 16);
        this.e = new short[12];
        this.f1408f = new short[12];
        this.f1409g = new short[12];
        this.f1410h = new short[12];
        this.f1411i = (short[][]) Array.newInstance((Class<?>) cls, 12, 16);
        this.f1412j = (short[][]) Array.newInstance((Class<?>) cls, 4, 64);
        this.f1413k = new short[][]{new short[2], new short[2], new short[4], new short[4], new short[8], new short[8], new short[16], new short[16], new short[32], new short[32]};
        this.f1414l = new short[16];
        this.f1404a = (1 << i12) - 1;
        this.f1418p = new a(this);
        this.f1419q = new a(this);
        this.f1415m = aVar;
        this.f1416n = aVar2;
        this.f1417o = new b8.b(this, i10, i11);
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00b3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.b.a():void");
    }

    public final void b() {
        int[] iArr = this.f1405b;
        int i10 = 0;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        this.f1406c.Q = 0;
        int i11 = 0;
        while (true) {
            short[][] sArr = this.f1407d;
            if (i11 >= sArr.length) {
                break;
            }
            dc.a.f(sArr[i11]);
            i11++;
        }
        dc.a.f(this.e);
        dc.a.f(this.f1408f);
        dc.a.f(this.f1409g);
        dc.a.f(this.f1410h);
        int i12 = 0;
        while (true) {
            short[][] sArr2 = this.f1411i;
            if (i12 >= sArr2.length) {
                break;
            }
            dc.a.f(sArr2[i12]);
            i12++;
        }
        int i13 = 0;
        while (true) {
            short[][] sArr3 = this.f1412j;
            if (i13 >= sArr3.length) {
                break;
            }
            dc.a.f(sArr3[i13]);
            i13++;
        }
        int i14 = 0;
        while (true) {
            short[][] sArr4 = this.f1413k;
            if (i14 >= sArr4.length) {
                break;
            }
            dc.a.f(sArr4[i14]);
            i14++;
        }
        dc.a.f(this.f1414l);
        while (true) {
            s[] sVarArr = (s[]) this.f1417o.f869d;
            if (i10 < sVarArr.length) {
                dc.a.f((short[]) sVarArr[i10].Q);
                i10++;
            } else {
                this.f1418p.A();
                this.f1419q.A();
                return;
            }
        }
    }
}
