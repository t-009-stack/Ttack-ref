package com.oxprobabillity.hardtack;

import com.oxprobabillity.hardtack.LlamaNative;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class oc implements LlamaNative.Sink {
    final /* synthetic */ f9.q $$this$callbackFlow;
    final /* synthetic */ ap $text;
    final /* synthetic */ rc this$0;

    public oc(ap apVar, f9.q qVar, rc rcVar) {
        this.$text = apVar;
        this.$$this$callbackFlow = qVar;
        this.this$0 = rcVar;
    }

    @Override // com.oxprobabillity.hardtack.LlamaNative.Sink
    public boolean piece(byte[] bArr) {
        s8.j.f("b", bArr);
        ap apVar = this.$text;
        apVar.getClass();
        ByteBuffer wrap = ByteBuffer.wrap(d8.l.l0(apVar.f1459a, bArr));
        CharBuffer allocate = CharBuffer.allocate(wrap.remaining() + 1);
        CharsetDecoder newDecoder = a9.b.f263a.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(wrap, allocate, false);
        byte[] bArr2 = new byte[wrap.remaining()];
        wrap.get(bArr2);
        apVar.f1459a = bArr2;
        allocate.flip();
        String charBuffer = allocate.toString();
        s8.j.e("toString(...)", charBuffer);
        if (charBuffer.length() > 0) {
            ((f9.p) this.$$this$callbackFlow).r(charBuffer);
        }
        return !this.this$0.f2109c;
    }
}
