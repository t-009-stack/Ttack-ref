package g6;

import android.os.Bundle;
import androidx.lifecycle.o;
import com.oxprobabillity.hardtack.jd;
import com.oxprobabillity.hardtack.jp;
import e0.g;
import e6.e;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final e f3906a;

    /* renamed from: b, reason: collision with root package name */
    public final jp f3907b;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f3910f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f3911g;

    /* renamed from: c, reason: collision with root package name */
    public final g f3908c = new g(8);

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f3909d = new LinkedHashMap();

    /* renamed from: h, reason: collision with root package name */
    public boolean f3912h = true;

    public a(e eVar, jp jpVar) {
        this.f3906a = eVar;
        this.f3907b = jpVar;
    }

    public final void a() {
        e eVar = this.f3906a;
        if (eVar.g().f495c == o.Q) {
            if (!this.e) {
                this.f3907b.a();
                eVar.g().a(new jd(1, this));
                this.e = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }
}
