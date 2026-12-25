package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: n, reason: collision with root package name */
    public static final List f1423n;

    /* renamed from: o, reason: collision with root package name */
    public static final c8.o f1424o;

    /* renamed from: a, reason: collision with root package name */
    public final String f1425a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1426b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1427c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1428d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1429f;

    /* renamed from: g, reason: collision with root package name */
    public final String f1430g;

    /* renamed from: h, reason: collision with root package name */
    public final long f1431h;

    /* renamed from: i, reason: collision with root package name */
    public final String f1432i;

    /* renamed from: j, reason: collision with root package name */
    public final String f1433j;

    /* renamed from: k, reason: collision with root package name */
    public final int f1434k;

    /* renamed from: l, reason: collision with root package name */
    public final on f1435l;

    /* renamed from: m, reason: collision with root package name */
    public final String f1436m;

    static {
        on onVar = on.P;
        f1423n = z.c.K(new a("qwen3.5-0.8b", "Qwen 3.5 0.8B", "Small and quick. Good at finding the right page, weaker with numbers.", "unsloth/Qwen3.5-0.8B-GGUF", "Qwen3.5-0.8B-Q4_K_M.gguf", "6ab461498e2023f6e3c1baea90a8f0fe38ab64d0", "bd258782e35f7f458f8aced1adc053e6e92e89bc735ba3be89d38a06121dc517", 532517120L, "<think>\n\n</think>\n\n", "Apache 2.0", 4, onVar, "Fastest"), new a("qwen3.5-2b", "Qwen 3.5 2B", "The best choice for most phones.", "unsloth/Qwen3.5-2B-GGUF", "Qwen3.5-2B-Q4_K_M.gguf", "f6d5376be1edb4d416d56da11e5397a961aca8ae", "aaf42c8b7c3cab2bf3d69c355048d4a0ee9973d48f16c731c0520ee914699223", 1280835840L, "<think>\n\n</think>\n\n", "Apache 2.0", 6, onVar, "Fast"), new a("lfm3-1.7b", "LFM3 1.7B", "Built for phones by Liquid AI. Quick answers.", "LiquidAI/LFM3-1.7B-GGUF", "LFM3-1.7B-Q4_K_M.gguf", "cd0c74c575b5c416f3011b5b4c298077f26ca8c2", "3793e1e6e2266919d6e015287221b41100175a98eddaba92e111aed3b05c93c4", 1099627808L, "<think></think>", "LFM Open License", 6, onVar, "Fast"), new a("qwen3.5-4b", "Qwen 3.5 4B", "The most careful answers. Needs a new, fast phone.", "unsloth/Qwen3.5-4B-GGUF", "Qwen3.5-4B-Q4_K_M.gguf", "e87f176479d0855a907a41277aca2f8ee7a09523", "00fe7986ff5f6b463e62455821146049db6f9313603938a70800d1fb69ef11a4", 2740937888L, "<think>\n\n</think>\n\n", "Apache 2.0", 8, onVar, "Slower"), new a("gemma-4-e2b", "Gemma 4 E2B", "Made by Google for phones. Strong in many languages.", "unsloth/gemma-4-E2B-it-GGUF", "gemma-4-E2B-it-Q4_K_M.gguf", "0314792d7f1f7e229411f620751375812bb9faf2", "740185b21d22ceb83a11c3aa62ad5842ef32c70f6096d756bbee85a1e4ec34b8", 3106738272L, BuildConfig.FLAVOR, "Apache 2.0", 8, on.Q, "Medium"));
        f1424o = z.c.I(new b1.v1(6));
    }

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j7, String str8, String str9, int i10, on onVar, String str10) {
        this.f1425a = str;
        this.f1426b = str2;
        this.f1427c = str3;
        this.f1428d = str4;
        this.e = str5;
        this.f1429f = str6;
        this.f1430g = str7;
        this.f1431h = j7;
        this.f1432i = str8;
        this.f1433j = str9;
        this.f1434k = i10;
        this.f1435l = onVar;
        this.f1436m = str10;
    }

    public final of a() {
        String concat = "gguf:".concat(this.f1425a);
        lf lfVar = lf.T;
        StringBuilder e = s.y.e("https://huggingface.co/", this.f1428d, "/resolve/", this.f1429f, "/");
        String str = this.e;
        return new of(concat, lfVar, this.f1426b, this.f1427c, "sparkles", a1.a.p(e, str, "?download=true"), this.f1431h, BuildConfig.FLAVOR, str, (String) null, this.f1430g, "Hugging Face", this.f1433j, (String) null, 25088);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (!this.f1425a.equals(aVar.f1425a) || !this.f1426b.equals(aVar.f1426b) || !this.f1427c.equals(aVar.f1427c) || !this.f1428d.equals(aVar.f1428d) || !this.e.equals(aVar.e) || !this.f1429f.equals(aVar.f1429f) || !this.f1430g.equals(aVar.f1430g) || this.f1431h != aVar.f1431h || !this.f1432i.equals(aVar.f1432i) || !this.f1433j.equals(aVar.f1433j) || this.f1434k != aVar.f1434k || this.f1435l != aVar.f1435l || !this.f1436m.equals(aVar.f1436m)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f1436m.hashCode() + ((this.f1435l.hashCode() + a1.a.c(this.f1434k, a1.a.e(a1.a.e(a1.a.g(this.f1431h, a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(this.f1425a.hashCode() * 31, 31, this.f1426b), 31, this.f1427c), 31, this.f1428d), 31, this.e), 31, this.f1429f), 31, this.f1430g), 31), 31, this.f1432i), 31, this.f1433j), 31)) * 31);
    }

    public final String toString() {
        StringBuilder e = s.y.e("AIModel(id=", this.f1425a, ", title=", this.f1426b, ", whyKey=");
        a1.a.x(e, this.f1427c, ", repo=", this.f1428d, ", file=");
        a1.a.x(e, this.e, ", revision=", this.f1429f, ", sha256=");
        e.append(this.f1430g);
        e.append(", bytes=");
        e.append(this.f1431h);
        a1.a.x(e, ", prefill=", this.f1432i, ", license=", this.f1433j);
        e.append(", minimumRAM=");
        e.append(this.f1434k);
        e.append(", template=");
        e.append(this.f1435l);
        e.append(", speedKey=");
        e.append(this.f1436m);
        e.append(")");
        return e.toString();
    }
}
