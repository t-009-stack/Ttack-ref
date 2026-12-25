package i5;

import android.net.Uri;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f4842a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4843b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4844c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4845d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4846f;

    public j(Uri uri, int i10, int i11, boolean z3, int i12) {
        uri.getClass();
        this.f4842a = uri;
        this.f4843b = i10;
        this.f4844c = i11;
        this.f4845d = z3;
        this.e = null;
        this.f4846f = i12;
    }

    public j(String str, String str2) {
        this.f4842a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f4843b = 0;
        this.f4844c = 400;
        this.f4845d = false;
        this.e = str2;
        this.f4846f = 0;
    }
}
