package y93;

import com.tencent.mm.plugin.music.model.cache.ipc.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f433247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f433248e;

    public f(g gVar, long j16) {
        this.f433248e = gVar;
        this.f433247d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        if (e.d()) {
            ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
            n.g(this.f433247d);
        }
        g gVar = this.f433248e;
        gVar.getClass();
        m2.j("MicroMsg.Music.PieceCacheCleanController", "clean music piece file", null);
        String strA = e.a();
        String strConcat = strA.endsWith("/") ? strA.concat("music") : strA.concat("/music");
        r6 r6Var = new r6(strConcat);
        if (!r6Var.m() || !r6Var.w()) {
            m2.j("MicroMsg.Music.PieceCacheCleanController", "musicFolder is not exist or not Directory", null);
            return;
        }
        String[] strArrB = r6Var.B();
        if (strArrB == null || strArrB.length == 0) {
            m2.j("MicroMsg.Music.PieceCacheCleanController", "none files exist", null);
            return;
        }
        for (String str : strArrB) {
            Iterator it = ((ArrayList) gVar.f433250e).iterator();
            while (true) {
                if (it.hasNext()) {
                    if (str.contains((String) it.next())) {
                        z16 = true;
                        break;
                    }
                } else {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                m2.j("MicroMsg.Music.PieceCacheCleanController", "file is the block file, don't delete", null);
            } else {
                r6 r6Var2 = new r6(strConcat + "/" + str);
                if (!r6Var2.m()) {
                    m2.j("MicroMsg.Music.PieceCacheCleanController", "file not exist", null);
                } else if (r6Var2.w()) {
                    m2.j("MicroMsg.Music.PieceCacheCleanController", "file is directory, don't delete", null);
                } else if (System.currentTimeMillis() - r6Var2.y() > b.f433238a.longValue()) {
                    m2.e("MicroMsg.Music.PieceCacheCleanController", "Clean 7 days file in music file name=%s, path:%s", r6Var2.getName(), r6Var2.o());
                    r6Var2.l();
                    if (str.startsWith("piece")) {
                        m2.e("MicroMsg.Music.PieceCacheCleanController", "file is piece prefix, delete the piece info in db", null);
                        if (e.d()) {
                            ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
                            n.a(str);
                        }
                    }
                } else {
                    m2.j("MicroMsg.Music.PieceCacheCleanController", "not delete the file, file is in valid time for 7 day", null);
                }
            }
        }
    }
}
