package a9;

import java.util.List;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Matcher f272a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f273b;

    /* renamed from: c, reason: collision with root package name */
    public final i f274c;

    /* renamed from: d, reason: collision with root package name */
    public h f275d;

    public j(Matcher matcher, CharSequence charSequence) {
        s8.j.f("input", charSequence);
        this.f272a = matcher;
        this.f273b = charSequence;
        this.f274c = new i(0, this);
    }

    public final List a() {
        if (this.f275d == null) {
            this.f275d = new h(this);
        }
        h hVar = this.f275d;
        s8.j.c(hVar);
        return hVar;
    }

    public final x8.d b() {
        Matcher matcher = this.f272a;
        return f2.e.T(matcher.start(), matcher.end());
    }

    public final String c() {
        String group = this.f272a.group();
        s8.j.e("group(...)", group);
        return group;
    }

    public final j d() {
        int i10;
        Matcher matcher = this.f272a;
        int end = matcher.end();
        if (matcher.end() == matcher.start()) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i11 = end + i10;
        CharSequence charSequence = this.f273b;
        if (i11 <= charSequence.length()) {
            Matcher matcher2 = matcher.pattern().matcher(charSequence);
            s8.j.e("matcher(...)", matcher2);
            return za.b.b(matcher2, i11, charSequence);
        }
        return null;
    }
}
