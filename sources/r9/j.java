package r9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8024a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8025b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8026c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8027d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8028f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f8029g;

    /* renamed from: h, reason: collision with root package name */
    public final a f8030h;

    public j(boolean z3, boolean z10, boolean z11, boolean z12, String str, String str2, boolean z13, a aVar) {
        s8.j.f("prettyPrintIndent", str);
        s8.j.f("classDiscriminator", str2);
        s8.j.f("classDiscriminatorMode", aVar);
        this.f8024a = z3;
        this.f8025b = z10;
        this.f8026c = z11;
        this.f8027d = z12;
        this.e = str;
        this.f8028f = str2;
        this.f8029g = z13;
        this.f8030h = aVar;
    }

    public final String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f8024a + ", ignoreUnknownKeys=" + this.f8025b + ", isLenient=" + this.f8026c + ", allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=" + this.f8027d + ", prettyPrintIndent='" + this.e + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + this.f8028f + "', allowSpecialFloatingPointValues=false, useAlternativeNames=" + this.f8029g + ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + this.f8030h + ')';
    }
}
