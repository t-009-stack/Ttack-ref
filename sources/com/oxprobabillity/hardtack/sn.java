package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.maplibre.android.log.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class sn {
    public static final lp T;
    public static final List U;
    public static final sn V;
    public static final sn W;
    public static final sn X;
    public static final sn Y;
    public static final sn Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final sn f2181a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final sn f2182b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final sn f2183c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final sn f2184d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final sn f2185e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final sn f2186f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final sn f2187g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final sn f2188h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final sn f2189i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final sn f2190j0;

    /* renamed from: k0, reason: collision with root package name */
    public static final sn f2191k0;

    /* renamed from: l0, reason: collision with root package name */
    public static final sn f2192l0;

    /* renamed from: m0, reason: collision with root package name */
    public static final sn f2193m0;

    /* renamed from: n0, reason: collision with root package name */
    public static final sn f2194n0;

    /* renamed from: o0, reason: collision with root package name */
    public static final sn f2195o0;

    /* renamed from: p0, reason: collision with root package name */
    public static final sn f2196p0;

    /* renamed from: q0, reason: collision with root package name */
    public static final /* synthetic */ sn[] f2197q0;

    /* renamed from: r0, reason: collision with root package name */
    public static final /* synthetic */ k8.b f2198r0;
    public final String P;
    public final String Q;
    public final String R;
    public final String S;

    /* JADX WARN: Type inference failed for: r16v10, types: [java.lang.Object, com.oxprobabillity.hardtack.lp] */
    static {
        sn snVar = new sn(0, "torch", "Light and SOS", "Flashlight and strobe", "flashlight.on.fill", "flashlight lamp strobe signal");
        V = snVar;
        sn snVar2 = new sn(1, "whistle", "Whistle", "Loud tones that carry", "speaker.wave.3.fill");
        W = snVar2;
        sn snVar3 = new sn(2, "morse", "Morse code", "By light and sound", "ellipsis.rectangle.fill");
        X = snVar3;
        sn snVar4 = new sn(3, "compass", "Compass", "Which way is north, where am I", "location.north.circle.fill", "coordinates mgrs utm gps north bearing direction");
        Y = snVar4;
        sn snVar5 = new sn(4, "sun", "Sun and moon", "Daylight left, moonlight", "sun.horizon.fill", "sunset sunrise daylight moon phase");
        Z = snVar5;
        sn snVar6 = new sn(5, "sky", "Night sky", "Stars, planets and north", "moon.stars.fill", "stars star map constellation planet polaris north star astronomy big dipper southern cross");
        f2181a0 = snVar6;
        sn snVar7 = new sn(6, "barometer", "Barometer", "Storm warning, altitude", "barometer", "pressure weather altitude");
        f2182b0 = snVar7;
        sn snVar8 = new sn(7, "level", "Height and slope", "Measure a tree or a hill", "angle", "clinometer angle tree");
        f2183c0 = snVar8;
        sn snVar9 = new sn(8, "lightning", "Lightning", "How far is the storm", "cloud.bolt.fill");
        f2184d0 = snVar9;
        sn snVar10 = new sn(9, "cpr", "CPR rhythm", "110 beats a minute, out loud", "heart.fill");
        f2185e0 = snVar10;
        sn snVar11 = new sn(10, "breathing", "Calm breathing", "Four in, four out", "wind");
        f2186f0 = snVar11;
        sn snVar12 = new sn(11, "water", "Water treatment", "How to make water safe", "drop.fill", "bleach chlorine purify boil iodine");
        f2187g0 = snVar12;
        sn snVar13 = new sn(12, "supplies", "Supplies", "How many days you have", "shippingbox.fill", "food rations stock expiry pantry inventory");
        f2188h0 = snVar13;
        sn snVar14 = new sn(13, "fallout", "Fallout clock", "After a nuclear blast: when to go out", "timer", "radiation nuclear shelter");
        f2189i0 = snVar14;
        sn snVar15 = new sn(14, "phrasebook", "Phrasebook", "Works with no download", "text.bubble.fill", "language speak translate");
        f2190j0 = snVar15;
        sn snVar16 = new sn(15, "translate", "Translator", "Show it or say it aloud", "translate", "language speak translate");
        f2191k0 = snVar16;
        sn snVar17 = new sn(16, "chat", "Nearby chat", "Phone to phone, no internet", "bubble.left.and.bubble.right.fill", "message messenger text sms bluetooth hotspot wifi mesh friends talk");
        f2192l0 = snVar17;
        sn snVar18 = new sn(17, "beacon", "Beacon", "Share your books over Wi-Fi", "antenna.radiowaves.left.and.right", "server hotspot wifi share mesh web message board");
        f2193m0 = snVar18;
        sn snVar19 = new sn(18, "medical", "Medical card", "For whoever finds you", "staroflife.fill", "blood type allergies id");
        f2194n0 = snVar19;
        sn snVar20 = new sn(19, "plan", "Family plan", "Where to meet", "person.3.fill");
        f2195o0 = snVar20;
        sn snVar21 = new sn(20, "units", "Units", "Gallons, miles, °F", "ruler.fill");
        f2196p0 = snVar21;
        sn[] snVarArr = {snVar, snVar2, snVar3, snVar4, snVar5, snVar6, snVar7, snVar8, snVar9, snVar10, snVar11, snVar12, snVar13, snVar14, snVar15, snVar16, snVar17, snVar18, snVar19, snVar20, snVar21};
        f2197q0 = snVarArr;
        f2198r0 = f2.e.t(snVarArr);
        T = new Object();
        U = z.c.K(new c8.j("Signal", z.c.K(snVar, snVar2, snVar3, snVar17, snVar18)), new c8.j("Find your way", z.c.K(snVar4, snVar5, snVar6, snVar7, snVar8, snVar9)), new c8.j("Look after people", z.c.K(snVar10, snVar11, snVar19, snVar20)), new c8.j("Stay supplied", z.c.K(snVar12, snVar13, snVar14, snVar21)), new c8.j("Talk to strangers", z.c.K(snVar15, snVar16)));
    }

    public /* synthetic */ sn(int i10, String str, String str2, String str3, String str4) {
        this(i10, str, str2, str3, str4, BuildConfig.FLAVOR);
    }

    public static sn valueOf(String str) {
        return (sn) Enum.valueOf(sn.class, str);
    }

    public static sn[] values() {
        return (sn[]) f2197q0.clone();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0029. Please report as an issue. */
    public final void a(int i10, k2.r rVar) {
        int i11;
        boolean z3;
        rVar.d0(-1805153395);
        if (rVar.e(ordinal())) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            switch (ordinal()) {
                case 0:
                    rVar.c0(414376408);
                    e9.S0(0, rVar);
                    rVar.q(false);
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                    rVar.c0(414377178);
                    e9.V0(0, rVar);
                    rVar.q(false);
                    break;
                case Logger.VERBOSE /* 2 */:
                    rVar.c0(414377944);
                    e9.k0(0, rVar);
                    rVar.q(false);
                    break;
                case Logger.DEBUG /* 3 */:
                    rVar.c0(414378714);
                    e9.s(0, rVar);
                    rVar.q(false);
                    break;
                case Logger.INFO /* 4 */:
                    rVar.c0(414379414);
                    e9.P0(0, rVar);
                    rVar.q(false);
                    break;
                case 5:
                    rVar.c0(414379990);
                    jm.h(0, rVar);
                    rVar.q(false);
                    break;
                case 6:
                    rVar.c0(414380764);
                    e9.c(0, rVar);
                    rVar.q(false);
                    break;
                case 7:
                    rVar.c0(414381592);
                    e9.T(0, rVar);
                    rVar.q(false);
                    break;
                case 8:
                    rVar.c0(414382428);
                    e9.W(0, rVar);
                    rVar.q(false);
                    break;
                case j1.d.f4947d /* 9 */:
                    rVar.c0(414383414);
                    e9.n(0, rVar);
                    rVar.q(false);
                    break;
                case j1.d.f4948f /* 10 */:
                    rVar.c0(414384188);
                    e9.m(0, rVar);
                    rVar.q(false);
                    break;
                case 11:
                    rVar.c0(414385016);
                    dn.g(0, rVar);
                    rVar.q(false);
                    break;
                case 12:
                    rVar.c0(414385819);
                    dn.b(0, rVar);
                    rVar.q(false);
                    break;
                case 13:
                    rVar.c0(414386682);
                    dn.a(0, rVar);
                    rVar.q(false);
                    break;
                case 14:
                    rVar.c0(414387613);
                    nn.j(0, rVar);
                    rVar.q(false);
                    break;
                case j1.d.f4950h /* 15 */:
                    rVar.c0(414388604);
                    nn.w(0, rVar);
                    rVar.q(false);
                    break;
                case 16:
                    rVar.c0(414389623);
                    x5.j(0, rVar);
                    rVar.q(false);
                    break;
                case 17:
                    rVar.c0(414390329);
                    x5.d(0, rVar);
                    rVar.q(false);
                    break;
                case 18:
                    rVar.c0(414391130);
                    e9.c0(0, rVar);
                    rVar.q(false);
                    break;
                case 19:
                    rVar.c0(414391863);
                    e9.y0(0, rVar);
                    rVar.q(false);
                    break;
                case 20:
                    rVar.c0(414392536);
                    dn.f(0, rVar);
                    rVar.q(false);
                    break;
                default:
                    rVar.c0(414375957);
                    rVar.q(false);
                    throw new RuntimeException();
            }
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a9.v(this, i10, 15);
        }
    }

    public final String b() {
        return e9.F1(this.P, new Object[0], null, null, 28);
    }

    public sn(int i10, String str, String str2, String str3, String str4, String str5) {
        this.P = str2;
        this.Q = str3;
        this.R = str4;
        this.S = str5;
    }
}
