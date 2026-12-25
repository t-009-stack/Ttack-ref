package d2;

import android.view.textclassifier.TextClassification;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f2703a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2704b;

    /* renamed from: c, reason: collision with root package name */
    public final TextClassification f2705c;

    public l1(CharSequence charSequence, long j7, TextClassification textClassification) {
        this.f2703a = charSequence;
        this.f2704b = j7;
        this.f2705c = textClassification;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        if (s8.j.b(this.f2703a, l1Var.f2703a) && i4.o0.b(this.f2704b, l1Var.f2704b) && s8.j.b(this.f2705c, l1Var.f2705c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f2703a.hashCode() * 31;
        int i10 = i4.o0.f4777c;
        return this.f2705c.hashCode() + a1.a.g(this.f2704b, hashCode, 31);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.f2703a) + ", selection=" + ((Object) i4.o0.h(this.f2704b)) + ", textClassification=" + this.f2705c + ')';
    }
}
