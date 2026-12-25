package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {

    /* renamed from: c, reason: collision with root package name */
    public static final w f4811c = new w(0, false);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4812a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4813b;

    public w() {
        this.f4812a = false;
        this.f4813b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f4812a == wVar.f4812a && this.f4813b == wVar.f4813b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4813b) + (Boolean.hashCode(this.f4812a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f4812a + ", emojiSupportMatch=" + ((Object) k.a(this.f4813b)) + ')';
    }

    public w(int i10, boolean z3) {
        this.f4812a = z3;
        this.f4813b = i10;
    }
}
