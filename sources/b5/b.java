package b5;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.ContextWrapper;
import android.os.Bundle;
import b2.s;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ContextWrapper f802a;
    public CharSequence e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f806f;

    /* renamed from: g, reason: collision with root package name */
    public PendingIntent f807g;

    /* renamed from: h, reason: collision with root package name */
    public int f808h;

    /* renamed from: j, reason: collision with root package name */
    public s f810j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f811k;

    /* renamed from: l, reason: collision with root package name */
    public int f812l;

    /* renamed from: m, reason: collision with root package name */
    public int f813m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f814n;

    /* renamed from: o, reason: collision with root package name */
    public String f815o;

    /* renamed from: p, reason: collision with root package name */
    public Bundle f816p;

    /* renamed from: r, reason: collision with root package name */
    public final String f818r;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f820t;

    /* renamed from: u, reason: collision with root package name */
    public final Notification f821u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f822v;

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f823w;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f803b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f804c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f805d = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public boolean f809i = true;

    /* renamed from: q, reason: collision with root package name */
    public int f817q = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f819s = 0;

    public b(ContextWrapper contextWrapper, String str) {
        Notification notification = new Notification();
        this.f821u = notification;
        this.f802a = contextWrapper;
        this.f818r = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f808h = 0;
        this.f823w = new ArrayList();
        this.f820t = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        if (charSequence == null) {
            return charSequence;
        }
        if (charSequence.length() > 5120) {
            return charSequence.subSequence(0, 5120);
        }
        return charSequence;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x00db. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.Notification a() {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b5.b.a():android.app.Notification");
    }

    public final void c(int i10) {
        Notification notification = this.f821u;
        notification.flags = i10 | notification.flags;
    }

    public final void d(s sVar) {
        if (this.f810j != sVar) {
            this.f810j = sVar;
            if (((b) sVar.Q) != this) {
                sVar.Q = this;
                d(sVar);
            }
        }
    }
}
