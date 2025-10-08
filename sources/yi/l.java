package yi;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import s65.f6;
import s65.g6;
import s65.q5;
import s65.u2;
import s65.v2;
import vj.n9;
import vj.p9;
import vj.q9;
import vj.s7;
import vj.y7;

/* loaded from: classes13.dex */
public class l extends q9 {

    /* renamed from: b */
    public s65.h f437003b;

    /* renamed from: c */
    public y7 f437004c;

    @Override // vj.q9
    public void a() {
        m2.j("MicroMsg.MMPhotoEditorImpl", "cleanAllCache: ", null);
        ArtistCacheManager.a().b();
    }

    @Override // vj.q9
    public y7 b() {
        if (this.f437004c == null) {
            this.f437004c = new fs4.n(this.f437003b.getPresenter());
        }
        return this.f437004c;
    }

    @Override // vj.q9
    public vj.s c(Context context) throws Throwable {
        s65.h hVar = this.f437003b;
        if (hVar == null) {
            p9 p9Var = this.f383283a.f383232a;
            if (p9Var == p9.VIDEO) {
                this.f437003b = new g6(context);
            } else if (p9Var == p9.PHOTO) {
                this.f437003b = new v2(context);
            } else if (p9Var == p9.SCREEN) {
                this.f437003b = new u2(context);
            } else if (p9Var == p9.VIDEO_COVER) {
                this.f437003b = new f6(context);
            } else if (p9Var == p9.LIVE_STICKER) {
                this.f437003b = new q5(context);
            }
        } else if (hVar.getParent() != null) {
            ((ViewGroup) this.f437003b.getParent()).removeView(this.f437003b);
        }
        this.f437003b.setup(this.f383283a);
        return this.f437003b;
    }

    @Override // vj.q9
    public void d(n9 n9Var) {
        m2.j("MicroMsg.MMPhotoEditorImpl", "init: ", null);
        this.f383283a = n9Var;
        ArtistCacheManager artistCacheManagerA = ArtistCacheManager.a();
        m2.j("MicroMsg.ArtistCacheManager", "[%s] makeCacheAlive: ", Integer.valueOf(artistCacheManagerA.hashCode()));
        artistCacheManagerA.f60707b = true;
        ArtistCacheManager artistCacheManagerA2 = ArtistCacheManager.a();
        String str = this.f383283a.f383235d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "MicroMsg.MMPhotoEditorImpl";
        }
        artistCacheManagerA2.f(str);
        ul.f fVar = ul.f.f373953c;
        String str2 = this.f383283a.f383235d;
        fVar.b(str2 != null ? str2 : "MicroMsg.MMPhotoEditorImpl");
    }

    @Override // vj.q9
    public boolean e() {
        qq4.n nVar = (qq4.n) this.f437003b.getPresenter();
        if (nVar.f339129a.getTextEditView().getVisibility() == 0) {
            nVar.x(false);
            nVar.f339129a.setFooterVisible(true);
        } else {
            if (nVar.f339129a.getChatFooterPanel() == null || nVar.f339129a.getChatFooterPanel().getVisibility() != 0) {
                return false;
            }
            nVar.f339129a.c(true);
            nVar.f339129a.setFooterVisible(true);
        }
        return true;
    }

    @Override // vj.q9
    public void f() {
        m2.j("MicroMsg.MMPhotoEditorImpl", "onDestroy: ", null);
        ArtistCacheManager.a().e();
        n9 n9Var = this.f383283a;
        if (n9Var != null && !n9Var.f383233b) {
            ArtistCacheManager artistCacheManagerA = ArtistCacheManager.a();
            String str = this.f383283a.f383235d;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "MicroMsg.MMPhotoEditorImpl";
            }
            artistCacheManagerA.g(str);
        }
        s65.h hVar = this.f437003b;
        if (hVar != null) {
            ((qq4.n) hVar.getPresenter()).o();
        }
        try {
            this.f437003b.getChatFooterPanel().a();
        } catch (Exception unused) {
            m2.e("MicroMsg.MMPhotoEditorImpl", "[onDestroy] may be has destory!", null);
        }
    }

    @Override // vj.q9
    public void g(s7 s7Var, boolean z16) {
        qq4.q presenter = this.f437003b.getPresenter();
        boolean z17 = !((fs4.n) b()).g();
        qq4.n nVar = (qq4.n) presenter;
        nVar.getClass();
        ot4.d.b(new qq4.l(nVar, s7Var, z17, z16), "onFinalGenerate_" + s7Var.hashCode());
    }
}
