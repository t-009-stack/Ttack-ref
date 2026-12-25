package v7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* renamed from: f, reason: collision with root package name */
    public static final f[] f9101f = a();

    /* renamed from: a, reason: collision with root package name */
    public final int f9102a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f9103b;

    /* renamed from: c, reason: collision with root package name */
    public final d5.d[] f9104c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9105d;

    public f(int i10, int[] iArr, d5.d... dVarArr) {
        this.f9102a = i10;
        this.f9103b = iArr;
        this.f9104c = dVarArr;
        d5.d dVar = dVarArr[0];
        int i11 = dVar.f2870b;
        int i12 = 0;
        for (d7.a aVar : (d7.a[]) dVar.f2871c) {
            i12 += (aVar.f2921c + i11) * aVar.f2920b;
        }
        this.f9105d = i12;
    }

    public static f[] a() {
        int i10 = 1;
        int i11 = 4;
        int i12 = 16;
        f fVar = new f(1, new int[0], new d5.d(7, new d7.a[]{new d7.a(i10, 19, i11)}), new d5.d(10, new d7.a[]{new d7.a(i10, i12, i11)}), new d5.d(13, new d7.a[]{new d7.a(i10, 13, i11)}), new d5.d(17, new d7.a[]{new d7.a(i10, 9, i11)}));
        int i13 = 2;
        f fVar2 = new f(2, new int[]{6, 18}, new d5.d(10, new d7.a[]{new d7.a(i10, 34, i11)}), new d5.d(16, new d7.a[]{new d7.a(i10, 28, i11)}), new d5.d(22, new d7.a[]{new d7.a(i10, 22, i11)}), new d5.d(28, new d7.a[]{new d7.a(i10, i12, i11)}));
        f fVar3 = new f(3, new int[]{6, 22}, new d5.d(15, new d7.a[]{new d7.a(i10, 55, i11)}), new d5.d(26, new d7.a[]{new d7.a(i10, 44, i11)}), new d5.d(18, new d7.a[]{new d7.a(i13, 17, i11)}), new d5.d(22, new d7.a[]{new d7.a(i13, 13, i11)}));
        f fVar4 = new f(4, new int[]{6, 26}, new d5.d(20, new d7.a[]{new d7.a(i10, 80, i11)}), new d5.d(18, new d7.a[]{new d7.a(i13, 32, i11)}), new d5.d(26, new d7.a[]{new d7.a(i13, 24, i11)}), new d5.d(16, new d7.a[]{new d7.a(i11, 9, i11)}));
        f fVar5 = new f(5, new int[]{6, 30}, new d5.d(26, new d7.a[]{new d7.a(i10, 108, i11)}), new d5.d(24, new d7.a[]{new d7.a(i13, 43, i11)}), new d5.d(18, new d7.a[]{new d7.a(i13, 15, i11), new d7.a(i13, 16, i11)}), new d5.d(22, new d7.a[]{new d7.a(i13, 11, i11), new d7.a(i13, 12, i11)}));
        f fVar6 = new f(6, new int[]{6, 34}, new d5.d(18, new d7.a[]{new d7.a(i13, 68, i11)}), new d5.d(16, new d7.a[]{new d7.a(i11, 27, i11)}), new d5.d(24, new d7.a[]{new d7.a(i11, 19, i11)}), new d5.d(28, new d7.a[]{new d7.a(i11, 15, i11)}));
        f fVar7 = new f(7, new int[]{6, 22, 38}, new d5.d(20, new d7.a[]{new d7.a(i13, 78, i11)}), new d5.d(18, new d7.a[]{new d7.a(i11, 31, i11)}), new d5.d(18, new d7.a[]{new d7.a(i13, 14, i11), new d7.a(i11, 15, i11)}), new d5.d(26, new d7.a[]{new d7.a(i11, 13, i11), new d7.a(1, 14, i11)}));
        int i14 = 2;
        f fVar8 = new f(8, new int[]{6, 24, 42}, new d5.d(24, new d7.a[]{new d7.a(i14, 97, i11)}), new d5.d(22, new d7.a[]{new d7.a(i14, 38, i11), new d7.a(i14, 39, i11)}), new d5.d(22, new d7.a[]{new d7.a(i11, 18, i11), new d7.a(i14, 19, i11)}), new d5.d(26, new d7.a[]{new d7.a(i11, 14, i11), new d7.a(i14, 15, i11)}));
        int i15 = 2;
        f fVar9 = new f(9, new int[]{6, 26, 46}, new d5.d(30, new d7.a[]{new d7.a(i15, 116, i11)}), new d5.d(22, new d7.a[]{new d7.a(3, 36, i11), new d7.a(i15, 37, i11)}), new d5.d(20, new d7.a[]{new d7.a(i11, 16, i11), new d7.a(i11, 17, i11)}), new d5.d(24, new d7.a[]{new d7.a(i11, 12, i11), new d7.a(i11, 13, i11)}));
        int i16 = 2;
        f fVar10 = new f(10, new int[]{6, 28, 50}, new d5.d(18, new d7.a[]{new d7.a(i16, 68, i11), new d7.a(i16, 69, i11)}), new d5.d(26, new d7.a[]{new d7.a(i11, 43, i11), new d7.a(1, 44, i11)}), new d5.d(24, new d7.a[]{new d7.a(6, 19, i11), new d7.a(2, 20, i11)}), new d5.d(28, new d7.a[]{new d7.a(6, 15, i11), new d7.a(2, 16, i11)}));
        f fVar11 = new f(11, new int[]{6, 30, 54}, new d5.d(20, new d7.a[]{new d7.a(i11, 81, i11)}), new d5.d(30, new d7.a[]{new d7.a(1, 50, i11), new d7.a(i11, 51, i11)}), new d5.d(28, new d7.a[]{new d7.a(i11, 22, i11), new d7.a(i11, 23, i11)}), new d5.d(24, new d7.a[]{new d7.a(3, 12, i11), new d7.a(8, 13, i11)}));
        int i17 = 2;
        int i18 = 6;
        f fVar12 = new f(12, new int[]{6, 32, 58}, new d5.d(24, new d7.a[]{new d7.a(i17, 92, i11), new d7.a(i17, 93, i11)}), new d5.d(22, new d7.a[]{new d7.a(i18, 36, i11), new d7.a(i17, 37, i11)}), new d5.d(26, new d7.a[]{new d7.a(i11, 20, i11), new d7.a(i18, 21, i11)}), new d5.d(28, new d7.a[]{new d7.a(7, 14, i11), new d7.a(i11, 15, i11)}));
        int i19 = 12;
        f fVar13 = new f(13, new int[]{6, 34, 62}, new d5.d(26, new d7.a[]{new d7.a(i11, 107, i11)}), new d5.d(22, new d7.a[]{new d7.a(8, 37, i11), new d7.a(1, 38, i11)}), new d5.d(24, new d7.a[]{new d7.a(8, 20, i11), new d7.a(i11, 21, i11)}), new d5.d(22, new d7.a[]{new d7.a(i19, 11, i11), new d7.a(i11, i19, i11)}));
        f fVar14 = new f(14, new int[]{6, 26, 46, 66}, new d5.d(30, new d7.a[]{new d7.a(3, 115, i11), new d7.a(1, 116, i11)}), new d5.d(24, new d7.a[]{new d7.a(i11, 40, i11), new d7.a(5, 41, i11)}), new d5.d(20, new d7.a[]{new d7.a(11, 16, i11), new d7.a(5, 17, i11)}), new d5.d(24, new d7.a[]{new d7.a(11, 12, i11), new d7.a(5, 13, i11)}));
        int i20 = 5;
        f fVar15 = new f(15, new int[]{6, 26, 48, 70}, new d5.d(22, new d7.a[]{new d7.a(i20, 87, i11), new d7.a(1, 88, i11)}), new d5.d(24, new d7.a[]{new d7.a(i20, 41, i11), new d7.a(i20, 42, i11)}), new d5.d(30, new d7.a[]{new d7.a(i20, 24, i11), new d7.a(7, 25, i11)}), new d5.d(24, new d7.a[]{new d7.a(11, 12, i11), new d7.a(7, 13, i11)}));
        f fVar16 = new f(16, new int[]{6, 26, 50, 74}, new d5.d(24, new d7.a[]{new d7.a(5, 98, i11), new d7.a(1, 99, i11)}), new d5.d(28, new d7.a[]{new d7.a(7, 45, i11), new d7.a(3, 46, i11)}), new d5.d(24, new d7.a[]{new d7.a(15, 19, i11), new d7.a(2, 20, i11)}), new d5.d(30, new d7.a[]{new d7.a(3, 15, i11), new d7.a(13, 16, i11)}));
        int i21 = 1;
        f fVar17 = new f(17, new int[]{6, 30, 54, 78}, new d5.d(28, new d7.a[]{new d7.a(i21, 107, i11), new d7.a(5, 108, i11)}), new d5.d(28, new d7.a[]{new d7.a(10, 46, i11), new d7.a(i21, 47, i11)}), new d5.d(28, new d7.a[]{new d7.a(i21, 22, i11), new d7.a(15, 23, i11)}), new d5.d(28, new d7.a[]{new d7.a(2, 14, i11), new d7.a(17, 15, i11)}));
        f fVar18 = new f(18, new int[]{6, 30, 56, 82}, new d5.d(30, new d7.a[]{new d7.a(5, 120, i11), new d7.a(1, 121, i11)}), new d5.d(26, new d7.a[]{new d7.a(9, 43, i11), new d7.a(i11, 44, i11)}), new d5.d(28, new d7.a[]{new d7.a(17, 22, i11), new d7.a(1, 23, i11)}), new d5.d(28, new d7.a[]{new d7.a(2, 14, i11), new d7.a(19, 15, i11)}));
        int i22 = 3;
        f fVar19 = new f(19, new int[]{6, 30, 58, 86}, new d5.d(28, new d7.a[]{new d7.a(i22, 113, i11), new d7.a(i11, 114, i11)}), new d5.d(26, new d7.a[]{new d7.a(i22, 44, i11), new d7.a(11, 45, i11)}), new d5.d(26, new d7.a[]{new d7.a(17, 21, i11), new d7.a(i11, 22, i11)}), new d5.d(26, new d7.a[]{new d7.a(9, 13, i11), new d7.a(16, 14, i11)}));
        int i23 = 3;
        int i24 = 15;
        f fVar20 = new f(20, new int[]{6, 34, 62, 90}, new d5.d(28, new d7.a[]{new d7.a(i23, 107, i11), new d7.a(5, 108, i11)}), new d5.d(26, new d7.a[]{new d7.a(i23, 41, i11), new d7.a(13, 42, i11)}), new d5.d(30, new d7.a[]{new d7.a(15, 24, i11), new d7.a(5, 25, i11)}), new d5.d(28, new d7.a[]{new d7.a(i24, i24, i11), new d7.a(10, 16, i11)}));
        int i25 = 17;
        f fVar21 = new f(21, new int[]{6, 28, 50, 72, 94}, new d5.d(28, new d7.a[]{new d7.a(i11, 116, i11), new d7.a(i11, 117, i11)}), new d5.d(26, new d7.a[]{new d7.a(i25, 42, i11)}), new d5.d(28, new d7.a[]{new d7.a(i25, 22, i11), new d7.a(6, 23, i11)}), new d5.d(30, new d7.a[]{new d7.a(19, 16, i11), new d7.a(6, 17, i11)}));
        d7.a aVar = new d7.a(2, 111, i11);
        int i26 = 7;
        f fVar22 = new f(22, new int[]{6, 26, 50, 74, 98}, new d5.d(28, new d7.a[]{aVar, new d7.a(i26, 112, i11)}), new d5.d(28, new d7.a[]{new d7.a(17, 46, i11)}), new d5.d(30, new d7.a[]{new d7.a(i26, 24, i11), new d7.a(16, 25, i11)}), new d5.d(24, new d7.a[]{new d7.a(34, 13, i11)}));
        d5.d dVar = new d5.d(30, new d7.a[]{new d7.a(i11, 121, i11), new d7.a(5, 122, i11)});
        d5.d dVar2 = new d5.d(28, new d7.a[]{new d7.a(i11, 47, i11), new d7.a(14, 48, i11)});
        d5.d dVar3 = new d5.d(30, new d7.a[]{new d7.a(11, 24, i11), new d7.a(14, 25, i11)});
        int i27 = 16;
        f fVar23 = new f(23, new int[]{6, 30, 54, 78, 102}, dVar, dVar2, dVar3, new d5.d(30, new d7.a[]{new d7.a(i27, 15, i11), new d7.a(14, i27, i11)}));
        int i28 = 6;
        d5.d dVar4 = new d5.d(30, new d7.a[]{new d7.a(i28, 117, i11), new d7.a(i11, 118, i11)});
        d5.d dVar5 = new d5.d(28, new d7.a[]{new d7.a(i28, 45, i11), new d7.a(14, 46, i11)});
        int i29 = 16;
        f fVar24 = new f(24, new int[]{6, 28, 54, 80, 106}, dVar4, dVar5, new d5.d(30, new d7.a[]{new d7.a(11, 24, i11), new d7.a(i29, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(30, i29, i11), new d7.a(2, 17, i11)}));
        int i30 = 8;
        int i31 = 22;
        f fVar25 = new f(25, new int[]{6, 32, 58, 84, 110}, new d5.d(26, new d7.a[]{new d7.a(i30, 106, i11), new d7.a(i11, 107, i11)}), new d5.d(28, new d7.a[]{new d7.a(i30, 47, i11), new d7.a(13, 48, i11)}), new d5.d(30, new d7.a[]{new d7.a(7, 24, i11), new d7.a(i31, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(i31, 15, i11), new d7.a(13, 16, i11)}));
        f fVar26 = new f(26, new int[]{6, 30, 58, 86, 114}, new d5.d(28, new d7.a[]{new d7.a(10, 114, i11), new d7.a(2, 115, i11)}), new d5.d(28, new d7.a[]{new d7.a(19, 46, i11), new d7.a(i11, 47, i11)}), new d5.d(28, new d7.a[]{new d7.a(28, 22, i11), new d7.a(6, 23, i11)}), new d5.d(30, new d7.a[]{new d7.a(33, 16, i11), new d7.a(i11, 17, i11)}));
        f fVar27 = new f(27, new int[]{6, 34, 62, 90, 118}, new d5.d(30, new d7.a[]{new d7.a(8, 122, i11), new d7.a(i11, 123, i11)}), new d5.d(28, new d7.a[]{new d7.a(22, 45, i11), new d7.a(3, 46, i11)}), new d5.d(30, new d7.a[]{new d7.a(8, 23, i11), new d7.a(26, 24, i11)}), new d5.d(30, new d7.a[]{new d7.a(12, 15, i11), new d7.a(28, 16, i11)}));
        int i32 = 3;
        f fVar28 = new f(28, new int[]{6, 26, 50, 74, 98, 122}, new d5.d(30, new d7.a[]{new d7.a(i32, 117, i11), new d7.a(10, 118, i11)}), new d5.d(28, new d7.a[]{new d7.a(i32, 45, i11), new d7.a(23, 46, i11)}), new d5.d(30, new d7.a[]{new d7.a(i11, 24, i11), new d7.a(31, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(11, 15, i11), new d7.a(31, 16, i11)}));
        int i33 = 7;
        f fVar29 = new f(29, new int[]{6, 30, 54, 78, 102, 126}, new d5.d(30, new d7.a[]{new d7.a(i33, 116, i11), new d7.a(i33, 117, i11)}), new d5.d(28, new d7.a[]{new d7.a(21, 45, i11), new d7.a(i33, 46, i11)}), new d5.d(30, new d7.a[]{new d7.a(1, 23, i11), new d7.a(37, 24, i11)}), new d5.d(30, new d7.a[]{new d7.a(19, 15, i11), new d7.a(26, 16, i11)}));
        int i34 = 10;
        int i35 = 15;
        int i36 = 25;
        f fVar30 = new f(30, new int[]{6, 26, 52, 78, 104, 130}, new d5.d(30, new d7.a[]{new d7.a(5, 115, i11), new d7.a(i34, 116, i11)}), new d5.d(28, new d7.a[]{new d7.a(19, 47, i11), new d7.a(i34, 48, i11)}), new d5.d(30, new d7.a[]{new d7.a(i35, 24, i11), new d7.a(i36, i36, i11)}), new d5.d(30, new d7.a[]{new d7.a(23, i35, i11), new d7.a(25, 16, i11)}));
        f fVar31 = new f(31, new int[]{6, 30, 56, 82, 108, 134}, new d5.d(30, new d7.a[]{new d7.a(13, 115, i11), new d7.a(3, 116, i11)}), new d5.d(28, new d7.a[]{new d7.a(2, 46, i11), new d7.a(29, 47, i11)}), new d5.d(30, new d7.a[]{new d7.a(42, 24, i11), new d7.a(1, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(23, 15, i11), new d7.a(28, 16, i11)}));
        int i37 = 10;
        f fVar32 = new f(32, new int[]{6, 34, 60, 86, 112, 138}, new d5.d(30, new d7.a[]{new d7.a(17, 115, i11)}), new d5.d(28, new d7.a[]{new d7.a(i37, 46, i11), new d7.a(23, 47, i11)}), new d5.d(30, new d7.a[]{new d7.a(i37, 24, i11), new d7.a(35, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(19, 15, i11), new d7.a(35, 16, i11)}));
        f fVar33 = new f(33, new int[]{6, 30, 58, 86, 114, 142}, new d5.d(30, new d7.a[]{new d7.a(17, 115, i11), new d7.a(1, 116, i11)}), new d5.d(28, new d7.a[]{new d7.a(14, 46, i11), new d7.a(21, 47, i11)}), new d5.d(30, new d7.a[]{new d7.a(29, 24, i11), new d7.a(19, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(11, 15, i11), new d7.a(46, 16, i11)}));
        f fVar34 = new f(34, new int[]{6, 34, 62, 90, 118, 146}, new d5.d(30, new d7.a[]{new d7.a(13, 115, i11), new d7.a(6, 116, i11)}), new d5.d(28, new d7.a[]{new d7.a(14, 46, i11), new d7.a(23, 47, i11)}), new d5.d(30, new d7.a[]{new d7.a(44, 24, i11), new d7.a(7, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(59, 16, i11), new d7.a(1, 17, i11)}));
        int i38 = 12;
        f fVar35 = new f(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new d5.d(30, new d7.a[]{new d7.a(i38, 121, i11), new d7.a(7, 122, i11)}), new d5.d(28, new d7.a[]{new d7.a(i38, 47, i11), new d7.a(26, 48, i11)}), new d5.d(30, new d7.a[]{new d7.a(39, 24, i11), new d7.a(14, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(22, 15, i11), new d7.a(41, 16, i11)}));
        int i39 = 6;
        int i40 = 34;
        return new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11, fVar12, fVar13, fVar14, fVar15, fVar16, fVar17, fVar18, fVar19, fVar20, fVar21, fVar22, fVar23, fVar24, fVar25, fVar26, fVar27, fVar28, fVar29, fVar30, fVar31, fVar32, fVar33, fVar34, fVar35, new f(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new d5.d(30, new d7.a[]{new d7.a(i39, 121, i11), new d7.a(14, 122, i11)}), new d5.d(28, new d7.a[]{new d7.a(i39, 47, i11), new d7.a(34, 48, i11)}), new d5.d(30, new d7.a[]{new d7.a(46, 24, i11), new d7.a(10, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(2, 15, i11), new d7.a(64, 16, i11)})), new f(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new d5.d(30, new d7.a[]{new d7.a(17, 122, i11), new d7.a(i11, 123, i11)}), new d5.d(28, new d7.a[]{new d7.a(29, 46, i11), new d7.a(14, 47, i11)}), new d5.d(30, new d7.a[]{new d7.a(49, 24, i11), new d7.a(10, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(24, 15, i11), new d7.a(46, 16, i11)})), new f(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new d5.d(30, new d7.a[]{new d7.a(i11, 122, i11), new d7.a(18, 123, i11)}), new d5.d(28, new d7.a[]{new d7.a(13, 46, i11), new d7.a(32, 47, i11)}), new d5.d(30, new d7.a[]{new d7.a(48, 24, i11), new d7.a(14, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(42, 15, i11), new d7.a(32, 16, i11)})), new f(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new d5.d(30, new d7.a[]{new d7.a(20, 117, i11), new d7.a(i11, 118, i11)}), new d5.d(28, new d7.a[]{new d7.a(40, 47, i11), new d7.a(7, 48, i11)}), new d5.d(30, new d7.a[]{new d7.a(43, 24, i11), new d7.a(22, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(10, 15, i11), new d7.a(67, 16, i11)})), new f(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new d5.d(30, new d7.a[]{new d7.a(19, 118, i11), new d7.a(6, 119, i11)}), new d5.d(28, new d7.a[]{new d7.a(18, 47, i11), new d7.a(31, 48, i11)}), new d5.d(30, new d7.a[]{new d7.a(i40, 24, i11), new d7.a(i40, 25, i11)}), new d5.d(30, new d7.a[]{new d7.a(20, 15, i11), new d7.a(61, 16, i11)}))};
    }

    public static f b(int i10) {
        int i11 = Integer.MAX_VALUE;
        int i12 = 0;
        for (int i13 = 0; i13 < 34; i13++) {
            int i14 = e[i13];
            if (i14 == i10) {
                return c(i13 + 7);
            }
            int bitCount = Integer.bitCount(i14 ^ i10);
            if (bitCount < i11) {
                i12 = i13 + 7;
                i11 = bitCount;
            }
        }
        if (i11 <= 3) {
            return c(i12);
        }
        return null;
    }

    public static f c(int i10) {
        if (i10 >= 1 && i10 <= 40) {
            return f9101f[i10 - 1];
        }
        throw new IllegalArgumentException();
    }

    public final String toString() {
        return String.valueOf(this.f9102a);
    }
}
