package yd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.sd1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class m0 extends c {

    /* renamed from: i, reason: collision with root package name */
    public String f434938i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(boolean z16, xa1 source) {
        super(z16, source);
        kotlin.jvm.internal.o.g(source, "source");
        sd1 sd1Var = new sd1();
        com.tencent.mm.protobuf.g byteString = source.getByteString(4);
        oh5.f0 f0Var = null;
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            sd1Var = null;
        } else {
            try {
                sd1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (sd1Var != null) {
            String string = sd1Var.getString(0);
            this.f434938i = string == null ? "" : string;
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            new sd1();
            this.f434938i = "";
        }
    }

    @Override // yd2.c, com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof m0) {
            return super.d(obj);
        }
        return -1;
    }

    @Override // yd2.c
    public String g() {
        StringBuilder sb6 = new StringBuilder("ReplyBoxMsg content:");
        String str = this.f434938i;
        if (str == null) {
            kotlin.jvm.internal.o.o("msgContent");
            throw null;
        }
        sb6.append(str);
        sb6.append(", ");
        sb6.append(super.g());
        return sb6.toString();
    }

    @Override // yd2.i0
    public String j() {
        String str = this.f434938i;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.o.o("msgContent");
        throw null;
    }
}
