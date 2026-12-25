package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ck {

    /* renamed from: g, reason: collision with root package name */
    public static final List f1539g = z.c.K(new vj("Restart a computer", z.c.K(new ck("torvalds/linux", "Linux", "The kernel. Everything else runs on top of it.", "server.rack", "master", 332300000), new ck("mirror/busybox", "BusyBox", "All the basic Unix tools in one small program.", "shippingbox.fill", "master", 4100000), new ck("TinyCC/tinycc", "Tiny C Compiler", "A C compiler small enough to understand.", "hammer.fill", "mob", 1200000), new ck("git/git", "Git", "So the next civilization can undo things.", "arrow.triangle.branch", "master", 15300000), new ck("python/cpython", "Python", "Interpreter and standard library.", "curlybraces", "main", 37300000), new ck("sqlite/sqlite", "SQLite", "The database inside almost everything.", "cylinder.split.1x2.fill", "master", 15300000))), new vj("Talk and find your way", z.c.K(new ck("meshtastic/firmware", "Meshtastic", "Text messages over cheap LoRa radios, no network.", "antenna.radiowaves.left.and.right", "develop", 8600000), new ck("markqvist/Reticulum", "Reticulum", "Encrypted networking over any radio or cable.", "point.3.connected.trianglepath.dotted", "master", 17300000), new ck("openwrt/openwrt", "OpenWrt", "Turns old routers into useful ones.", "wifi.router.fill", "main", 21800000))), new vj("Run things yourself", z.c.K(new ck("ggml-org/llama.cpp", "llama.cpp", "Runs AI models on ordinary computers. Hardtack uses it.", "sparkles", "master", 44600000), new ck("OpenSourceEcology/LifeTrac", "LifeTrac", "Plans for a tractor you can build.", "gearshape.2.fill", "main", 165500000), new ck("arduino/ArduinoCore-avr", "Arduino core", "Sensors, pumps and motors on a few milliamps.", "cpu.fill", "master", 8500000), new ck("FreeRTOS/FreeRTOS-Kernel", "FreeRTOS", "Tiny operating system for microcontrollers.", "memorychip.fill", "main", 4100000))), new vj("Learn", z.c.K(new ck("EbookFoundation/free-programming-books", "Free programming books", "A list of thousands, by language.", "books.vertical.fill", "main", 800000), new ck("TheAlgorithms/Python", "The Algorithms", "Every classic algorithm, readable.", "function", "master", 9100000), new ck("id-Software/DOOM", "DOOM", "Morale matters.", "gamecontroller.fill", "master", 500000))));

    /* renamed from: a, reason: collision with root package name */
    public final String f1540a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1541b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1542c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1543d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final long f1544f;

    public ck(String str, String str2, String str3, String str4, String str5, long j7) {
        this.f1540a = str;
        this.f1541b = str2;
        this.f1542c = str3;
        this.f1543d = str4;
        this.e = str5;
        this.f1544f = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck)) {
            return false;
        }
        ck ckVar = (ck) obj;
        if (s8.j.b(this.f1540a, ckVar.f1540a) && s8.j.b(this.f1541b, ckVar.f1541b) && s8.j.b(this.f1542c, ckVar.f1542c) && s8.j.b(this.f1543d, ckVar.f1543d) && s8.j.b(this.e, ckVar.e) && this.f1544f == ckVar.f1544f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1544f) + a1.a.e(a1.a.e(a1.a.e(a1.a.e(this.f1540a.hashCode() * 31, 31, this.f1541b), 31, this.f1542c), 31, this.f1543d), 31, this.e);
    }

    public final String toString() {
        StringBuilder e = s.y.e("RepoPick(repo=", this.f1540a, ", titleKey=", this.f1541b, ", whyKey=");
        a1.a.x(e, this.f1542c, ", symbol=", this.f1543d, ", branch=");
        e.append(this.e);
        e.append(", bytes=");
        e.append(this.f1544f);
        e.append(")");
        return e.toString();
    }
}
