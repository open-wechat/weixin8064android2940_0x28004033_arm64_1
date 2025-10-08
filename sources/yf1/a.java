package yf1;

import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import ct4.f0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import wk5.n0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lyf1/a;", "Lct4/f0;", "Lwf1/a;", "Lwf1/b;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class a extends f0<wf1.a, wf1.b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(ct4.z zVar, ft4.b bVar, Continuation continuation) {
        wf1.b bVar2;
        wf1.a aVar = (wf1.a) bVar;
        int iG = zVar.g("Avatar_HdFlag");
        q0 q0Var = (q0) zVar.d("Avatar_ImgFlag");
        if (q0Var == null) {
            m2.j("MicroMsg.Avatar.AvatarCheckExpiredPPC", "avatar imgFlag not exist " + aVar.f391544b, null);
            return new wf1.b(wf1.r.f391588g, "");
        }
        boolean z16 = true;
        String strC = iG == 1 ? q0Var.c() : q0Var.d();
        if (strC != null && !n0.K(strC)) {
            z16 = false;
        }
        if (!z16) {
            String strD = com.tencent.mm.modelavatar.g.d(q0Var, iG);
            String strO = new r6(aVar.f391545c, strD).o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            boolean zK = w6.k(strO);
            String str = aVar.f391544b;
            if (zK) {
                m2.j("MicroMsg.Avatar.AvatarCheckExpiredPPC", "avatar imgFlag not expired " + str + ' ' + strD, null);
                bVar2 = new wf1.b(wf1.r.f391585d, strD);
            } else {
                m2.j("MicroMsg.Avatar.AvatarCheckExpiredPPC", "avatar imgFlag expired " + str + ' ' + strD, null);
                bVar2 = new wf1.b(wf1.r.f391586e, strD);
            }
            return bVar2;
        }
        if (q0Var.f66411b == 4) {
            m2.j("MicroMsg.Avatar.AvatarCheckExpiredPPC", "avatar imgFlag url is empty username:" + aVar.f391544b + " hdFlag:" + iG, null);
            return new wf1.b(wf1.r.f391587f, "");
        }
        String strD2 = com.tencent.mm.modelavatar.g.d(q0Var, iG);
        String strO2 = new r6(aVar.f391545c, strD2).o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        boolean zK2 = w6.k(strO2);
        String str2 = aVar.f391544b;
        if (zK2) {
            m2.j("MicroMsg.Avatar.AvatarCheckExpiredPPC", "avatar imgFlag empty url but exist head img and expired " + q0Var.f66411b + ' ' + str2 + ' ' + strD2, null);
            return new wf1.b(wf1.r.f391585d, strD2);
        }
        m2.j("MicroMsg.Avatar.AvatarCheckExpiredPPC", "avatar imgFlag empty url but not exist head img " + q0Var.f66411b + ' ' + str2 + ' ' + strD2, null);
        return new wf1.b(wf1.r.f391586e, strD2);
    }
}
