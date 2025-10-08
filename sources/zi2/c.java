package zi2;

import cl2.z;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import oe2.l1;
import oe2.p4;
import wq4.q04;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f445005a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f445006b = oh5.h.a(b.f445004d);

    public final r64.a a(FinderMedia finderMedia, long j16, boolean z16) {
        if (finderMedia == null) {
            return null;
        }
        q04 q04VarI = z.i(finderMedia);
        p4 p4VarC = z16 ? ej2.h.f221756a.c(j16, q04VarI, false) : ((l) ((oh5.n) f445006b).getValue()).b(j16, q04VarI);
        String strM = p4VarC.m();
        String path = p4VarC.getPath();
        String url = p4VarC.getUrl();
        String strI = p4VarC.i();
        String strH = p4VarC.h();
        long videoDuration = finderMedia.getVideoDuration();
        String strG = p4VarC.g();
        l1 l1Var = new l1(q04VarI, f40.f119622f, null, null, 12, null);
        String path2 = l1Var.getPath();
        String strM2 = l1Var.M();
        String strL = l1Var.l();
        int width = (int) finderMedia.getWidth();
        int height = (int) finderMedia.getHeight();
        r64.a aVar = new r64.a(strM, path, url, width, height);
        aVar.f342868d = strH;
        aVar.f342867c = strI;
        aVar.f342871g = videoDuration;
        aVar.f342866b = strG;
        aVar.f342874j = path2;
        aVar.f342872h = strM2;
        aVar.f342873i = strL;
        aVar.f342886v = width;
        aVar.f342887w = height;
        aVar.f342888x = finderMedia.getFileSize();
        return aVar;
    }
}
