package e7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final float f3092a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3093b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3094c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3095d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f3096f;

    /* renamed from: g, reason: collision with root package name */
    public final float f3097g;

    /* renamed from: h, reason: collision with root package name */
    public final float f3098h;

    /* renamed from: i, reason: collision with root package name */
    public final float f3099i;

    public g(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f3092a = f10;
        this.f3093b = f13;
        this.f3094c = f16;
        this.f3095d = f11;
        this.e = f14;
        this.f3096f = f17;
        this.f3097g = f12;
        this.f3098h = f15;
        this.f3099i = f18;
    }

    public static g a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25) {
        g b10 = b(f10, f11, f12, f13, f14, f15, f16, f17);
        float f26 = b10.e;
        float f27 = b10.f3099i;
        float f28 = b10.f3096f;
        float f29 = b10.f3098h;
        float f30 = (f26 * f27) - (f28 * f29);
        float f31 = b10.f3097g;
        float f32 = b10.f3095d;
        float f33 = (f28 * f31) - (f32 * f27);
        float f34 = (f32 * f29) - (f26 * f31);
        float f35 = b10.f3094c;
        float f36 = b10.f3093b;
        float f37 = (f35 * f29) - (f36 * f27);
        float f38 = b10.f3092a;
        float f39 = (f27 * f38) - (f35 * f31);
        float f40 = (f31 * f36) - (f29 * f38);
        float f41 = (f36 * f28) - (f35 * f26);
        float f42 = (f35 * f32) - (f28 * f38);
        float f43 = (f38 * f26) - (f36 * f32);
        g b11 = b(f18, f19, f20, f21, f22, f23, f24, f25);
        float f44 = b11.f3092a;
        float f45 = b11.f3095d;
        float f46 = b11.f3097g;
        float f47 = (f46 * f41) + (f45 * f37) + (f44 * f30);
        float f48 = (f46 * f42) + (f45 * f39) + (f44 * f33);
        float f49 = f46 * f43;
        float f50 = f49 + (f45 * f40) + (f44 * f34);
        float f51 = b11.f3093b;
        float f52 = b11.e;
        float f53 = b11.f3098h;
        float f54 = (f53 * f41) + (f52 * f37) + (f51 * f30);
        float f55 = (f53 * f42) + (f52 * f39) + (f51 * f33);
        float f56 = f53 * f43;
        float f57 = f56 + (f52 * f40) + (f51 * f34);
        float f58 = b11.f3094c;
        float f59 = b11.f3096f;
        float f60 = f37 * f59;
        float f61 = b11.f3099i;
        return new g(f47, f48, f50, f54, f55, f57, (f41 * f61) + f60 + (f30 * f58), (f42 * f61) + (f39 * f59) + (f33 * f58), (f61 * f43) + (f59 * f40) + (f58 * f34));
    }

    public static g b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float f18 = ((f10 - f12) + f14) - f16;
        float f19 = ((f11 - f13) + f15) - f17;
        if (f18 == 0.0f && f19 == 0.0f) {
            return new g(f12 - f10, f14 - f12, f10, f13 - f11, f15 - f13, f11, 0.0f, 0.0f, 1.0f);
        }
        float f20 = f12 - f14;
        float f21 = f16 - f14;
        float f22 = f13 - f15;
        float f23 = f17 - f15;
        float f24 = (f20 * f23) - (f21 * f22);
        float f25 = ((f23 * f18) - (f21 * f19)) / f24;
        float f26 = ((f20 * f19) - (f18 * f22)) / f24;
        return new g((f25 * f12) + (f12 - f10), (f26 * f16) + (f16 - f10), f10, (f25 * f13) + (f13 - f11), (f26 * f17) + (f17 - f11), f11, f25, f26, 1.0f);
    }
}
