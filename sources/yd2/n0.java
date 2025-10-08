package yd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ob1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class n0 extends c {

    /* renamed from: i, reason: collision with root package name */
    public String f434942i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(boolean z16, xa1 source) {
        super(z16, source);
        kotlin.jvm.internal.o.g(source, "source");
        ob1 ob1Var = new ob1();
        com.tencent.mm.protobuf.g byteString = source.getByteString(4);
        oh5.f0 f0Var = null;
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            ob1Var = null;
        } else {
            try {
                ob1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (ob1Var != null) {
            String str = ob1Var.f406412d;
            this.f434942i = str == null ? "" : str;
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            new ob1();
            this.f434942i = "";
        }
    }

    @Override // yd2.c, com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof n0) {
            return super.d(obj);
        }
        return -1;
    }

    @Override // yd2.c
    public String g() {
        StringBuilder sb6 = new StringBuilder("SysTextBoxMsg content:");
        String str = this.f434942i;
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
        String str = this.f434942i;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.o.o("msgContent");
        throw null;
    }
}
