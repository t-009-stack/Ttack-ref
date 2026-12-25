package v1;

import android.view.textclassifier.TextClassification;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends b {

    /* renamed from: b, reason: collision with root package name */
    public final TextClassification f8994b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8995c;

    public h(Object obj, TextClassification textClassification, int i10) {
        super(obj);
        this.f8994b = textClassification;
        this.f8995c = i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextContextMenuRemoteActionItem(key=");
        sb2.append(this.f8983a);
        sb2.append(", textClassification=");
        sb2.append(this.f8994b);
        sb2.append(", index=");
        return a1.a.o(sb2, this.f8995c, ')');
    }
}
