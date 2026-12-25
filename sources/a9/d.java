package a9;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements z8.h {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f265a;

    /* renamed from: b, reason: collision with root package name */
    public final int f266b;

    /* renamed from: c, reason: collision with root package name */
    public final r8.e f267c;

    public d(CharSequence charSequence, int i10, r8.e eVar) {
        s8.j.f("input", charSequence);
        this.f265a = charSequence;
        this.f266b = i10;
        this.f267c = eVar;
    }

    @Override // z8.h
    public final Iterator iterator() {
        return new c(this);
    }
}
