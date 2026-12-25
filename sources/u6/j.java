package u6;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends z6.c {

    /* renamed from: d0, reason: collision with root package name */
    public static final i f8739d0 = new i();

    /* renamed from: e0, reason: collision with root package name */
    public static final JsonPrimitive f8740e0 = new JsonPrimitive("closed");

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f8741a0;

    /* renamed from: b0, reason: collision with root package name */
    public String f8742b0;

    /* renamed from: c0, reason: collision with root package name */
    public JsonElement f8743c0;

    public j() {
        super(f8739d0);
        this.f8741a0 = new ArrayList();
        this.f8743c0 = r6.o.P;
    }

    @Override // z6.c
    public final void A(Boolean bool) {
        if (bool == null) {
            K(r6.o.P);
        } else {
            K(new JsonPrimitive(bool));
        }
    }

    @Override // z6.c
    public final void C(Number number) {
        if (number == null) {
            K(r6.o.P);
            return;
        }
        if (!this.T) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        K(new JsonPrimitive(number));
    }

    @Override // z6.c
    public final void E(String str) {
        if (str == null) {
            K(r6.o.P);
        } else {
            K(new JsonPrimitive(str));
        }
    }

    @Override // z6.c
    public final void G(boolean z3) {
        K(new JsonPrimitive(Boolean.valueOf(z3)));
    }

    public final JsonElement J() {
        return (JsonElement) this.f8741a0.get(r1.size() - 1);
    }

    public final void K(JsonElement jsonElement) {
        if (this.f8742b0 != null) {
            if (!jsonElement.isJsonNull() || this.W) {
                ((JsonObject) J()).add(this.f8742b0, jsonElement);
            }
            this.f8742b0 = null;
            return;
        }
        if (this.f8741a0.isEmpty()) {
            this.f8743c0 = jsonElement;
            return;
        }
        JsonElement J = J();
        if (J instanceof JsonArray) {
            ((JsonArray) J).add(jsonElement);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // z6.c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.f8741a0;
        if (arrayList.isEmpty()) {
            arrayList.add(f8740e0);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // z6.c
    public final void e() {
        JsonArray jsonArray = new JsonArray();
        K(jsonArray);
        this.f8741a0.add(jsonArray);
    }

    @Override // z6.c
    public final void g() {
        JsonObject jsonObject = new JsonObject();
        K(jsonObject);
        this.f8741a0.add(jsonObject);
    }

    @Override // z6.c
    public final void l() {
        ArrayList arrayList = this.f8741a0;
        if (!arrayList.isEmpty() && this.f8742b0 == null) {
            if (J() instanceof JsonArray) {
                arrayList.remove(arrayList.size() - 1);
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // z6.c
    public final void m() {
        ArrayList arrayList = this.f8741a0;
        if (!arrayList.isEmpty() && this.f8742b0 == null) {
            if (J() instanceof JsonObject) {
                arrayList.remove(arrayList.size() - 1);
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // z6.c
    public final void n(String str) {
        Objects.requireNonNull(str, "name == null");
        if (!this.f8741a0.isEmpty() && this.f8742b0 == null) {
            if (J() instanceof JsonObject) {
                this.f8742b0 = str;
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // z6.c
    public final z6.c p() {
        K(r6.o.P);
        return this;
    }

    @Override // z6.c
    public final void y(double d10) {
        if (!this.T && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d10);
        }
        K(new JsonPrimitive(Double.valueOf(d10)));
    }

    @Override // z6.c
    public final void z(long j7) {
        K(new JsonPrimitive(Long.valueOf(j7)));
    }

    @Override // z6.c, java.io.Flushable
    public final void flush() {
    }
}
