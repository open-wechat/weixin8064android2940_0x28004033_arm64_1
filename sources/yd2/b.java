package yd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.cc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class b extends c {

    /* renamed from: i, reason: collision with root package name */
    public cc1 f434879i;

    /* renamed from: m, reason: collision with root package name */
    public String f434880m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f434881n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z16, xa1 source) {
        super(z16, source);
        kotlin.jvm.internal.o.g(source, "source");
        this.f434881n = new ArrayList();
        cc1 cc1Var = new cc1();
        com.tencent.mm.protobuf.g byteString = source.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            cc1Var = null;
        } else {
            try {
                cc1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (cc1Var == null) {
            this.f434879i = new cc1();
            this.f434880m = "";
            return;
        }
        this.f434879i = cc1Var;
        String string = cc1Var.getString(0);
        this.f434880m = string != null ? string : "";
        ArrayList arrayList = this.f434881n;
        cc1 cc1Var2 = this.f434879i;
        if (cc1Var2 != null) {
            arrayList.addAll(cc1Var2.getList(1));
        } else {
            kotlin.jvm.internal.o.o("payload");
            throw null;
        }
    }

    @Override // yd2.c, com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof b) {
            return super.d(obj);
        }
        return -1;
    }

    @Override // yd2.c
    public String g() {
        StringBuilder sb6 = new StringBuilder("AtBoxMsg, content:");
        String str = this.f434880m;
        if (str == null) {
            kotlin.jvm.internal.o.o("msgContent");
            throw null;
        }
        sb6.append(str);
        sb6.append(", contacts:");
        sb6.append(ph5.n0.e0(this.f434881n, null, null, null, 0, null, a.f434877d, 31, null));
        sb6.append(", ");
        sb6.append(super.g());
        return sb6.toString();
    }

    @Override // yd2.i0
    public String j() {
        String str = this.f434880m;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.o.o("msgContent");
        throw null;
    }
}
