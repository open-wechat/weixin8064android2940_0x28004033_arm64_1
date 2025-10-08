package zk2;

import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class h2 implements vb5.v {

    /* renamed from: b, reason: collision with root package name */
    public final Context f445540b;

    /* renamed from: c, reason: collision with root package name */
    public final vb5.u f445541c;

    /* renamed from: d, reason: collision with root package name */
    public o0 f445542d;

    /* renamed from: e, reason: collision with root package name */
    public final List f445543e;

    public h2(Context context, vb5.u config) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        this.f445540b = context;
        this.f445541c = config;
        oh5.h.a(c2.f445446d);
        oh5.h.a(f2.f445505d);
        oh5.h.a(d2.f445466d);
        oh5.h.a(e2.f445483d);
        this.f445543e = new ArrayList();
    }

    public void b(String tag, ViewGroup promoteGroup) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(promoteGroup, "promoteGroup");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "hide,promoteGroup:" + promoteGroup + '!', null);
        promoteGroup.removeAllViews();
        ((ArrayList) this.f445543e).clear();
        o0 o0Var = this.f445542d;
        if (o0Var != null) {
            o0Var.b(5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0643 A[Catch: b -> 0x067e, TryCatch #1 {b -> 0x067e, blocks: (B:42:0x0130, B:45:0x015e, B:47:0x0180, B:49:0x018b, B:65:0x024c, B:67:0x0252, B:70:0x02a5, B:72:0x02b0, B:87:0x0387, B:89:0x038d, B:93:0x03b2, B:96:0x03e8, B:99:0x040e, B:101:0x041c, B:105:0x0443, B:108:0x047b, B:109:0x049a, B:111:0x04aa, B:115:0x04cf, B:118:0x0505, B:119:0x0524, B:121:0x0534, B:125:0x0559, B:128:0x058f, B:129:0x05ae, B:131:0x05be, B:133:0x05ce, B:134:0x05d7, B:136:0x05db, B:138:0x05e1, B:143:0x05ea, B:144:0x05ed, B:146:0x05f3, B:148:0x05f9, B:151:0x0619, B:154:0x0643, B:156:0x064b, B:158:0x0657, B:160:0x066c), top: B:175:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0221 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x035a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fd A[Catch: b -> 0x0683, TRY_LEAVE, TryCatch #0 {b -> 0x0683, blocks: (B:30:0x00f7, B:32:0x00fd, B:38:0x011a, B:40:0x0120), top: B:173:0x00f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0338 A[Catch: b -> 0x00ab, TRY_LEAVE, TryCatch #7 {b -> 0x00ab, blocks: (B:76:0x0312, B:78:0x0338, B:20:0x00a2), top: B:187:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:152:0x0636 -> B:153:0x063f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01cf -> B:181:0x01e0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0215 -> B:58:0x021f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x035a -> B:153:0x063f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(java.lang.String r30, java.util.List r31, boolean r32, android.view.ViewGroup r33, int r34, di5.a r35, kotlin.coroutines.Continuation r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1722
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.h2.c(java.lang.String, java.util.List, boolean, android.view.ViewGroup, int, di5.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h2(Context context, vb5.u uVar, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 2) != 0) {
            vb5.v.f380896a.getClass();
            uVar = vb5.t.f380892b;
        }
        this(context, uVar);
    }
}
