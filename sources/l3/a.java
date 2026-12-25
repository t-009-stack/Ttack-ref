package l3;

import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import h3.c;
import org.xmlpull.v1.XmlPullParser;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final XmlPullParser f6164a;

    /* renamed from: b, reason: collision with root package name */
    public int f6165b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final c f6166c;

    public a(XmlResourceParser xmlResourceParser) {
        this.f6164a = xmlResourceParser;
        c cVar = new c(6, false);
        cVar.Q = new float[64];
        this.f6166c = cVar;
    }

    public final float a(TypedArray typedArray, String str, int i10, float f10) {
        if (d5.b.c(this.f6164a, str)) {
            f10 = typedArray.getFloat(i10, f10);
        }
        b(typedArray.getChangingConfigurations());
        return f10;
    }

    public final void b(int i10) {
        this.f6165b = i10 | this.f6165b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (j.b(this.f6164a, aVar.f6164a) && this.f6165b == aVar.f6165b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6165b) + (this.f6164a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb2.append(this.f6164a);
        sb2.append(", config=");
        return a1.a.o(sb2, this.f6165b, ')');
    }
}
