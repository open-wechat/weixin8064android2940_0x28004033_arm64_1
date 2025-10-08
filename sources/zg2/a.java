package zg2;

import java.util.List;
import wq4.a02;
import wq4.i52;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a */
    public final int f444642a;

    /* renamed from: b */
    public final int f444643b;

    /* renamed from: c */
    public final com.tencent.mm.protobuf.g f444644c;

    /* renamed from: d */
    public final String f444645d;

    /* renamed from: e */
    public final List f444646e;

    /* renamed from: f */
    public final int f444647f;

    /* renamed from: g */
    public final long f444648g;

    /* renamed from: h */
    public final a02 f444649h;

    /* renamed from: i */
    public final i52 f444650i;

    /* renamed from: j */
    public final int f444651j;

    /* renamed from: k */
    public final float f444652k;

    /* renamed from: l */
    public final boolean f444653l;

    /* renamed from: m */
    public final String f444654m;

    /* renamed from: n */
    public final com.tencent.mm.protobuf.g f444655n;

    /* renamed from: o */
    public final com.tencent.mm.protobuf.g f444656o;

    /* renamed from: p */
    public final boolean f444657p;

    public a(int i16, int i17, com.tencent.mm.protobuf.g gVar, String fromCommentScene, List containerContextList, int i18, long j16, a02 a02Var, i52 i52Var, int i19, float f16, boolean z16, String str, com.tencent.mm.protobuf.g gVar2, com.tencent.mm.protobuf.g gVar3, boolean z17, int i26, kotlin.jvm.internal.i iVar) {
        int i27 = (i26 & 32) != 0 ? 135 : i18;
        long j17 = (i26 & 64) != 0 ? 0L : j16;
        a02 a02Var2 = (i26 & 128) != 0 ? null : a02Var;
        i52 i52Var2 = (i26 & 256) != 0 ? null : i52Var;
        int i28 = (i26 & 512) != 0 ? 0 : i19;
        float f17 = (i26 & 1024) != 0 ? 0.0f : f16;
        boolean z18 = (i26 & 2048) != 0 ? false : z16;
        String cacheBusinessKey = (i26 & 4096) != 0 ? "default" : str;
        com.tencent.mm.protobuf.g gVar4 = (i26 & 8192) != 0 ? null : gVar2;
        com.tencent.mm.protobuf.g gVar5 = (i26 & 16384) != 0 ? null : gVar3;
        boolean z19 = (i26 & 32768) == 0 ? z17 : false;
        kotlin.jvm.internal.o.g(fromCommentScene, "fromCommentScene");
        kotlin.jvm.internal.o.g(containerContextList, "containerContextList");
        kotlin.jvm.internal.o.g(cacheBusinessKey, "cacheBusinessKey");
        this.f444642a = i16;
        this.f444643b = i17;
        this.f444644c = gVar;
        this.f444645d = fromCommentScene;
        this.f444646e = containerContextList;
        this.f444647f = i27;
        this.f444648g = j17;
        this.f444649h = a02Var2;
        this.f444650i = i52Var2;
        this.f444651j = i28;
        this.f444652k = f17;
        this.f444653l = z18;
        this.f444654m = cacheBusinessKey;
        this.f444655n = gVar4;
        this.f444656o = gVar5;
        this.f444657p = z19;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("LiveEntranceRequest(pullType=");
        sb6.append(this.f444642a);
        sb6.append(", preloadType=");
        sb6.append(this.f444651j);
        sb6.append(", predictScore=");
        sb6.append(this.f444652k);
        sb6.append(", containerId=");
        sb6.append(this.f444643b);
        sb6.append(", lastBuffer=");
        sb6.append(this.f444644c);
        sb6.append(", fromCommentScene=");
        sb6.append(this.f444645d);
        sb6.append(", containerContextList.size=");
        sb6.append(this.f444646e.size());
        sb6.append(", tabId: ");
        i52 i52Var = this.f444650i;
        sb6.append(i52Var != null ? Integer.valueOf(i52Var.getInteger(0)) : null);
        sb6.append(",  cacheBusinessKey: ");
        sb6.append(this.f444654m);
        return sb6.toString();
    }
}
