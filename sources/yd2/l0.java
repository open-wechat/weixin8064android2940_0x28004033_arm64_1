package yd2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.a72;
import wq4.ad1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class l0 extends c {

    /* renamed from: i */
    public ad1 f434932i;

    /* renamed from: m */
    public String f434933m;

    /* renamed from: n */
    public a72 f434934n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(boolean z16, xa1 source) {
        super(z16, source);
        kotlin.jvm.internal.o.g(source, "source");
        ad1 ad1Var = new ad1();
        com.tencent.mm.protobuf.g byteString = source.getByteString(4);
        oh5.f0 f0Var = null;
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            ad1Var = null;
        } else {
            try {
                ad1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (ad1Var != null) {
            this.f434932i = ad1Var;
            String string = ad1Var.getString(1);
            this.f434933m = string == null ? "" : string;
            ad1 ad1Var2 = this.f434932i;
            if (ad1Var2 == null) {
                kotlin.jvm.internal.o.o("payload");
                throw null;
            }
            a72 a72Var = (a72) ad1Var2.getCustom(0);
            this.f434934n = a72Var == null ? new a72() : a72Var;
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            this.f434932i = new ad1();
            this.f434933m = "";
            this.f434934n = new a72();
        }
    }

    @Override // yd2.c, com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof l0) {
            return super.d(obj);
        }
        return -1;
    }

    @Override // yd2.c
    public String g() {
        StringBuilder sb6 = new StringBuilder("LocationBoxMsg content:");
        String str = this.f434933m;
        if (str == null) {
            kotlin.jvm.internal.o.o("msgContent");
            throw null;
        }
        sb6.append(str);
        sb6.append(", location:");
        sb6.append(i().getString(2));
        sb6.append(super.g());
        return sb6.toString();
    }

    public final a72 i() {
        a72 a72Var = this.f434934n;
        if (a72Var != null) {
            return a72Var;
        }
        kotlin.jvm.internal.o.o(oa.b.LOCATION);
        throw null;
    }

    @Override // yd2.i0
    public String j() {
        String string = i().getString(2);
        String str = this.f434933m;
        if (str == null) {
            kotlin.jvm.internal.o.o("msgContent");
            throw null;
        }
        if (str.length() == 0) {
            if (!(string == null || string.length() == 0)) {
                String string2 = a3.f181960a.getString(R.string.da0, string);
                kotlin.jvm.internal.o.d(string2);
                return string2;
            }
        }
        String str2 = this.f434933m;
        if (str2 != null) {
            return str2;
        }
        kotlin.jvm.internal.o.o("msgContent");
        throw null;
    }
}
