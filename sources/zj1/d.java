package zj1;

import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.i75;

/* loaded from: classes5.dex */
public final class d implements v {

    /* renamed from: a, reason: collision with root package name */
    public static final d f445210a = new d();

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, o oVar) {
        com.tencent.mm.protobuf.f fVar;
        if (i16 == 0 && i17 == 0 && oVar != null && (fVar = oVar.f66621b.f66604a) != null && (fVar instanceof i75)) {
            m2.j("BizFans.BizFansUtil", "clearSvrUnreadCount ok", null);
        }
    }
}
